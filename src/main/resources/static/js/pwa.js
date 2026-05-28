if ("serviceWorker" in navigator) {
    window.addEventListener("load", () => {
        navigator.serviceWorker.register("/sw.js").catch(() => {});
    });
}

const SYNC_KEY = "vet7.edge.sync.v1";
const OFFLINE_ANIMALS_KEY = "vet7.offline.animals.v1";
const OFFLINE_DOCUMENTS_KEY = "vet7.offline.documents.v1";
let connectionStatusTimer;

function createSyncUi() {
    if (document.querySelector("[data-sync-toast]")) return;

    const status = document.createElement("div");
    status.className = "connection-status";
    status.dataset.connectionStatus = "";
    status.hidden = true;

    const toast = document.createElement("div");
    toast.className = "sync-toast";
    toast.dataset.syncToast = "";
    toast.hidden = true;
    toast.innerHTML = `
        <strong data-sync-title>Dados atualizados</strong>
        <span data-sync-body>Registros locais sincronizados com o prontuario.</span>
    `;

    document.body.append(status, toast);
}

function showSyncToast(title, body) {
    const toast = document.querySelector("[data-sync-toast]");
    if (!toast) return;

    toast.querySelector("[data-sync-title]").textContent = title;
    toast.querySelector("[data-sync-body]").textContent = body;
    toast.hidden = false;
    window.setTimeout(() => {
        toast.hidden = true;
    }, 5200);
}

function setConnectionStatus(online) {
    const status = document.querySelector("[data-connection-status]");
    if (!status) return;

    window.clearTimeout(connectionStatusTimer);

    if (online) {
        const lastSync = localStorage.getItem(SYNC_KEY);
        status.textContent = lastSync ? `Online - atualizado ${lastSync}` : "Online - dados sincronizados";
        status.classList.remove("offline");
        status.hidden = false;
        connectionStatusTimer = window.setTimeout(() => {
            status.hidden = true;
        }, 6000);
        return;
    }

    status.textContent = "Modo offline - dados salvos neste dispositivo";
    status.classList.add("offline");
    status.hidden = false;
    connectionStatusTimer = window.setTimeout(() => {
        status.hidden = true;
    }, 6000);
}

function currentTime() {
    return new Intl.DateTimeFormat("pt-BR", {
        hour: "2-digit",
        minute: "2-digit"
    }).format(new Date());
}

function syncLocalRecords() {
    const pendingAnimals = getOfflineAnimals().length;
    const pendingDocuments = getOfflineDocuments().length;
    const time = new Intl.DateTimeFormat("pt-BR", {
        hour: "2-digit",
        minute: "2-digit"
    }).format(new Date());

    localStorage.setItem(SYNC_KEY, time);
    setConnectionStatus(true);
    showSyncToast("Dados atualizados", `${3 + pendingAnimals + pendingDocuments} registros locais sincronizados as ${time}.`);
}

function getOfflineAnimals() {
    try {
        return JSON.parse(localStorage.getItem(OFFLINE_ANIMALS_KEY)) || [];
    } catch {
        return [];
    }
}

function saveOfflineAnimal(animal) {
    const animals = getOfflineAnimals();
    animals.push(animal);
    localStorage.setItem(OFFLINE_ANIMALS_KEY, JSON.stringify(animals));
}

function renderOfflineAnimals() {
    const list = document.querySelector("[data-animal-list]");
    if (!list) return;

    getOfflineAnimals().forEach(animal => {
        if (document.querySelector(`[data-offline-id="${animal.id}"]`)) return;

        const article = document.createElement("article");
        article.className = "animal-manage-card offline-card";
        article.dataset.offlineId = animal.id;
        const isSynced = animal.synced === true;
        article.innerHTML = `
            <div class="animal-manage-main">
                <img class="horse-photo" src="/img/horse-dash-v2.jpg" alt="">
                <span class="animal-info">
                    <h3>${animal.nome}</h3>
                    <p>${animal.idade || "Idade nao informada"} - ${isSynced ? "Salvo no prontuario" : "Cadastro local"}</p>
                    <p>${animal.raca || "Raca nao informada"}</p>
                </span>
                <span class="status ${isSynced ? "synced" : "warn"}" data-offline-status>${isSynced ? "Online - salvo" : "Offline"}</span>
            </div>
            <div class="animal-actions">
                <a class="manage-btn edit" href="/animais/novo">Editar</a>
                <button class="manage-btn remove" type="button" data-remove-offline-animal="${animal.id}">Remover</button>
            </div>
        `;
        list.appendChild(article);
    });
}

