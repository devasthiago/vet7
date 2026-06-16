const CARD_LIMIT = 4;
const STORAGE_KEY = "vet7.dashboard.cards.v1";
const PROFILE_KEY = "vet7.dashboard.profile.v1";

const cards = {
    plantelTotal: { title: "Plantel total", value: "24", note: "Cadastrados", category: "Plantel" },
    eguasCadastradas: { title: "Eguas cadastradas", value: "9", note: "No plantel", category: "Plantel" },
    garanhoesCadastrados: { title: "Garanhoes cadastrados", value: "4", note: "Disponiveis", category: "Plantel" },
    potrosCadastrados: { title: "Potros cadastrados", value: "6", note: "Em acompanhamento", category: "Plantel" },
    animaisVenda: { title: "Animais a venda", value: "7", note: "Anuncios ativos", category: "Plantel" },
    animaisSemBaia: { title: "Animais sem baia definida", value: "2", note: "Pendentes", category: "Plantel" },
    minhaEgua: { title: "Minha egua", value: "1", note: "Shining Lady", category: "Plantel" },
    meuGaranhao: { title: "Meu garanhao", value: "1", note: "Dash For Me", category: "Plantel" },

    proximoManejo: { title: "Proximo manejo", value: "15/05", note: "Vermifugacao", category: "Manejo" },
    manejosHoje: { title: "Manejos de hoje", value: "3", note: "Na agenda", category: "Manejo" },
    alertasAtrasados: { title: "Alertas atrasados", value: "2", note: "Revisar hoje", category: "Manejo" },
    proximasVacinas: { title: "Proximas vacinas", value: "5", note: "30 dias", category: "Manejo" },
    vermifugacaoPendente: { title: "Vermifugacao pendente", value: "4", note: "Animais", category: "Manejo" },
    casqueamentoPendente: { title: "Casqueamento pendente", value: "3", note: "Agendar", category: "Manejo" },
    alimentacoesHoje: { title: "Alimentacoes de hoje", value: "12", note: "Programadas", category: "Manejo" },
    baiasOcupadas: { title: "Baias ocupadas", value: "18", note: "No haras", category: "Manejo" },
    alertasAtivos: { title: "Alertas ativos", value: "12", note: "3 para hoje", category: "Manejo" },
    cuidadosPendentes: { title: "Cuidados pendentes", value: "4", note: "Prioridade alta", category: "Manejo" },

    intercorrenciasAbertas: { title: "Intercorrencias abertas", value: "8", note: "Monitoradas", category: "Saude" },
    animaisTratamento: { title: "Animais em tratamento", value: "3", note: "Acompanhando", category: "Saude" },
    examesPendentes: { title: "Exames pendentes", value: "6", note: "Aguardando", category: "Saude" },
    consultasAgendadas: { title: "Consultas agendadas", value: "4", note: "Esta semana", category: "Saude" },
    observacaoClinica: { title: "Animais com observacao clinica", value: "5", note: "Em revisao", category: "Saude" },

    cicloReprodutivo: { title: "Ciclo reprodutivo", value: "D12", note: "Acompanhar cio", category: "Reproducao" },
    matrizesCadastradas: { title: "Matrizes cadastradas", value: "9", note: "Ativas", category: "Reproducao" },
    matrizesPrenhas: { title: "Matrizes prenhas", value: "5", note: "Confirmadas", category: "Reproducao" },
    matrizesVazias: { title: "Matrizes vazias", value: "4", note: "Para cobertura", category: "Reproducao" },
    ciclosReprodutivos: { title: "Ciclos reprodutivos", value: "7", note: "Em acompanhamento", category: "Reproducao" },
    coberturasRealizadas: { title: "Coberturas realizadas", value: "56", note: "Historico", category: "Reproducao" },
    coberturasPendentes: { title: "Coberturas pendentes", value: "6", note: "Aguardando", category: "Reproducao" },
    diagnosticoGestacao: { title: "Diagnostico de gestacao", value: "3", note: "Agendados", category: "Reproducao" },
    partosProximos: { title: "Partos proximos", value: "2", note: "Proximos 30 dias", category: "Reproducao" },
    potrosNascidos: { title: "Potros nascidos", value: "4", note: "Temporada", category: "Reproducao" },
    diasGestacao: { title: "Dias de gestacao", value: "276", note: "Media da matriz", category: "Reproducao" },
    previsaoParto: { title: "Previsao de parto", value: "18/07", note: "Estimativa", category: "Reproducao" },
    alertaPreParto: { title: "Alerta pre-parto", value: "12d", note: "Acompanhar", category: "Reproducao" },
    agendaMonta: { title: "Agenda de monta", value: "3", note: "Solicitacoes", category: "Reproducao" },
    reproducaoAtiva: { title: "Reproducao ativa", value: "11", note: "Processos", category: "Reproducao" },

    coberturasDisponiveis: { title: "Coberturas disponiveis", value: "14", note: "Garanhoes", category: "Comercial" },
    interessados: { title: "Interessados", value: "9", note: "Novos contatos", category: "Comercial" },
    propostasRecebidas: { title: "Propostas recebidas", value: "5", note: "Para avaliar", category: "Comercial" },
    favoritos: { title: "Favoritos", value: "8", note: "Salvos", category: "Comercial" },
    negociacoes: { title: "Negociacoes", value: "12", note: "Em andamento", category: "Comercial" },
    criadoresProximos: { title: "Criadores proximos", value: "16", note: "Na regiao", category: "Comercial" },
    statusComercial: { title: "Status comercial", value: "Ativo", note: "Coberturas abertas", category: "Comercial" }
};

