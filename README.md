# JSP MVC App

A Jakarta EE 10 web application that demonstrates the MVC pattern using a Servlet as the controller and JSP as the view.

---

## Purpose

This application collects a user's name, favorite food, and age through an HTML form. A servlet processes the input, classifies the user as a minor or adult, and forwards the data to a JSP result page that displays everything using Expression Language (EL).

---

## MVC Flow
Browser (index.jsp)
│
│  POST /process
▼
HelloServlet.java  ← Controller
│  Reads name, food, age from form
│  Classifies age as minor or adult
│  Builds a message string
│  Sets request attributes
│  Forwards via RequestDispatcher
▼
result.jsp  ← View
│  Reads request attributes using EL
│  Displays name, food, age, category, message
│  No Java logic, no scriptlets
▼
Browser (result page)

---

## How to Run

### Requirements
- Java 21
- Maven
- Payara Server 6

### Steps
1. Clone the repository
2. Open in IntelliJ IDEA
3. Configure Payara 6 as the application server
4. Click Run
5. Open your browser and navigate to the URL below

---

## URL
http://localhost:8080/jsp-mvc-app-1.0-SNAPSHOT/index.jsp

---

## File Structure
jsp-mvc-app/
├── pom.xml
├── README.md
└── src/
└── main/
├── java/
│   └── io/github/merubs/jspmvcapp/
│       └── HelloServlet.java   ← Controller
└── webapp/
├── index.jsp               ← Input form
├── result.jsp              ← Result display
└── WEB-INF/
└── web.xml

---

## Key Design Decisions

| Concern | Handled By |
|---|---|
| HTML form input | `index.jsp` |
| Reading parameters, logic, forwarding | `HelloServlet.java` |
| Displaying results | `result.jsp` using EL only |
| No scriptlets in JSP | EL used throughout |
| No HTML generated in servlet | All display delegated to JSP |
| No instance variables for request data | All data stored in request scope |