function markOfflineAnimalsSynced() {
    const animals = getOfflineAnimals();
    if (!animals.length) return 0;

    const syncedAnimals = animals.map(animal => ({ ...animal, synced: true }));
    localStorage.setItem(OFFLINE_ANIMALS_KEY, JSON.stringify(syncedAnimals));

    document.querySelectorAll("[data-offline-id]").forEach(card => {
        const status = card.querySelector("[data-offline-status]");
        const meta = card.querySelector(".animal-info p");
        if (status) {
            status.textContent = "Online - salvo";
            status.classList.remove("warn");
            status.classList.add("synced");
        }
        if (meta) {
            meta.textContent = meta.textContent.replace("Cadastro local", "Salvo no prontuario");
        }
    });

    return syncedAnimals.length;
}

function initOfflineAnimalForm() {
    const form = document.querySelector("[data-offline-animal-form]");
    if (!form) return;

    form.addEventListener("submit", event => {
        if (navigator.onLine) return;

        event.preventDefault();
        const data = new FormData(form);
        saveOfflineAnimal({
            id: `local-${Date.now()}`,
            nome: data.get("nome") || "Animal sem nome",
            raca: data.get("raca") || "",
            idade: data.get("idade") ? `${data.get("idade")} anos` : "",
            peso: data.get("peso") ? `${data.get("peso")} kg` : "",
            finalidade: data.get("finalidade") || "Manejo"
        });
        localStorage.setItem("vet7.edge.pending.v1", String(3 + getOfflineAnimals().length));
        showSyncToast("Animal salvo offline", "Cadastro guardado neste dispositivo para sincronizar depois.");
        window.setTimeout(() => {
            window.location.href = "/animais";
        }, 900);
    });
}

function initOfflineAnimalList() {
    renderOfflineAnimals();

    document.addEventListener("click", event => {
        const remove = event.target.closest("[data-remove-offline-animal]");
        if (!remove) return;

        const id = remove.dataset.removeOfflineAnimal;
        const animals = getOfflineAnimals().filter(animal => animal.id !== id);
        localStorage.setItem(OFFLINE_ANIMALS_KEY, JSON.stringify(animals));
        document.querySelector(`[data-offline-id="${id}"]`)?.remove();
        showSyncToast("Cadastro local removido", "O animal offline foi retirado deste dispositivo.");
    });
}

function getOfflineDocuments() {
    try {
        return JSON.parse(localStorage.getItem(OFFLINE_DOCUMENTS_KEY)) || [];
    } catch {
        return [];
    }
}

function saveOfflineDocument(document) {
    const documents = getOfflineDocuments();
    documents.push(document);
    localStorage.setItem(OFFLINE_DOCUMENTS_KEY, JSON.stringify(documents));
}

