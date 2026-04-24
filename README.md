# 💬 WebSocket Chat Application (Spring Boot + React)

## 🚀 Overview

This project is a **real-time chat application** built using:

* **Spring Boot (Backend)** with WebSocket & STOMP
* **React (Frontend)** with SockJS & STOMP client

It enables **instant messaging between multiple users** without page refresh using full-duplex communication.

---

## 🧠 Key Features

* 🔄 Real-time messaging (WebSocket)
* 👥 Multiple users support
* ⚡ Instant broadcast to all connected clients
* 🔌 STOMP protocol for messaging
* 🌐 Cross-origin support enabled
* 🎯 Simple and clean UI

---

## 🏗️ Tech Stack

### 🔹 Backend

* Java
* Spring Boot
* Spring WebSocket
* STOMP Protocol

### 🔹 Frontend

* React (Vite)
* SockJS Client
* STOMP.js

---

## 📂 Project Structure

### 🔹 Backend (Spring Boot)

```
src/main/java
 └── Demo_WebSocket
     ├── config
     │    └── WebSocketConfig.java
     ├── controller
     │    └── ChatController.java
     └── model
          └── Message.java
```

### 🔹 Frontend (React)

```
src/
 ├── components/
 │    ├── Chat.jsx
 │    ├── MessageInput.jsx
 │    └── MessageList.jsx
 ├── App.jsx
 ├── App.css
 └── main.jsx
```

---

## ⚙️ Backend Setup (Spring Boot)

### 1️⃣ Create Project

Use Spring Initializr with:

* Maven
* Java
* Dependencies:

  * Spring Web
  * WebSocket
  * DevTools

---

### 2️⃣ WebSocket Configuration

```java
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}
```

---

### 3️⃣ Controller

```java
@Controller
public class ChatController {

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public Message sendMessage(Message message) {
        return message;
    }
}
```

---

### 4️⃣ Model

```java
public class Message {
    private String sender;
    private String content;

    // getters & setters
}
```

---

### ▶️ Run Backend

Run Spring Boot application:

```
http://localhost:8080
```

---

## ⚙️ Frontend Setup (React)

### 1️⃣ Create Project

```
npx create-vite@latest websocket-chat
cd websocket-chat
npm install
```

---

### 2️⃣ Install Dependencies

```
npm install sockjs-client @stomp/stompjs
npm install buffer process
```

---

### 3️⃣ Fix Vite Config

```js
export default {
  define: {
    global: 'window'
  }
}
```

---

### 4️⃣ Main Polyfill (IMPORTANT)

```js
import { Buffer } from "buffer";
import process from "process";

window.global = window;
window.Buffer = Buffer;
window.process = process;
```

---

### ▶️ Run Frontend

```
npm run dev
```

Open:

```
http://localhost:5173
```

---

## 🧪 How to Test

1. Open app in **two browser tabs**
2. Enter different usernames
3. Send messages
4. Messages appear instantly in both tabs

---

## 🔄 How It Works

1. Client connects to WebSocket endpoint `/ws`
2. Sends message to `/app/chat`
3. Server processes message
4. Broadcasts to `/topic/messages`
5. All clients receive message instantly

---

## 📸 Future Enhancements

* 🕒 Message timestamps
* 🟢 Online/offline status
* 🔒 Private messaging
* 💾 Database integration
* 🎨 Advanced UI (WhatsApp style)

---

## 👨‍💻 Author

**Rishabh Wadhwa**
📌 23BAI71442

---

## ⭐ Conclusion

This project demonstrates how to build a **real-time full-stack application** using WebSockets, enabling efficient and instant communication between users.
# 💬 WebSocket Chat Application (Spring Boot + React)

## 🚀 Overview

This project is a **real-time chat application** built using:

* **Spring Boot (Backend)** with WebSocket & STOMP
* **React (Frontend)** with SockJS & STOMP client

It enables **instant messaging between multiple users** without page refresh using full-duplex communication.

---

## 🧠 Key Features

* 🔄 Real-time messaging (WebSocket)
* 👥 Multiple users support
* ⚡ Instant broadcast to all connected clients
* 🔌 STOMP protocol for messaging
* 🌐 Cross-origin support enabled
* 🎯 Simple and clean UI

---

## 🏗️ Tech Stack

### 🔹 Backend

* Java
* Spring Boot
* Spring WebSocket
* STOMP Protocol

### 🔹 Frontend

* React (Vite)
* SockJS Client
* STOMP.js

---

## 📂 Project Structure

### 🔹 Backend (Spring Boot)

```
src/main/java
 └── Demo_WebSocket
     ├── config
     │    └── WebSocketConfig.java
     ├── controller
     │    └── ChatController.java
     └── model
          └── Message.java
```

### 🔹 Frontend (React)

```
src/
 ├── components/
 │    ├── Chat.jsx
 │    ├── MessageInput.jsx
 │    └── MessageList.jsx
 ├── App.jsx
 ├── App.css
 └── main.jsx
```

---

## ⚙️ Backend Setup (Spring Boot)

### 1️⃣ Create Project

Use Spring Initializr with:

* Maven
* Java
* Dependencies:

  * Spring Web
  * WebSocket
  * DevTools

---

### 2️⃣ WebSocket Configuration

```java
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}
```

---

### 3️⃣ Controller

```java
@Controller
public class ChatController {

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public Message sendMessage(Message message) {
        return message;
    }
}
```

---

### 4️⃣ Model

```java
public class Message {
    private String sender;
    private String content;

    // getters & setters
}
```

---

### ▶️ Run Backend

Run Spring Boot application:

```
http://localhost:8080
```

---

## ⚙️ Frontend Setup (React)

### 1️⃣ Create Project

```
npx create-vite@latest websocket-chat
cd websocket-chat
npm install
```

---

### 2️⃣ Install Dependencies

```
npm install sockjs-client @stomp/stompjs
npm install buffer process
```

---

### 3️⃣ Fix Vite Config

```js
export default {
  define: {
    global: 'window'
  }
}
```

---

### 4️⃣ Main Polyfill (IMPORTANT)

```js
import { Buffer } from "buffer";
import process from "process";

window.global = window;
window.Buffer = Buffer;
window.process = process;
```

---

### ▶️ Run Frontend

```
npm run dev
```

Open:

```
http://localhost:5173
```

---

## 🧪 How to Test

1. Open app in **two browser tabs**
2. Enter different usernames
3. Send messages
4. Messages appear instantly in both tabs

---

## 🔄 How It Works

1. Client connects to WebSocket endpoint `/ws`
2. Sends message to `/app/chat`
3. Server processes message
4. Broadcasts to `/topic/messages`
5. All clients receive message instantly

---

## 📸 Future Enhancements

* 🕒 Message timestamps
* 🟢 Online/offline status
* 🔒 Private messaging
* 💾 Database integration
* 🎨 Advanced UI (WhatsApp style)

---

## 👨‍💻 Author

**Rishabh Wadhwa**
📌 23BAI71442

---

## ⭐ Conclusion

This project demonstrates how to build a **real-time full-stack application** using WebSockets, enabling efficient and instant communication between users.

---
<img width="1488" height="612" alt="WhatsApp Image 2026-04-24 at 2 57 51 PM (1)" src="https://github.com/user-attachments/assets/18dd99f7-db16-4653-b217-5ebdbf2aa540" />
<img width="1475" height="634" alt="WhatsApp Image 2026-04-24 at 2 57 51 PM" src="https://github.com/user-attachments/assets/fb4a76f7-5403-4e5a-ae08-e48fdd3f45f0" />

---
