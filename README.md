# Real-Time Multilingual Speech-to-Text (STT)

A real-time multilingual Speech-to-Text and Text-to-Speech web application built with **Java, Spring Boot, WebSockets, Spring Data JPA, and MySQL**.

**Live Demo:** https://realtime-multilingual-stt-production.up.railway.app/

---

## Features

- **Real-Time Speech-to-Text (STT):** Live microphone transcription using the Web Speech API and MediaRecorder.
- **Multilingual Support:** Supports **English, Tamil, Hindi, Tanglish, and Hinglish**.
- **Text-to-Speech (TTS):** Instant audio playback of transcribed text.
- **WebSocket Streaming:** Real-time bidirectional communication between the browser and Spring Boot backend.
- **Persistent History:** Automatically stores and retrieves transcription records in **MySQL**.

---

## Tech Stack

- **Backend:** Java 17, Spring Boot, Spring WebMVC, Spring WebSocket, Spring Data JPA (Hibernate), Lombok
- **Frontend:** HTML5, Tailwind CSS, JavaScript (Web Speech API, MediaRecorder, WebSockets)
- **Database:** MySQL
- **Build Tool:** Maven
- **Deployment:** Railway (Native Maven/Railpack build + Railway MySQL)

---

## Project Structure

```text
src/main/java/realtime_multilingual_stt/realtime_multilingual_stt/
├── controller/   # REST API endpoints
├── dto/          # Request/Response data transfer objects
├── model/        # JPA Entity models
├── repository/   # Spring Data JPA repositories
├── service/      # Business logic layer
└── websocket/    # WebSocket configuration and handlers
src/main/resources/
├── static/       # Frontend dashboard (index.html)
└── application.properties
