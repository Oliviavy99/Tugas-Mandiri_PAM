# Eksperimen HTTP dan REST

## Poin 1 — method, endpoint, dan status

Sesi Chrome tidak menyediakan endpoint DevTools remote-debugging, jadi tab Network tidak dapat dibaca dari sesi ini. Tiga request GET berikut diverifikasi langsung dengan `curl` (tanpa mengikuti redirect); catatan ini bukan hasil observasi DevTools:

| Situs | Method | Endpoint | Status |
|---|---|---|---:|
| example.com | GET | `/` | 200 |
| httpbin.org | GET | `/status/301` | 301 |
| jsonplaceholder.typicode.com | GET | `/users/1` | 200 |
