function initMessages() {
    const modal = document.querySelector("[data-message-modal]");
    const modalTitle = document.querySelector("[data-modal-title]");
    const modalBody = document.querySelector("[data-modal-body]");
    const modalActions = document.querySelector("[data-modal-actions]");
    const thread = document.querySelector("[data-thread]");
    const threadTitle = document.querySelector("[data-thread-title]");
    const threadBody = document.querySelector("[data-thread-body]");

    function openModal(title, body, actions) {
        modalTitle.textContent = title;
        modalBody.innerHTML = body;
        modalActions.innerHTML = actions;
        modal.hidden = false;
    }

    function closeModal() {
        modal.hidden = true;
    }

    function addSystemMessage(text) {
        if (thread.hidden) {
            thread.hidden = false;
        }
        const message = document.createElement("div");
        message.className = "thread-bubble owner";
        message.textContent = text;
        threadBody.appendChild(message);
    }

    function parseCurrency(value) {
        const normalized = value.replace(/\./g, "").replace(",", ".").replace(/[^\d.]/g, "");
        const parsed = Number.parseFloat(normalized);
        return Number.isFinite(parsed) ? parsed : 0;
    }

    function formatCurrency(value) {
        return value.toLocaleString("pt-BR", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        });
    }

    function updateCounterTotal() {
        const quantity = document.querySelector("[data-counter-quantity]");
        const value = document.querySelector("[data-counter-value]");
        const total = document.querySelector("[data-counter-total]");
        if (!quantity || !value || !total) return;

        const amount = Math.max(Number.parseInt(quantity.value, 10) || 1, 1);
        const unitValue = parseCurrency(value.value);
        total.textContent = `${amount}x R$ ${formatCurrency(unitValue)} = R$ ${formatCurrency(amount * unitValue)}`;
    }

    function openThread(card) {
        threadTitle.textContent = card.dataset.threadName || "Conversa";
        threadBody.innerHTML = `<div class="thread-bubble buyer">${card.dataset.threadText || ""}</div>`;
        thread.hidden = false;
    }

    document.addEventListener("click", event => {
        const action = event.target.closest("[data-action]");
        if (action) {
            event.preventDefault();
            event.stopPropagation();

            if (action.dataset.action === "accept") {
                openModal(
                    "Aceitar proposta",
                    "<p>Confirmar aceite da proposta de cobertura?</p>",
                    "<button type='button' data-confirm-accept>Aceitar proposta</button><button type='button' data-close-modal>Cancelar</button>"
                );
            }

            if (action.dataset.action === "reject") {
                openModal(
                    "Recusar proposta",
                    "<p>Confirmar recusa da proposta?</p>",
                    "<button class='danger-action' type='button' data-confirm-reject>Recusar proposta</button><button type='button' data-close-modal>Cancelar</button>"
                );
            }

            if (action.dataset.action === "counter") {
                openModal(
                    "Contraproposta",
                    "<div class='form-grid'><div class='field'><label>Quantidade</label><input data-counter-quantity type='number' min='1' value='2'></div><div class='field'><label>R$ valor unit.</label><input data-counter-value type='text' value='4.500,00'></div><div class='proposal-total'><span>Total da contraproposta</span><strong data-counter-total>2x R$ 4.500,00 = R$ 9.000,00</strong></div></div>",
                    "<button type='button' data-confirm-counter>Enviar contraproposta</button><button type='button' data-close-modal>Cancelar</button>"
                );
                updateCounterTotal();
            }
            return;
        }

        if (event.target.matches("[data-counter-quantity], [data-counter-value]")) {
            updateCounterTotal();
        }
    });

    document.addEventListener("input", event => {
        if (event.target.matches("[data-counter-quantity], [data-counter-value]")) {
            updateCounterTotal();
        }
    });

    document.addEventListener("click", event => {
        if (event.target.closest("[data-close-modal]")) {
            closeModal();
            return;
        }

        if (event.target.closest("[data-confirm-accept]")) {
            closeModal();
            addSystemMessage("Proposta aceita. O comprador recebera a confirmacao para prosseguir com a cobertura.");
            return;
        }

        if (event.target.closest("[data-confirm-reject]")) {
            closeModal();
            addSystemMessage("Ola, Rafael. Agradecemos sua proposta, mas infelizmente ela foi recusada pelo proprietario neste momento.");
            return;
        }

        if (event.target.closest("[data-confirm-counter]")) {
            const quantity = document.querySelector("[data-counter-quantity]").value || "1";
            const value = document.querySelector("[data-counter-value]").value || "0,00";
            closeModal();
            addSystemMessage(`Contraproposta enviada: ${quantity} cobertura(s) por R$ ${value} cada.`);
            return;
        }

        const messageCard = event.target.closest("[data-thread-card]");
        if (messageCard) {
            openThread(messageCard);
            return;
        }

        if (event.target.closest("[data-close-thread]")) {
            thread.hidden = true;
        }
    });
}

document.addEventListener("DOMContentLoaded", initMessages);
