# TINTME™ - Domain Configuration & Bug Reporting System

## 🌐 Official Domain

**Primary Domain**: `https://www.tintme.com`  
**Owner**: Gabriele Caselli  
**Contact Email**: Per segnalazioni bug → https://www.tintme.com/support/report

---

## 🐛 Sistema di Segnalazione Bug

### URL Pubblici
- **Form Segnalazione**: `https://www.tintme.com/support/report`
- **Le Mie Segnalazioni**: `https://www.tintme.com/support/my-reports` (richiede login)
- **Pannello Admin**: `https://www.tintme.com/support/admin/reports` (solo admin)

### Caratteristiche
- ✅ Form accessibile anche senza login
- ✅ Email obbligatoria per ricevere aggiornamenti
- ✅ Categorie: Bug, Crash, UI Issue, Performance, Feature Request
- ✅ Priorità: Low, Medium, High, Critical
- ✅ Stati: Open, In Progress, Resolved, Closed
- ✅ Auto-detect browser e sistema operativo
- ✅ Pannello admin completo per gestire segnalazioni

---

## 📋 Domain Registration Steps

### 1. Acquisto del Dominio

Puoi registrare il dominio **tintme.com** tramite questi provider:

#### Provider Consigliati (Italia):
- **Register.it** - https://www.register.it
- **Aruba.it** - https://www.aruba.it
- **GoDaddy** - https://www.godaddy.com/it-it
- **Namecheap** - https://www.namecheap.com

#### Costo Stimato:
- **tintme.com**: €10-20/anno
- **tintme.it**: €5-15/anno (alternativa italiana)

### 2. Configurazione DNS

Dopo aver acquistato il dominio, configura i record DNS:

```dns
# Record A (indirizzo IPv4)
Type: A
Host: @
Value: [IP_DEL_TUO_SERVER]
TTL: 3600

# Record A per www
Type: A
Host: www
Value: [IP_DEL_TUO_SERVER]
TTL: 3600

# Record CNAME (alternativo per www)
Type: CNAME
Host: www
Value: tintme.com
TTL: 3600

# Record MX (per email)
Type: MX
Host: @
Value: mail.tintme.com
Priority: 10
TTL: 3600
```

### 3. Configurazione Email

Configura email professionale: **gabriele@tintme.com**

#### Opzioni:
1. **Google Workspace** (€5.75/utente/mese)
   - Gmail professionale
   - Drive, Calendar, Meet inclusi
   
2. **Microsoft 365** (€4.20/utente/mese)
   - Outlook professionale
   - Office apps incluse

3. **Email Provider del Domain Registrar**
   - Spesso inclusa gratuitamente
   - Funzioni base

---

## 🚀 Deployment Options

### Opzione 1: Azure (Consigliato per Java Spring Boot)

```bash
# 1. Crea account Azure
# https://azure.microsoft.com/it-it/free/

# 2. Installa Azure CLI
brew install azure-cli

# 3. Login
az login

# 4. Crea Resource Group
az group create --name tintme-rg --location westeurope

# 5. Crea App Service Plan
az appservice plan create --name tintme-plan --resource-group tintme-rg --sku B1 --is-linux

# 6. Crea Web App
az webapp create --resource-group tintme-rg --plan tintme-plan --name tintme --runtime "JAVA:21-java21"

# 7. Deploy
mvn clean package
az webapp deploy --resource-group tintme-rg --name tintme --src-path target/tintme-1.0.0.jar

# 8. Configura dominio custom
az webapp config hostname add --webapp-name tintme --resource-group tintme-rg --hostname www.tintme.com
```

**Costo**: ~€12/mese (B1 tier)

---

### Opzione 2: AWS (Amazon Web Services)

```bash
# 1. Installa AWS CLI
brew install awscli

# 2. Configura credenziali
aws configure

# 3. Usa Elastic Beanstalk
eb init -p java-21 tintme-app
eb create tintme-env

# 4. Deploy
mvn clean package
eb deploy
```

**Costo**: ~€15-25/mese (t2.small instance)

---

### Opzione 3: Heroku (Più Semplice)

```bash
# 1. Installa Heroku CLI
brew tap heroku/brew && brew install heroku

# 2. Login
heroku login

# 3. Crea app
heroku create tintme

# 4. Aggiungi buildpack Java
heroku buildpacks:set heroku/java

# 5. Deploy
git push heroku main

# 6. Configura dominio
heroku domains:add www.tintme.com
```

**Costo**: €7/mese (Hobby tier) - €25/mese (Professional)

---

### Opzione 4: VPS Self-Hosted

Provider consigliati:
- **DigitalOcean**: $6/mese
- **Linode**: $5/mese  
- **Hetzner**: €4/mese (EU)

```bash
# Setup su Ubuntu Server
# 1. Installa Java 21
sudo apt update
sudo apt install openjdk-21-jdk

# 2. Installa Nginx
sudo apt install nginx

# 3. Configura reverse proxy
sudo nano /etc/nginx/sites-available/tintme

# Configurazione Nginx:
server {
    listen 80;
    server_name tintme.com www.tintme.com;
    
    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}

# 4. Installa SSL (Let's Encrypt)
sudo apt install certbot python3-certbot-nginx
sudo certbot --nginx -d tintme.com -d www.tintme.com

# 5. Crea systemd service
sudo nano /etc/systemd/system/tintme.service

[Unit]
Description=Tintme Application
After=syslog.target

[Service]
User=ubuntu
ExecStart=/usr/bin/java -jar /home/ubuntu/tintme-1.0.0.jar
SuccessExitStatus=143
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target

# 6. Avvia servizio
sudo systemctl enable tintme
sudo systemctl start tintme
```

