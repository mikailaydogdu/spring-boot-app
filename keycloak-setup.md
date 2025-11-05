# Keycloak Realm ve Client Kurulum Rehberi

## Hızlı Başlangıç (Master Realm ile)

Master realm'i kullanmak için `application.properties` dosyasını güncelleyin:

```properties
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:8080/auth/realms/master
keycloak.realm=master
```

## Yeni Realm Oluşturma (Önerilen)

### 1. Keycloak Admin Konsoluna Giriş

1. Tarayıcınızda şu adrese gidin: `http://localhost:8080/auth`
2. **Administration Console**'a tıklayın
3. Kullanıcı adı: `admin`
4. Şifre: `admin`

### 2. Yeni Realm Oluşturma

1. Sol üst köşedeki realm dropdown'dan **"Create Realm"** seçin
2. Realm name: `myrealm` (veya istediğiniz isim)
3. **Enabled: ON** olmalı
4. **Create** butonuna tıklayın

### 3. Client Oluşturma

1. Sol menüden **Clients** seçin
2. Sağ üst köşedeki **Create client** butonuna tıklayın
3. **General Settings**:
   - Client ID: `springboot-app`
   - Client Protocol: `openid-connect`
   - **Next** butonuna tıklayın

4. **Capability config**:
   - Client authentication: **ON** (Confidential olacak)
   - Authorization: OFF (isteğe bağlı)
   - **Next** butonuna tıklayın

5. **Login settings**:
   - Valid redirect URIs: `http://localhost:8081/*`
   - Web origins: `http://localhost:8081`
   - **Save** butonuna tıklayın

6. **Credentials** sekmesine gidin:
   - Client secret'i kopyalayın (bu değeri `application.properties`'e ekleyeceksiniz)

### 4. application.properties Güncelleme

`src/main/resources/application.properties` dosyasını güncelleyin:

```properties
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:8080/auth/realms/myrealm
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://localhost:8080/auth/realms/myrealm/protocol/openid-connect/certs

keycloak.realm=myrealm
keycloak.auth-server-url=http://localhost:8080/auth
keycloak.resource=springboot-app
keycloak.credentials.secret=YOUR_CLIENT_SECRET_HERE
```

### 5. Test Kullanıcı ve Rol Oluşturma

1. **Users** menüsünden bir kullanıcı oluşturun
2. **Roles** menüsünden `USER` ve `ADMIN` rollerini oluşturun
3. Kullanıcıya bu rolleri atayın

### 6. Spring Boot Uygulamasını Yeniden Başlatma

```bash
docker-compose restart spring-boot-app
```

veya

```bash
docker-compose up -d --build spring-boot-app
```

