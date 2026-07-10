# 🛒 SmartCart AI

An AI-powered Smart Shopping Assistant built using **React**, **Spring Boot**, and a **Rule-Based Recommendation Engine**. The application analyzes user shopping behavior in real-time and classifies shoppers into different categories while providing personalized recommendations.

---

## 🚀 Live Demo

### 🌐 Frontend
https://smartcart-ai-12ig.vercel.app/

### ⚙️ Backend API
https://smartcart-ai-production-973a.up.railway.app/api

---

# 📸 Features

- ✅ Real-time shopper behavior tracking
- ✅ AI-inspired rule-based classification engine
- ✅ Personalized shopping recommendations
- ✅ Customer confidence score
- ✅ Shopping history tracking
- ✅ Statistics dashboard
- ✅ Responsive React UI
- ✅ RESTful Spring Boot Backend
- ✅ Fully deployed on Vercel & Railway

---

# 🧠 Shopper Classification

The system classifies users into different shopping categories based on their actions.

Examples:

- 🛍️ Casual Shopper
- 💎 Premium Shopper
- ⚡ Impulse Buyer
- 🎯 Deal Hunter
- ❤️ Loyal Customer

Classification updates instantly whenever the user performs an action.

---

# 🏗️ Project Structure

```
SmartCart-AI/
│
├── frontend/          # React + TypeScript + Vite
│
├── backend/           # Spring Boot Backend
│
└── README.md
```

---

# ⚙️ Tech Stack

## Frontend

- React
- TypeScript
- Vite
- Axios
- CSS

## Backend

- Java 21
- Spring Boot
- Maven

## Deployment

- Vercel (Frontend)
- Railway (Backend)
- GitHub

---

# 🔗 REST API

## Get Current Classification

```
GET /api/classification
```

Response

```json
{
  "shopperType": "Premium Shopper",
  "confidence": 92,
  "recommendation": "Offer premium membership."
}
```

---

## Add User Event

```
POST /api/event
```

Request

```json
{
  "eventType": "ADD_TO_CART"
}
```

---

## Reset Session

```
POST /api/reset
```

---

# 🚀 Running Locally

## Clone Repository

```bash
git clone https://github.com/Umangmathur1007/Smartcart-ai.git
```

```
cd Smartcart-ai
```

---

## Frontend

```
cd frontend
```

Install dependencies

```bash
npm install
```

Run

```bash
npm run dev
```

Frontend runs on

```
http://localhost:5173
```

---

## Backend

```
cd backend
```

Run

```bash
./mvnw spring-boot:run
```

or (Windows)

```bash
mvnw.cmd spring-boot:run
```

Backend runs on

```
http://localhost:8080
```

---

# 🌍 Deployment

## Frontend

Hosted on **Vercel**

## Backend

Hosted on **Railway**
