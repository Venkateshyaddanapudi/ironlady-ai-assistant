# Iron Lady – AI Customer Interaction Assistant

## Overview
This project is an AI-based customer interaction assistant designed for Iron Lady’s website.  
It helps users understand Iron Lady’s programs, scholarships, and career benefits, improving the overall customer and learner journey.

---

## Problem Statement
Users visiting Iron Lady’s platform often have questions about:
- Available programs
- Scholarships and financial support
- Career and leadership growth opportunities

Answering these manually can be time-consuming and inefficient.

---

## Solution
An AI-style assistant that:
- Understands user intent
- Provides instant responses
- Guides users about programs, scholarships, and enrollment
- Improves engagement and reduces support effort

---

## Features
- Program information assistance
- Scholarship and financial support guidance
- Career and leadership growth explanations
- Intent-based intelligent responses
- Simple and user-friendly chat interface

---

## Tech Stack
- Backend: Java, Spring Boot
- Frontend: HTML, CSS, JavaScript
- AI Logic: Intent-based Mock AI (extensible to OpenAI/Gemini)

---

## How It Works
1. User enters a question in the chat interface
2. Frontend sends the request to Spring Boot REST API
3. Backend processes the request using intent-based logic
4. Relevant response is returned to the user

---

## Project Structure

aiassistant  
├── src/main/java  
│ └── com.ironlady.aiassistant  
│ ├── controller  
│ └── service  
├── src/main/resources  
│ └── static  
│ └── index.html  
└── pom.xml  

---

## How to Run
1. Import the project into Eclipse or IntelliJ
2. Run `AiassistantApplication.java` as a Spring Boot App
3. Open browser and visit:

http://localhost:8080/index.html

4. Start asking questions

---

## Future Enhancements
- Integrate real AI APIs (OpenAI / Gemini)
- Add user profiling for personalized recommendations
- Store chat history and analytics
- Multilingual support

---

## Author
Yaddanapudi Venkatesh  
AI & Technology Intern – Assignment Submission