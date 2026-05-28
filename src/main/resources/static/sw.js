const CACHE_NAME = "vet7-demo-v21";
const APP_SHELL = [
    "/",
    "/animais",
    "/animais/novo",
    "/animais/1",
    "/animais/1/editar",
    "/agenda",
    "/atendimento",
    "/guias",
    "/alimentacao",
    "/documentos",
    "/documentos/novo",
    "/documentos/1/editar",
    "/documentos/lixeira",
    "/perfil",
    "/suporte",
    "/configuracoes",
    "/mensagens",
    "/borda",
    "/css/vet7-mobile.css",
    "/js/pwa.js",
    "/js/dashboard-config.js",
    "/js/feeding-calculator.js",
    "/js/messages.js",
    "/js/edge-dashboard.js",
    "/js/fab-menu.js",
    "/img/vet7-reference.png",
    "/img/horse-contact-sheet.jpg",
    "/img/horse-dash-v2.jpg",
    "/img/horse-gunna-v2.jpg",
    "/img/horse-smart-v2.jpg",
    "/img/horse-colonels-v2.jpg",
    "/img/icon-192.png",
    "/img/icon-512.png"
];

self.addEventListener("install", event => {
    event.waitUntil(caches.open(CACHE_NAME).then(cache => cache.addAll(APP_SHELL)));
    self.skipWaiting();
});

self.addEventListener("activate", event => {
    event.waitUntil(
        caches.keys().then(keys => Promise.all(keys.filter(key => key !== CACHE_NAME).map(key => caches.delete(key))))
    );
    self.clients.claim();
});

self.addEventListener("fetch", event => {
    if (event.request.method !== "GET") {
        return;
    }

    if (event.request.mode === "navigate") {
        event.respondWith(
            fetch(event.request)
                .then(response => {
                    const copy = response.clone();
                    caches.open(CACHE_NAME).then(cache => cache.put(event.request, copy));
                    return response;
                })
                .catch(() => caches.match(event.request).then(response => response || caches.match("/")))
        );
        return;
    }

    event.respondWith(
        fetch(event.request)
            .then(response => {
                const copy = response.clone();
                caches.open(CACHE_NAME).then(cache => cache.put(event.request, copy));
                return response;
            })
            .catch(() => caches.match(event.request).then(response => response || caches.match("/")))
    );
});