---

## 🔒 SSL/HTTPS Configuration

### Let's Encrypt (Gratuito)

```bash
# Installazione automatica
sudo certbot --nginx -d tintme.com -d www.tintme.com

# Rinnovo automatico
sudo certbot renew --dry-run
```

### CloudFlare (Gratuito + CDN)

1. Registra account su https://www.cloudflare.com
2. Aggiungi dominio tintme.com
3. Cambia nameserver presso il registrar
4. Attiva SSL/TLS (Full mode)
5. Attiva "Always Use HTTPS"

**Vantaggi**:
- SSL gratuito
- CDN globale
- DDoS protection
- Cache automatica

---

## 📊 Database Configuration

### Production Database (invece di H2 in-memory)

#### Opzione 1: PostgreSQL su Azure

```bash
az postgres server create \
  --resource-group tintme-rg \
  --name tintme-db \
  --location westeurope \
  --admin-user tintmeadmin \
  --admin-password [PASSWORD] \
  --sku-name B_Gen5_1
```

#### Opzione 2: MySQL su AWS RDS

```bash
aws rds create-db-instance \
  --db-instance-identifier tintme-db \
  --db-instance-class db.t3.micro \
  --engine mysql \
  --master-username admin \
  --master-user-password [PASSWORD] \
  --allocated-storage 20
```

#### Aggiorna application.properties:

```properties
# PostgreSQL
spring.datasource.url=jdbc:postgresql://tintme-db.postgres.database.azure.com:5432/tintme
spring.datasource.username=tintmeadmin@tintme-db
spring.datasource.password=${DB_PASSWORD}
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

---

## 🔐 Security Hardening

### 1. Application Security

```properties
# src/main/resources/application-prod.properties

# Disabilita H2 console in production
spring.h2.console.enabled=false

# Security headers
server.servlet.session.cookie.secure=true
server.servlet.session.cookie.http-only=true
server.servlet.session.cookie.same-site=strict

# HTTPS redirect
server.ssl.enabled=true
security.require-ssl=true
```

### 2. Firewall Rules

```bash
# UFW (Ubuntu)
sudo ufw allow 22/tcp    # SSH
sudo ufw allow 80/tcp    # HTTP
sudo ufw allow 443/tcp   # HTTPS
sudo ufw enable
```

---

## 📈 Monitoring & Analytics

### Google Analytics Setup

1. Crea account: https://analytics.google.com
2. Aggiungi property per tintme.com
3. Ottieni Tracking ID: G-XXXXXXXXXX

### Application Insights (Azure)

```xml
<!-- pom.xml -->
<dependency>
    <groupId>com.microsoft.azure</groupId>
    <artifactId>applicationinsights-spring-boot-starter</artifactId>
    <version>2.6.4</version>
</dependency>
```

---

## 💰 Total Cost Estimation

### Setup Minimo (Anno 1):

| Servizio | Costo/Anno |
|----------|------------|
| Dominio tintme.com | €15 |
| Hosting Heroku Hobby | €84 |
| Email Google Workspace | €69 |
| SSL Let's Encrypt | €0 (gratuito) |
| **TOTALE** | **€168/anno (~€14/mese)** |

### Setup Professionale:

| Servizio | Costo/Anno |
|----------|------------|
| Dominio tintme.com | €15 |
| Azure App Service B1 | €144 |
| Azure PostgreSQL | €120 |
| Email Google Workspace | €69 |
| CloudFlare Pro | €240 |
| **TOTALE** | **€588/anno (~€49/mese)** |

---

## 📝 Trademark Registration

### Registrazione Marchio TINTME™

#### Italia (UIBM):
- **Costo**: €101 (domanda online)
- **Sito**: https://uibm.mise.gov.it
- **Tempo**: 12-18 mesi
- **Validità**: 10 anni (rinnovabile)

#### Europa (EUIPO):
- **Costo**: €850 (1 classe), €900 (2 classi)
- **Sito**: https://euipo.europa.eu
- **Tempo**: 4-6 mesi
- **Validità**: 10 anni

#### Classi Suggerite:
- **Classe 9**: Software, applicazioni
- **Classe 38**: Servizi di telecomunicazione, chat
- **Classe 42**: Servizi di sviluppo software

---

## 🎯 Go Live Checklist

- [ ] Dominio tintme.com acquistato
- [ ] DNS configurato
- [ ] Email gabriele@tintme.com attiva
- [ ] SSL/HTTPS attivato
- [ ] Database production configurato
- [ ] Application deployed
- [ ] Backup automatici attivi
- [ ] Monitoring configurato
- [ ] Privacy Policy pubblicata
- [ ] Terms of Service pubblicati
- [ ] Cookie Policy (GDPR)
- [ ] Marchio registrato
- [ ] Google Analytics attivo

---

## 📞 Support & Maintenance

**Owner**: Gabriele  
**Email**: gabriele@tintme.com  
**Domain**: https://www.tintme.com  
**License**: Proprietary (see LICENSE.md)  
**Copyright**: © 2025 Gabriele. All Rights Reserved.

---

**TINTME™** is a registered trademark of Gabriele.  
Unauthorized use is prohibited and subject to legal action.
