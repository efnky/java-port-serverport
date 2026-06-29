# java-port-serverport

Bölüm 4 — port tespiti (kaynak regex).

Spring Boot, `application.properties` → `server.port=9090`. Dockerfile YOK (auto-gen yolu).

Beklenen (✅): komuta kaynak regex'i `server.port=9090`'ı yakalar, portu 9090 olarak çıkarır. Endpoint gerçek dinlenen portu raporlar: `java-port-serverport (server.port=9090, actual=9090)`.