const profileSuggestions = {
    pequenaEgua: ["minhaEgua", "proximoManejo", "cicloReprodutivo", "alertasAtivos"],
    pequenaEguaPrenha: ["diasGestacao", "previsaoParto", "alertaPreParto", "cuidadosPendentes"],
    pequenoGaranhao: ["meuGaranhao", "agendaMonta", "coberturasRealizadas", "statusComercial"],
    produtorMatrizes: ["matrizesCadastradas", "matrizesPrenhas", "partosProximos", "coberturasPendentes"],
    produtorMisto: ["plantelTotal", "manejosHoje", "intercorrenciasAbertas", "reproducaoAtiva"],
    comprador: ["animaisVenda", "coberturasDisponiveis", "favoritos", "negociacoes"],
    padrao: ["plantelTotal", "manejosHoje", "alertasAtivos", "intercorrenciasAbertas"]
};

const profileLabels = {
    pequenaEgua: "Pequeno criador - 1 egua",
    pequenaEguaPrenha: "Pequeno criador - egua prenha",
    pequenoGaranhao: "Pequeno criador - 1 garanhao",
    produtorMatrizes: "Produtor - matrizes",
    produtorMisto: "Produtor - plantel misto",
    comprador: "Comprador sem animais",
    padrao: "Padrao VET7"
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
    message.textContent = "Você já atingiu o limite de 4 cards na tela inicial. Remova um card para adicionar outro.";
    message.hidden = false;
}

function initDashboardConfig() {
    const metrics = window.vet7Metrics || {};
    if (metrics.plantelTotal != null) cards.plantelTotal.value = String(metrics.plantelTotal);
    if (metrics.alertasAtivos != null) cards.alertasAtivos.value = String(metrics.alertasAtivos);
    if (metrics.cuidadosPendentes != null) cards.cuidadosPendentes.value = String(metrics.cuidadosPendentes);
    if (metrics.intercorrenciasAbertas != null) cards.intercorrenciasAbertas.value = String(metrics.intercorrenciasAbertas);
    if (metrics.manejosHoje != null) cards.manejosHoje.value = String(metrics.manejosHoje);

    let activeCards = loadActiveCards();
    const panel = document.querySelector("[data-dashboard-customizer]");
    const profileSelect = document.querySelector("[data-profile-select]");
    const message = document.querySelector("[data-dashboard-message]");

    if (profileSelect) {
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