function renderOfflineDocuments() {
    const list = document.querySelector("[data-document-list]");
    if (!list) return;

    getOfflineDocuments().forEach(document => {
        if (document.trashed) return;
        if (window.document.querySelector(`[data-offline-document-id="${document.id}"]`)) return;

        const isSynced = document.synced === true;
        const dateText = `${document.data || "Hoje"} - ${document.hora || currentTime()}`;
        const article = window.document.createElement("article");
        article.className = "document-manage-card offline-card";
        article.dataset.offlineDocumentId = document.id;
        article.innerHTML = `
            <div class="document-card-main">
                <strong>${document.tipo || "DOC"}</strong>
                <span>
                    <h2>${document.titulo}</h2>
                    <p>${document.animal} - ${document.descricao || "Documento salvo no dispositivo."}</p>
                    <small>${dateText}</small>
                </span>
                <span class="status ${isSynced ? "synced" : "warn"}" data-offline-document-status>${isSynced ? "Online - salvo" : "Offline"}</span>
            </div>
            <div class="animal-actions">
                <a class="manage-btn edit" href="/documentos/novo">Editar</a>
                <button class="manage-btn remove" type="button" data-remove-offline-document="${document.id}">Remover</button>
            </div>
        `;
        list.appendChild(article);
    });
}

function markOfflineDocumentsSynced() {
    const documents = getOfflineDocuments();
    if (!documents.length) return 0;

    const syncedDocuments = documents.map(document => ({ ...document, synced: true }));
    localStorage.setItem(OFFLINE_DOCUMENTS_KEY, JSON.stringify(syncedDocuments));

    window.document.querySelectorAll("[data-offline-document-id]").forEach(card => {
        const status = card.querySelector("[data-offline-document-status]");
        const small = card.querySelector(".document-card-main small");
        if (status) {
            status.textContent = "Online - salvo";
            status.classList.remove("warn");
            status.classList.add("synced");
        }
        if (small) {
            const id = card.dataset.offlineDocumentId;
            const document = syncedDocuments.find(item => item.id === id);
            small.textContent = `${document?.data || "Hoje"} - ${document?.hora || currentTime()}`;
        }
    });

    return syncedDocuments.length;
}

function initOfflineDocumentForm() {
    const form = document.querySelector("[data-offline-document-form]");
    if (!form) return;

    form.addEventListener("submit", event => {
        if (navigator.onLine) return;

        event.preventDefault();
        const data = new FormData(form);
        saveOfflineDocument({
            id: `local-doc-${Date.now()}`,
            titulo: data.get("titulo") || "Documento sem titulo",
            tipo: data.get("tipo") || "DOC",
            data: data.get("data") || "Hoje",
            hora: data.get("hora") || currentTime(),
            animal: data.get("animal") || "Animal nao informado",
            descricao: data.get("descricao") || "Documento salvo offline."
        });
        localStorage.setItem("vet7.edge.pending.v1", String(3 + getOfflineAnimals().length + getOfflineDocuments().length));
        showSyncToast("Documento salvo offline", "Arquivo guardado neste dispositivo para sincronizar depois.");
        window.setTimeout(() => {
            window.location.href = "/documentos";
        }, 900);
    });
}

function initOfflineDocumentList() {
    renderOfflineDocuments();

    document.addEventListener("click", event => {
        const remove = event.target.closest("[data-remove-offline-document]");
        if (!remove) return;

        const id = remove.dataset.removeOfflineDocument;
        const documents = getOfflineDocuments().filter(document => document.id !== id);
        localStorage.setItem(OFFLINE_DOCUMENTS_KEY, JSON.stringify(documents));
        window.document.querySelector(`[data-offline-document-id="${id}"]`)?.remove();
        showSyncToast("Documento local removido", "O documento offline foi retirado deste dispositivo.");
    });
}

function initEdgeOfflineDemo() {
    createSyncUi();
    setConnectionStatus(navigator.onLine);
    initOfflineAnimalForm();
    initOfflineAnimalList();
    initOfflineDocumentForm();
    initOfflineDocumentList();

    window.addEventListener("offline", () => {
        localStorage.setItem("vet7.edge.pending.v1", String(3 + getOfflineAnimals().length + getOfflineDocuments().length));
        setConnectionStatus(false);
        showSyncToast("Modo offline ativo", "O app continua funcionando e guardando dados locais.");
    });

    window.addEventListener("online", () => {
        markOfflineAnimalsSynced();
        markOfflineDocumentsSynced();
        syncLocalRecords();
    });
}

document.addEventListener("DOMContentLoaded", initEdgeOfflineDemo);
