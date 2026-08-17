# 📇 Contact Management Application

Eine moderne Contact-Management-Anwendung mit einem **Java Backend** und einem **React Frontend**.

Mit der Anwendung können Kontakte erstellt, angezeigt, bearbeitet und gelöscht werden. Zusätzlich können Informationen wie Profilbild, E-Mail-Adresse, Telefonnummer, Land und Status verwaltet werden.

---

## 🚀 Technologien

### Backend

* Java
* Maven
* IntelliJ IDEA
* REST API
* Postman zum Testen der API

### Frontend

* React
* JavaScript
* Vite
* HTML / CSS
* Bootstrap Icons
* Visual Studio Code

### Weitere Tools

* Git
* GitHub
* Postman

---

# 📁 Projektstruktur

Das Projekt besteht aus zwei Hauptteilen:

```text
project/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
└── frontend/
    ├── src/
    ├── public/
    ├── package.json
    ├── package-lock.json
    ├── vite.config.js
    └── index.html
```

> Die tatsächlichen Ordnernamen können je nach deiner GitHub-Struktur angepasst werden.

---

# 🛠️ Voraussetzungen

Bevor das Projekt gestartet wird, müssen folgende Programme installiert sein:

* Java JDK
* IntelliJ IDEA
* Node.js
* npm
* Visual Studio Code
* Git
* Postman

---

# 1. 📥 Projekt von GitHub herunterladen

Repository klonen:

```bash
git clone DEINE_GITHUB_REPOSITORY_URL
```

Danach in den Projektordner wechseln:

```bash
cd DEIN_PROJEKT
```

---

# 2. ☕ Backend einrichten

Das Backend wurde mit **Java und Maven** erstellt.

Öffne den Backend-Ordner mit **IntelliJ IDEA**.

Die wichtigste Datei ist:

```text
pom.xml
```

In dieser Datei befinden sich die Dependencies und Einstellungen des Java-Projekts.

### Backend starten

Falls Maven verwendet wird, kann das Projekt über IntelliJ gestartet werden.

Alternativ kann unter Windows das Maven Wrapper Script verwendet werden:

```bash
mvnw.cmd spring-boot:run
```

Unter Linux/macOS:

```bash
./mvnw spring-boot:run
```

Falls dein Projekt nicht Spring Boot verwendet, starte das Backend über die entsprechende `main`-Klasse in IntelliJ.

Nach dem Start sollte das Backend beispielsweise unter folgendem Port erreichbar sein:

```text
http://localhost:8080
```

> Falls dein Backend einen anderen Port verwendet, hier entsprechend ändern.

---

# 3. 🧪 Backend mit Postman testen

Für die Entwicklung und zum Testen der REST API wurde **Postman** verwendet.

Öffne Postman und erstelle Requests für dein Backend.

Beispiel:

```http
GET http://localhost:8080/contacts
```

Weitere typische Requests:

### Alle Kontakte abrufen

```http
GET /contacts
```

### Einen Kontakt abrufen

```http
GET /contacts/{id}
```

### Einen Kontakt erstellen

```http
POST /contacts
```

Beispiel für JSON:

```json
{
  "name": "Max Mustermann",
  "email": "max@example.com",
  "phone": "0123456789",
  "address": "Musterstraße 1, Berlin",
  "status": "Aktiv"
}
```

### Kontakt bearbeiten

```http
PUT /contacts/{id}
```

### Kontakt löschen

```http
DELETE /contacts/{id}
```

> Die tatsächlichen Endpoints müssen an die im Backend implementierten Controller angepasst werden.

---

# 4. ⚛️ Frontend einrichten

Das Frontend wurde mit **React und Vite** erstellt und mit **Visual Studio Code** entwickelt.

Öffne den Frontend-Ordner in VS Code.

Beispiel:

```bash
cd frontend
```

Danach müssen zuerst die Abhängigkeiten installiert werden:

```bash
npm install
```

---

# 5. ▶️ React Frontend starten

Nach der Installation kann das Frontend gestartet werden:

```bash
npm run dev
```

Vite zeigt anschließend normalerweise eine Adresse wie:

```text
http://localhost:5173
```

Öffne diese Adresse im Browser.

---

# 6. 🔗 Backend und Frontend verbinden

Das React Frontend kommuniziert über REST API mit dem Java Backend.

Der grundsätzliche Ablauf ist:

```text
React Frontend
      │
      │ HTTP Request
      ▼
Java Backend
      │
      │
      ▼
Daten / API
```

Beispiel:

```text
React
  │
  └── GET /contacts
          │
          ▼
      Java Backend
          │
          ▼
      Contact Data
          │
          ▼
        React
```

Achte darauf, dass das Backend läuft, bevor du Funktionen im Frontend verwendest, die Daten von der API benötigen.

