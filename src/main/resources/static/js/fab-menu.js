function initFabMenu() {
    document.addEventListener("click", event => {
        const fab = event.target.closest("[data-fab-toggle]");
        const menu = document.querySelector("[data-fab-menu]");

        if (fab && menu) {
            event.preventDefault();
            menu.hidden = !menu.hidden;
            return;
        }

        if (event.target.closest("[data-fab-close]")) {
            menu.hidden = true;
        }
    });
}

document.addEventListener("DOMContentLoaded", initFabMenu);
