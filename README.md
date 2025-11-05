# Spring Boot + Keycloak + Swagger Entegrasyonu

Bu proje, **Spring Boot** tabanlı bir REST API uygulamasında **Keycloak kimlik doğrulaması** ve **Swagger (OpenAPI)** ile API dokümantasyonu sağlamak için örnek bir yapı sunar.

---

## 📋 Ön Gereksinimler

- Java 17 veya üzeri
- Maven 3.6+
- Docker ve Docker Compose

---

## 🚀 Docker ile Başlatma

Tüm servisleri (Keycloak + Spring Boot) tek komutla başlatın:

```bash
docker-compose up -d
```


### Servis Durumunu Kontrol

```bash
docker-compose ps
```

### Logları İzleme

```bash
docker-compose logs -f
```

### Servisleri Durdurma

```bash
docker-compose down
```
