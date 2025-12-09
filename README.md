# TINTME™ - Public Chat & Widget Management Platform

[![License](https://img.shields.io/badge/License-Proprietary-red.svg)](LICENSE.md)
[![Copyright](https://img.shields.io/badge/Copyright-%C2%A9%202025%20Gabriele-blue.svg)](COPYRIGHT.md)
[![Version](https://img.shields.io/badge/Version-1.0.0-green.svg)](pom.xml)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.17-brightgreen.svg)](https://spring.io/projects/spring-boot)

---

## 🚀 Overview

**TINTME™** is a proprietary Java-based desktop application that provides a comprehensive platform for creative color-focused social interaction and real-time communication. Built with Spring Boot and JavaFX, it offers a modern, secure, and feature-rich user experience centered around color expression and artistic collaboration.

**Official Website**: https://www.tintme.com  
**Owner**: Gabriele  
**Contact**: gabriele@tintme.com

---

## ⚠️ Copyright Notice

```
Copyright © 2025 Gabriele. All Rights Reserved.

TINTME™ is a registered trademark of Gabriele.

This software is proprietary and confidential. Unauthorized copying,
distribution, modification, or use of this software, via any medium,
is strictly prohibited without prior written permission.

For licensing inquiries: gabriele@tintme.com
```

**See [COPYRIGHT.md](COPYRIGHT.md) and [LICENSE.md](LICENSE.md) for full legal terms.**

---

## 🚀 Quick Start (Setup Automatico)

### macOS

Per installare e avviare l'applicazione con un solo comando:

```bash
# 1. Scarica o clona il progetto
git clone [url-del-repository]
cd tintme-java

# 2. Esegui il setup automatico (installa Java 21, Maven e compila)
./setup.sh

# 3. Avvia l'applicazione
./run-app.sh
```

### Linux (Ubuntu/Debian/Fedora/Arch)

```bash
# 1. Scarica o clona il progetto
git clone [url-del-repository]
cd tintme-java

# 2. Esegui il setup automatico per Linux
./setup-linux.sh

# 3. Avvia l'applicazione
./run-app.sh
```

### Windows

```batch
# 1. Scarica o clona il progetto
git clone [url-del-repository]
cd tintme-java

# 2. Esegui il setup automatico (click destro → Esegui come amministratore)
setup.bat

# 3. Avvia l'applicazione
run-app.bat
```

### Cosa fa lo script di setup?

Lo script installerà automaticamente:
- ☕ **Java 21** (Temurin JDK su macOS, OpenJDK su Linux/Windows)
- 📦 **Apache Maven**
- 🔨 Compilerà il progetto creando `app.jar`

**Nessuna configurazione manuale richiesta!** 🎉

> 📖 Per istruzioni dettagliate o installazione manuale, consulta [INSTALL.md](INSTALL.md)

---

## ✨ Features

### 🔐 User Authentication
- Secure registration and login system
- BCrypt password encryption
- Role-based access control (ADMIN/USER)
- Session management

### 💬 Public Chat
- Real-time messaging with WebSocket (STOMP)
- Persistent message history
- User presence indicators
- Message timestamps

### 🤖 AI Moderation System
- **Automatic Content Analysis**: Detects hate speech, racism, offensive content
- **3-Strike Warning System**: Progressive warnings with severity levels
- **Intelligent Ban System**: Automatic timeouts and bans based on behavior
  - 1-hour timeout (≥3 points)
  - 24-hour timeout (≥5 points or 3 warnings)
  - 7-day ban (≥7 points or 5 warnings)
  - Permanent ban (≥10 points)
- **Severity Levels**: LOW, MEDIUM, HIGH, CRITICAL
- **Pattern Matching**: Advanced regex-based content detection

### 🎮 Experience & Leveling System
- **Dynamic XP System**: Earn experience points for activities
  - 💬 Send message: +5 XP
  - 📝 Publish post: +15 XP
  - 📸 Share story: +10 XP
  - ❤️ Receive like: +2 XP
  - 💭 Receive comment: +3 XP
  - 🌅 Daily login: +10 XP
- **Progressive Leveling**: Level up based on accumulated XP
  - Formula: Level N requires N × 100 XP
  - Level 1→2: 100 XP, Level 2→3: 200 XP, etc.
- **7 Level Tiers** with unique colors and titles:
  - 🔰 Novizio (Levels 1-4) - Gray
  - 🔵 Principiante (Levels 5-9) - Blue
  - 🟢 Esperto (Levels 10-19) - Green
  - 🟠 Veterano (Levels 20-29) - Orange
  - 🔴 Maestro (Levels 30-49) - Red
  - 🟣 Leggenda (Levels 50-74) - Purple
  - 🟡 Divino (Level 75+) - Gold
- **Profile Image Enhancement**: Automatic XP bar overlay on profile pictures
  - Circular level border with color-coded ring
  - Level badge in top-right corner
  - Progress bar showing current level completion
  - Real-time XP tracking
- **Leaderboard**: Global ranking of top players by level and XP
- **Admin XP Awards**: Moderators can manually grant XP bonuses

### 📱 Private Chat
- One-to-one private messaging
- Shareable invitation links
- Chat report system with 6 categories:
  - 🚫 Harassment
  - ⚠️ Hate Speech
  - 📧 Spam
  - 🔞 Inappropriate Content
  - 💀 Threats
  - 📝 Other
- AI-powered automatic review of reported chats

### 🎨 Widget Management
- Create custom widgets
- Browse widget gallery
- View widget details
- Persistent storage

### 🛡️ Security Features
- CSRF protection
- XSS prevention
- SQL injection protection
- Secure session cookies
- HTTP-only cookies

---

## 🏗️ Architecture

### Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Language** | Java | 21.0.9 |
| **Framework** | Spring Boot | 2.7.17 |
| **UI** | JavaFX | 21.0.1 |
| **Build Tool** | Maven | 3.9+ |
| **Database** | H2 (in-memory) | Latest |
| **ORM** | Hibernate/JPA | 5.6.15 |
| **Messaging** | WebSocket/STOMP | Latest |
| **Security** | Spring Security Crypto | 5.8.10 |

### Project Structure

```
widgetable-java/
├── src/
│   ├── main/
│   │   ├── java/com/example/widgetable/
│   │   │   ├── desktop/           # JavaFX Controllers
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── MainController.java
│   │   │   │   └── PrivateChatController.java
│   │   │   ├── model/             # JPA Entities
│   │   │   │   ├── tintmeUserApp.java
│   │   │   │   ├── tintmeMessageApp.java
│   │   │   │   ├── tintmeWarning.java
│   │   │   │   ├── tintmeUserBan.java
│   │   │   │   └── tintmeChatReport.java
│   │   │   ├── repository/        # JPA Repositories
│   │   │   ├── service/           # Business Logic
│   │   │   │   ├── tintmeChatServiceApp.java
│   │   │   │   ├── tintmePrivateChatService.java
│   │   │   │   └── tintmeModerationService.java (AI)
│   │   │   └── tintmeApp.java     # Main Application
│   │   └── resources/
│   │       ├── fxml/              # JavaFX Layouts
│   │       ├── css/               # Stylesheets
│   │       ├── application.properties
│   │       └── banner.txt
│   └── test/                      # Unit Tests
├── COPYRIGHT.md                   # Copyright Notice
├── LICENSE.md                     # License Agreement
├── PRIVACY_POLICY.md              # Privacy Policy
├── TERMS_OF_SERVICE.md            # Terms of Service
├── DOMAIN_SETUP.md                # Deployment Guide
└── pom.xml                        # Maven Configuration
```

---

## 📋 Requirements

### System Requirements

- **OS**: macOS, Windows, Linux
- **Java**: JDK 21 or higher
- **Maven**: 3.9+ 
- **Memory**: 512 MB RAM minimum, 1 GB recommended
- **Disk**: 200 MB free space

### Development Requirements

- **IDE**: IntelliJ IDEA (recommended), Eclipse, VS Code
- **Git**: For version control
- **JavaFX SDK**: 21.0.1 (included in dependencies)

---

## 🚀 Getting Started

### 1. Prerequisites Installation

#### Install Java 21 (Temurin recommended)

**macOS**:
```bash
brew install --cask temurin21
```

**Linux**:
```bash
sudo apt install openjdk-21-jdk
```

**Windows**:  
Download from https://adoptium.net/

#### Set JAVA_HOME

**macOS/Linux**:
```bash
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

**Windows**:
```cmd
setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-21"
setx PATH "%JAVA_HOME%\bin;%PATH%"
```

### 2. Clone Repository

```bash
git clone https://github.com/ginfrancogino-jpg/app-java.git
cd widgetable-java
```

### 3. Build Project

```bash
# Clean build (skip tests for faster build)
mvn clean package -DskipTests

# Build with tests
mvn clean package
```

### 4. Run Application

```bash
# Run as JavaFX desktop application
mvn clean javafx:run

# Alternative: Run as Spring Boot web app
mvn spring-boot:run
```

### 5. Access Application

**Desktop Mode (JavaFX)**:  
The application window opens automatically.

**Web Mode (Spring Boot)**:  
- Main: http://localhost:8080/
- Chat: http://localhost:8080/chat
- Widgets: http://localhost:8080/widgets
- H2 Console: http://localhost:8080/h2-console

---

## 🔑 Default Credentials

**Username**: `gabriele`  
**Password**: `23689`  
**Role**: ADMIN

**Note**: Change default password after first login in production.

---

## ⚙️ Configuration

### Application Properties

**File**: `src/main/resources/application.properties`

```properties
# Application Info
application.title=Tintme - Public Chat & Widget Management
application.version=1.0.0

# Server
server.port=8080

# Database (H2 In-Memory)
spring.datasource.url=jdbc:h2:mem:tintme_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# DevTools (disabled for stability)
spring.devtools.restart.enabled=false
spring.devtools.livereload.enabled=false
```

---

## 📊 Database Schema

### Tables

- **tintme_user_app**: User accounts
- **tintme_message_app**: Public chat messages
- **tintme_private_message**: Private chat messages
- **tintme_private_chat**: Private chat sessions
- **tintme_widget_app**: User widgets
- **tintme_warning**: User warnings (moderation)
- **tintme_user_ban**: User bans/timeouts
- **tintme_chat_report**: Private chat reports

---

## 🧪 Testing

### Run Unit Tests

```bash
mvn test
```

### Run Integration Tests

```bash
mvn verify
```

### Code Coverage

```bash
mvn clean test jacoco:report
```

Report: `target/site/jacoco/index.html`

---

## 📦 Deployment

See **[DOMAIN_SETUP.md](DOMAIN_SETUP.md)** for comprehensive deployment guide including:

- Domain registration (tintme.com)
- DNS configuration
- SSL/HTTPS setup
- Cloud deployment (Azure, AWS, Heroku)
- VPS self-hosting
- Database migration to production
- Monitoring and analytics

---

## 🛡️ Security

### Best Practices

✅ Passwords encrypted with BCrypt (strength 12)  
✅ CSRF protection enabled  
✅ XSS prevention with input sanitization  
✅ SQL injection protection via JPA  
✅ Secure session cookies (HttpOnly, Secure, SameSite)  
✅ Rate limiting on authentication  
✅ AI moderation for content safety  

### Security Audits

Regular security audits are conducted. Report vulnerabilities to: gabriele@tintme.com

---

## 📜 Legal

### Copyright

**© 2025 Gabriele. All Rights Reserved.**

See [COPYRIGHT.md](COPYRIGHT.md) for full copyright notice.

### License

This software is licensed under a **Proprietary License**.

See [LICENSE.md](LICENSE.md) for full license terms.

### Trademark

**TINTME™** is a registered trademark of Gabriele.

Unauthorized use of the trademark is prohibited.

### Privacy

See [PRIVACY_POLICY.md](PRIVACY_POLICY.md) for data collection and usage.

### Terms

See [TERMS_OF_SERVICE.md](TERMS_OF_SERVICE.md) for usage terms.

---

## 🤝 Contributing

This is **proprietary software**. Contributions are **not accepted** from external parties.

For feature requests or bug reports, contact: gabriele@tintme.com

---

## 📞 Support

**Owner**: Gabriele  
**Email**: gabriele@tintme.com  
**Website**: https://www.tintme.com

**Support Hours**: Monday - Friday: 9:00 - 18:00 CET  
**Response Time**: Within 7 business days

---

## 🗺️ Roadmap

### Version 1.1.0 (Q1 2026)
- Enhanced AI moderation with sentiment analysis
- Multi-language support (Italian, English, Spanish)
- Voice messages in chat
- File sharing in private chats

### Version 2.0.0 (Q3 2026)
- End-to-end encryption for private chats
- Video/audio calls
- Cloud sync across devices

---

## 📝 Changelog

### Version 1.0.0 (2025-11-30) - Initial Release

✨ **Features**: User authentication, Public/Private chat, AI moderation, Widget management  
🔒 **Security**: Copyright protection, Proprietary license, GDPR compliance  
📚 **Documentation**: Complete legal documentation

---

<div align="center">

**Made with ❤️ by Gabriele**

**TINTME™** - Connecting People, Protecting Communities

---

**© 2025 Gabriele. All Rights Reserved.**  
**TINTME™ is a registered trademark.**

**Proprietary Software - Unauthorized Use Prohibited**

</div>