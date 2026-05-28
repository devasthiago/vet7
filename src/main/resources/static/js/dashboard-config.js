const CARD_LIMIT = 4;
const STORAGE_KEY = "vet7.dashboard.cards.v2";
const PROFILE_KEY = "vet7.dashboard.profile.v2";

const cards = {
    meusAnimais: { title: "Meus animais", value: "4", note: "Cadastrados", category: "Plantel" },
    alimentacoesHoje: { title: "Alimentacoes hoje", value: "12", note: "Programadas", category: "Alimentacao" },
    aguaMonitorada: { title: "Agua monitorada", value: "3", note: "Bebedouros ok", category: "Alimentacao" },
    bemEstarMedio: { title: "Bem-estar medio", value: "91", note: "Plantel estavel", category: "Bem-estar" },
    alertasBemEstar: { title: "Alertas de bem-estar", value: "2", note: "Observar hoje", category: "Bem-estar" },
    consultasAgendadas: { title: "Consultas", value: "2", note: "Esta semana", category: "Consultas" },
    documentosSalvos: { title: "Documentos", value: "8", note: "No prontuario", category: "Documentos" },
    registrosOffline: { title: "Registros locais", value: "3", note: "A sincronizar", category: "Borda" }
};

const profileSuggestions = {
    padrao: ["meusAnimais", "alimentacoesHoje", "bemEstarMedio", "documentosSalvos"],
    manejoDiario: ["alimentacoesHoje", "aguaMonitorada", "alertasBemEstar", "registrosOffline"],
    saude: ["bemEstarMedio", "consultasAgendadas", "documentosSalvos", "alertasBemEstar"]
};

const profileLabels = {
    padrao: "Manejo geral",
    manejoDiario: "Rotina diaria",
    saude: "Bem-estar e consultas"
};

function loadProfile() {
    return localStorage.getItem(PROFILE_KEY) || "padrao";
}

function loadActiveCards() {
    const saved = localStorage.getItem(STORAGE_KEY);
    if (!saved) {
        return [...profileSuggestions[loadProfile()]];
    }

    try {
        const parsed = JSON.parse(saved);
        return parsed.filter(id => cards[id]).slice(0, CARD_LIMIT);
    } catch {
        return [...profileSuggestions.padrao];
    }
}

function saveActiveCards(activeCards) {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(activeCards.slice(0, CARD_LIMIT)));
}

function renderDashboard(activeCards) {
    const grid = document.querySelector("[data-dashboard-cards]");
    if (!grid) return;

    grid.innerHTML = "";
    activeCards.forEach(id => {
        const card = cards[id];
        const article = document.createElement("article");
        article.className = "metric-card";
        article.innerHTML = `
            <span class="metric-label">${card.title}</span>
            <strong class="metric-value">${card.value}</strong>
            <span class="metric-note">${card.note}</span>
        `;
        grid.appendChild(article);
    });
}

function renderCustomizer(activeCards) {
    const activeList = document.querySelector("[data-active-cards]");
    const availableList = document.querySelector("[data-available-cards]");
    const counter = document.querySelector("[data-card-counter]");
    if (!activeList || !availableList || !counter) return;

    counter.textContent = `Cards ativos: ${activeCards.length}/${CARD_LIMIT}`;
    activeList.innerHTML = "";
    activeCards.forEach((id, index) => {
        const card = cards[id];
        const item = document.createElement("div");
        item.className = "custom-card-row";
        item.innerHTML = `
            <span>${card.title}</span>
            <button type="button" data-move-up="${id}" ${index === 0 ? "disabled" : ""}>Subir</button>
            <button type="button" data-move-down="${id}" ${index === activeCards.length - 1 ? "disabled" : ""}>Descer</button>
            <button type="button" data-remove-card="${id}">Remover</button>
        `;
        activeList.appendChild(item);
    });

    const grouped = Object.entries(cards).reduce((acc, [id, card]) => {
        acc[card.category] = acc[card.category] || [];
        acc[card.category].push([id, card]);
        return acc;
    }, {});

    availableList.innerHTML = "";
    Object.entries(grouped).forEach(([category, entries]) => {
        const section = document.createElement("section");
        section.className = "custom-category";
        section.innerHTML = `<h3>${category}</h3>`;
        entries.forEach(([id, card]) => {
            const isActive = activeCards.includes(id);
            const button = document.createElement("button");
            button.type = "button";
            button.dataset.addCard = id;
            button.disabled = isActive;
            button.textContent = isActive ? `${card.title} ativo` : `+ ${card.title}`;
            section.appendChild(button);
        });
        availableList.appendChild(section);
    });
}

function showLimitMessage() {
    const message = document.querySelector("[data-dashboard-message]");
    if (!message) return;
    message.textContent = "Voce ja atingiu o limite de 4 cards na tela inicial. Remova um card para adicionar outro.";
    message.hidden = false;
}

function initDashboardConfig() {
    let activeCards = loadActiveCards();
    const panel = document.querySelector("[data-dashboard-customizer]");
    const profileSelect = document.querySelector("[data-profile-select]");
    const message = document.querySelector("[data-dashboard-message]");

    if (profileSelect) {
        profileSelect.innerHTML = Object.entries(profileLabels)
            .map(([value, label]) => `<option value="${value}">${label}</option>`)
            .join("");
        profileSelect.value = loadProfile();
    }

    function update() {
        renderDashboard(activeCards);
        renderCustomizer(activeCards);
        saveActiveCards(activeCards);
    }

    renderDashboard(activeCards);
    renderCustomizer(activeCards);

    document.addEventListener("click", event => {
        const toggle = event.target.closest("[data-toggle-customizer]");
        if (toggle && panel) {
            panel.hidden = !panel.hidden;
        }

        const add = event.target.closest("[data-add-card]");
        if (add) {
            const id = add.dataset.addCard;
            if (activeCards.includes(id)) return;
            if (activeCards.length >= CARD_LIMIT) {
                showLimitMessage();
                return;
            }
            if (message) message.hidden = true;
            activeCards = [...activeCards, id];
            update();
        }

        const remove = event.target.closest("[data-remove-card]");
        if (remove) {
            activeCards = activeCards.filter(id => id !== remove.dataset.removeCard);
            if (message) message.hidden = true;
            update();
        }

        const up = event.target.closest("[data-move-up]");
        if (up) {
            const index = activeCards.indexOf(up.dataset.moveUp);
            if (index > 0) {
                [activeCards[index - 1], activeCards[index]] = [activeCards[index], activeCards[index - 1]];
                update();
            }
        }

        const down = event.target.closest("[data-move-down]");
        if (down) {
            const index = activeCards.indexOf(down.dataset.moveDown);
            if (index >= 0 && index < activeCards.length - 1) {
                [activeCards[index + 1], activeCards[index]] = [activeCards[index], activeCards[index + 1]];
                update();
            }
        }

        const reset = event.target.closest("[data-reset-suggestion]");
        if (reset) {
            activeCards = [...profileSuggestions[loadProfile()]];
            localStorage.removeItem(STORAGE_KEY);
            if (message) message.hidden = true;
            renderDashboard(activeCards);
            renderCustomizer(activeCards);
        }
    });

    if (profileSelect) {
        profileSelect.addEventListener("change", () => {
            localStorage.setItem(PROFILE_KEY, profileSelect.value);
            activeCards = [...profileSuggestions[profileSelect.value]];
            localStorage.removeItem(STORAGE_KEY);
            if (message) message.hidden = true;
            renderDashboard(activeCards);
            renderCustomizer(activeCards);
        });
    }
}

document.addEventListener("DOMContentLoaded", initDashboardConfig);