---

# 7. 🖥️ Anwendung öffnen

Wenn Backend und Frontend laufen:

### Backend

```text
http://localhost:8080
```

### Frontend

```text
http://localhost:5173
```

Öffne anschließend das Frontend im Browser.

---

# 8. 👤 Funktionen der Anwendung

Die Anwendung bietet unter anderem folgende Funktionen:

* 👥 Kontakte anzeigen
* ➕ Kontakte erstellen
* ✏️ Kontakte bearbeiten
* 🗑️ Kontakte löschen
* 📷 Profilbilder anzeigen
* 📧 E-Mail-Adresse verwalten
* 📞 Telefonnummer verwalten
* 🌍 Land / Adresse anzeigen
* 🟢 Kontaktstatus anzeigen
* 📄 Pagination für mehrere Kontakte
* 🔙 Navigation zurück zur Kontaktliste

---

# 9. 📱 Benutzeroberfläche

Die Kontaktübersicht zeigt die einzelnen Kontakte in übersichtlichen Cards.

Eine Contact Card enthält beispielsweise:

```text
┌─────────────────────────────┐
│  🖼️  Max Mustermann         │
│      Entwickler             │
│                             │
│  📧 max@example.com         │
│  📍 Musterstraße 1, Berlin  │
│  📞 0123456789              │
│  🟢 Aktiv                    │
│                             │
│                 [ Delete ]   │
└─────────────────────────────┘
```

---

# 10. 🧪 Entwicklung mit Postman

Postman wurde verwendet, um das Backend unabhängig vom React Frontend zu testen.

Dadurch können API-Requests bereits getestet werden, bevor das Frontend vollständig implementiert ist.

Beispiel:

```text
Postman
   │
   │ POST /contacts
   ▼
Java Backend
   │
   ▼
Response
```

Anschließend kann dieselbe API vom React Frontend verwendet werden.

---

# 11. 🔧 Entwicklungstools

### Backend – IntelliJ IDEA

Das Java Backend wurde mit IntelliJ IDEA entwickelt.

Typischer Entwicklungsablauf:

```text
IntelliJ IDEA
     │
     ▼
Java Backend
     │
     ▼
REST API
     │
     ▼
Postman
```

### Frontend – Visual Studio Code

Das React Frontend wurde mit Visual Studio Code entwickelt.

```text
VS Code
   │
   ▼
React + Vite
   │
   ▼
Browser
```

---

# 12. 📦 GitHub Repository einrichten

Wenn das Projekt noch nicht auf GitHub ist:

### Git Repository initialisieren

Im Hauptordner:

```bash
git init
```

Dateien hinzufügen:

```bash
git add .
```

Commit erstellen:

```bash
git commit -m "Initial commit"
```

GitHub Repository verbinden:

```bash
git remote add origin DEINE_GITHUB_REPOSITORY_URL
```

Projekt hochladen:

```bash
git branch -M main
git push -u origin main
```

---

# 13. 🔄 Änderungen später auf GitHub hochladen

Nach Änderungen:

```bash
git add .
```

Danach einen Commit erstellen:

```bash
git commit -m "Update contact management application"
```

Und anschließend:

```bash
git push
```

---

# 14. ⚠️ Wichtige Hinweise

Die folgenden Dateien und Ordner sollten normalerweise **nicht** auf GitHub hochgeladen werden:

```text
node_modules/
target/
.idea/
```

Dafür sollte eine `.gitignore` verwendet werden.

Beispiel:

```gitignore
# React
node_modules/
dist/

# Java / Maven
target/

# IntelliJ IDEA
.idea/
*.iml

# VS Code
.vscode/

# Environment files
.env
```

---

# 15. 🏁 Quick Start

Wenn das Repository bereits geklont wurde, kann das Projekt normalerweise mit folgenden Schritten gestartet werden.

### Backend

```bash
cd backend
mvnw.cmd spring-boot:run
```

### Frontend

Neues Terminal öffnen:

```bash
cd frontend
npm install
npm run dev
```

Danach im Browser öffnen:

```text
http://localhost:5173
```

---

# 👨‍💻 Entwicklungsumgebung

| Bereich             | Technologie        |
| ------------------- | ------------------ |
| Backend             | Java               |
| Backend IDE         | IntelliJ IDEA      |
| Build Tool          | Maven              |
| API Testing         | Postman            |
| Frontend            | React              |
| Frontend Build Tool | Vite               |
| Frontend IDE        | Visual Studio Code |
| Versionsverwaltung  | Git / GitHub       |

---

# 📌 Projektstatus

🟢 **In Entwicklung**

Das Projekt wird kontinuierlich erweitert und verbessert.

---

# 📄 Lizenz

Dieses Projekt wurde zu Lern- und Entwicklungszwecken erstellt.
