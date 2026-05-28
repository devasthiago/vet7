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

document.addEventListener("DOMContentLoaded", initProposalCalculator);
