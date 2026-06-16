function initDistanceTool() {
    const modal = document.querySelector("[data-distance-modal]");
    const form = document.querySelector("[data-distance-form]");
    const cepInput = document.querySelector("[data-distance-cep]");
    let mode = "all";

    function openModal() {
        cepInput.value = "";
        modal.hidden = false;
        cepInput.focus();
    }

    function closeModal() {
        modal.hidden = true;
    }

    function estimateDistance(originCep, animalCep) {
        const originDigits = originCep.replace(/\D/g, "");
        const targetDigits = animalCep.replace(/\D/g, "");
        const originA = Number.parseInt(originDigits.slice(0, 3), 10) || 600;
        const originB = Number.parseInt(originDigits.slice(-3), 10) || 100;
        const targetA = Number.parseInt(targetDigits.slice(0, 3), 10) || 600;
        const targetB = Number.parseInt(targetDigits.slice(-3), 10) || 100;
        const raw = Math.abs(originA - targetA) * 1.7 + Math.abs(originB - targetB) * 0.11;
        return Math.max(8, Math.round(raw));
    }

    document.addEventListener("click", event => {
        const all = event.target.closest("[data-distance-all]");
        if (all) {
            event.preventDefault();
            event.stopPropagation();
            mode = "all";
            openModal();
            return;
        }

        if (event.target.closest("[data-distance-cancel]")) {
            closeModal();
        }
    });

    form.addEventListener("submit", event => {
        event.preventDefault();

        if (mode === "all") {
            document.querySelectorAll("[data-animal-card]").forEach(card => {
                const output = card.querySelector("[data-distance-output]");
                const animalCep = card.dataset.animalCep || "60000000";
                output.textContent = `${estimateDistance(cepInput.value, animalCep)} km`;
                output.hidden = false;
            });
        }

        closeModal();
    });
}

document.addEventListener("DOMContentLoaded", initDistanceTool);
