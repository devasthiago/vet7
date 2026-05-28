function initEdgeDashboard() {
    const latency = document.querySelector("[data-edge-latency]");
    const score = document.querySelector("[data-welfare-score]");
    const tick = document.querySelector("[data-edge-tick]");

    if (!latency || !score || !tick) return;

    let pulse = 0;
    window.setInterval(() => {
        pulse += 1;
        latency.textContent = `${16 + (pulse % 7)} ms`;
        score.textContent = `${89 + (pulse % 5)}`;
        tick.textContent = pulse % 2 === 0 ? "Atualizando" : "Leitura local";
    }, 2200);
}

document.addEventListener("DOMContentLoaded", initEdgeDashboard);
