const CACHE_NAME = "biolabx-pwa-v3";
const APP_SHELL = ["./", "./index.html", "./manifest.webmanifest", "./assets/biolabx-icon.svg"];
self.addEventListener("install", event => {
  event.waitUntil(caches.open(CACHE_NAME).then(cache => cache.addAll(APP_SHELL)).then(() => self.skipWaiting()));
});
self.addEventListener("activate", event => {
  event.waitUntil(caches.keys().then(keys => Promise.all(keys.filter(key => key !== CACHE_NAME).map(key => caches.delete(key)))).then(() => self.clients.claim()));
});
self.addEventListener("fetch", event => {
  const request = event.request;
  if (request.method !== "GET") return;
  const url = new URL(request.url);
  if (url.origin !== self.location.origin) return;
  event.respondWith((async () => {
    const cached = (request.destination === "document" || url.pathname.endsWith("/index.html") || url.pathname.endsWith("/")) ? null : await caches.match(request);
    if (cached) return cached;
    try {
      const response = await fetch(request);
      if (response && response.ok && (request.destination === "document" || request.destination === "style" || request.destination === "script" || request.destination === "image" || url.pathname.endsWith(".html"))) {
        const cache = await caches.open(CACHE_NAME);
        cache.put(request, response.clone());
      }
      return response;
    } catch (error) {
      if (request.mode === "navigate") return (await caches.match("./index.html")) || (await caches.match("./"));
      throw error;
    }
  })());
});
