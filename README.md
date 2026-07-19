# 🌦️ Weather-App-FullStack

A **full-stack weather application** built using **Spring Boot (Java)** for the backend and **HTML, CSS, and JavaScript** for the frontend. The application fetches real-time weather data and forecasts using **WeatherAPI** and displays it in a clean, responsive user interface.

---

## 🚀 Features

* 🔍 Search weather by city name
* 🌡️ Display current temperature and weather conditions
* 📅 Show multi-day weather forecast
* 🌅 Display sunrise and sunset information
* 💨 Show humidity, wind speed, and other weather details
* 📱 Responsive frontend design
* 🔗 RESTful backend API built with Spring Boot

---

## 🛠️ Tech Stack

### Backend

* **Java 21**
* **Spring Boot**
* **Maven**
* **REST API**
* **WeatherAPI**

### Frontend

* **HTML5**
* **CSS3**
* **JavaScript (Vanilla JS)**

---

## 📂 Project Structure

```text
Weather-App-FullStack
│
├── Weather-App/          # Spring Boot Backend
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── Weather-App-UI/       # Frontend
│   ├── index.html
│   ├── style.css
│   ├── script.js
│   └── ...
│
└── .gitignore
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the repository

```bash
git clone https://github.com/ArunitaChaubey/Weather-App-FullStack.git
cd Weather-App-FullStack
```

---

### 2️⃣ Configure WeatherAPI Key

Open the backend configuration file:

```text
Weather-App/src/main/resources/application.properties
```

Add your WeatherAPI key:

```properties
weather.api.key=YOUR_API_KEY
```

Get a free API key from: https://www.weatherapi.com/

---

### 3️⃣ Run the Backend

```bash
cd Weather-App
./mvnw spring-boot:run
```

The backend will start on:

```text
http://localhost:8081
```

---

### 4️⃣ Run the Frontend

Open `Weather-App-UI/index.html` in your browser.

> You can also use the **Live Server** extension in VS Code for a better development experience.

---

## 📡 API Endpoints

### Get Current Weather

```http
GET /weather/current/{city}
```

Example:

```http
GET /weather/current/kanpur
```

### Get Weather Forecast

```http
GET /weather/forecast/{city}?days=3
```

Example:

```http
GET /weather/forecast/kanpur?days=3
```

---

## 📸 Screenshots

*Add screenshots of your application here.*

### Home Page
<img width="1870" height="827" alt="Weather" src="https://github.com/user-attachments/assets/eb1edaf8-3a39-4c3d-a999-ee19ab1a80e9" />


### Weather Forecast
<img width="1832" height="767" alt="image" src="https://github.com/user-attachments/assets/800469f5-0c07-46b9-a568-1631697e2e11" />


---

## 🧠 What I Learned

* Building REST APIs with Spring Boot
* Consuming external APIs using Java
* Structuring DTOs for JSON responses
* Connecting frontend and backend applications
* Managing a full-stack project with Git and GitHub

---

## 🔮 Future Improvements

* 🌍 Add geolocation support
* 🌙 Dark/Light mode toggle
* 📊 Hourly forecast charts
* ⭐ Save favorite cities
* 🚀 Deploy backend and frontend online

---

## 👩‍💻 Author

**Arunita Chaubey**

* GitHub: [@ArunitaChaubey](https://github.com/ArunitaChaubey)
* LinkedIn: *Add your LinkedIn profile here*

---

## ⭐ Show Your Support

If you like this project, please consider giving it a **star ⭐** on GitHub!
