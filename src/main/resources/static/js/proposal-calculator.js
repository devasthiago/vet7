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

function initProposalCalculator() {
    const form = document.querySelector("[data-proposal-form]");
    initProposalToggle();
    if (!form) return;

    const quantity = form.querySelector("[data-proposal-quantity]");
    const unit = form.querySelector("[data-proposal-unit]");
    const summary = form.querySelector("[data-proposal-total]");
    const reference = form.querySelector("[data-reference-value]");

    if (unit && reference && !unit.value) {
        unit.value = reference.dataset.numericValue || "";
    }

    function updateTotal() {
        const amount = Math.max(Number.parseInt(quantity.value, 10) || 1, 1);
        const unitValue = parseCurrency(unit.value);
        const total = amount * unitValue;
        summary.textContent = `${amount}x R$ ${formatCurrency(unitValue)} = R$ ${formatCurrency(total)}`;
    }

    quantity.addEventListener("input", updateTotal);
    unit.addEventListener("input", updateTotal);
    updateTotal();
}

function initProposalToggle() {
    const panel = document.querySelector("[data-proposal-panel]");
    const openButton = document.querySelector("[data-proposal-toggle]");
    const closeButton = document.querySelector("[data-proposal-close]");
    if (!panel || !openButton) return;

    function showProposal() {
        panel.hidden = false;
        panel.classList.add("is-open");
        openButton.setAttribute("aria-expanded", "true");
        window.requestAnimationFrame(() => {
            panel.scrollIntoView({ behavior: "smooth", block: "start" });
        });
    }

    function hideProposal() {
        panel.hidden = true;
        panel.classList.remove("is-open");
        openButton.setAttribute("aria-expanded", "false");
    }

    openButton.setAttribute("aria-expanded", "false");
    openButton.addEventListener("click", showProposal);
    if (closeButton) {
        closeButton.addEventListener("click", hideProposal);
    }
}

document.addEventListener("DOMContentLoaded", initProposalCalculator);
