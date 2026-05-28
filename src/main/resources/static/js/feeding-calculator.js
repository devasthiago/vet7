function parseNumber(value) {
    return Number(String(value).replace(",", ".")) || 0;
}

function formatKg(value) {
    return `${value.toFixed(1).replace(".", ",")} kg`;
}

function getNeedRate(finality) {
    const rates = {
        reproducao: 2.2,
        manutencao: 2.0,
        atletaLeve: 2.5,
        atletaIntenso: 2.8,
        crescimento: 2.7
    };
    return rates[finality] || 2.5;
}

function getForageRate(finality) {
    if (finality === "atletaIntenso") return 1.3;
    if (finality === "crescimento") return 1.4;
    return 1.5;
}

function initFeedingCalculator() {
    const form = document.querySelector("[data-feeding-form]");
    if (!form) return;

    const output = document.querySelector("[data-feeding-output]");
    const totalEl = document.querySelector("[data-feed-total]");
    const forageEl = document.querySelector("[data-feed-forage]");
    const concentrateEl = document.querySelector("[data-feed-concentrate]");
    const waterEl = document.querySelector("[data-feed-water]");
    const noteEl = document.querySelector("[data-feed-note]");

    function calculate() {
        const weight = parseNumber(form.peso.value);
        const finality = form.finalidade.value;
        const rate = getNeedRate(finality);
        const forageRate = getForageRate(finality);

        if (weight <= 0) return;

        const total = weight * (rate / 100);
        const forage = Math.max(weight * (forageRate / 100), total * 0.5);
        const concentrate = Math.max(total - forage, 0);
        const waterMin = weight * 0.074;
        const waterMax = weight * 0.116;

        totalEl.textContent = formatKg(total);
        forageEl.textContent = formatKg(forage);
        concentrateEl.textContent = formatKg(concentrate);
        waterEl.textContent = `${waterMin.toFixed(0)} a ${waterMax.toFixed(0)} L`;

        const mealText = concentrate > 2.5
            ? "Divida o concentrado em pelo menos 2 a 3 refeicoes."
            : "Concentrado dentro de um limite confortavel por refeicao.";
        noteEl.textContent = `${rate.toString().replace(".", ",")}% do peso vivo. ${mealText}`;
        output.hidden = false;
    }

    form.addEventListener("input", calculate);
    form.addEventListener("submit", event => {
        event.preventDefault();
        calculate();
    });

    calculate();
}

document.addEventListener("DOMContentLoaded", initFeedingCalculator);
