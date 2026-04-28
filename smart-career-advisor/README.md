# 🎯 Smart Career Advisor
### AI-Powered Resume & Job Description Analyzer using Spring AI + Groq (100% FREE)

> **Resume Project** | Spring Boot 3.3 · Spring AI · Groq LLaMA 3 70B · Thymeleaf · REST API

---

## 🌟 What It Does (Real World Impact)

Millions of resumes get rejected by ATS (Applicant Tracking Systems) before a human ever reads them.
**Smart Career Advisor** solves this by:

| Feature | Description |
|---------|-------------|
| 🎯 **ATS Score** | Calculates 0-100 compatibility score between resume & JD |
| 🔍 **Skill Gap Analysis** | Finds matched skills and missing skills instantly |
| 💪 **Strengths Report** | Highlights your strongest selling points for this role |
| 🔧 **Improvement Tips** | Specific, actionable resume improvements |
| 📝 **Cover Letter Generator** | Tailored cover letter using your resume + JD |
| 🎤 **Interview Prep** | Role-specific mock interview questions |
| 🚀 **Next Step** | One concrete action to take immediately |

---

## ⚡ Tech Stack

```
Spring Boot 3.3.5
Spring AI 1.0.0-M3  (OpenAI-compatible client)
Groq API            (FREE — LLaMA 3 70B model)
Thymeleaf           (UI templates)
Lombok              (boilerplate reduction)
Java 17
Maven
```

---

## 🚀 Quick Start (5 Minutes)

### Step 1: Get FREE Groq API Key
1. Go to **https://console.groq.com**
2. Sign up (no credit card needed!)
3. Click **API Keys** → **Create API Key**
4. Copy the key (starts with `gsk_...`)

### Step 2: Configure the App
Open `src/main/resources/application.properties`:

```properties
spring.ai.openai.api-key=YOUR_GROQ_API_KEY_HERE   # ← paste here
spring.ai.openai.base-url=https://api.groq.com/openai
spring.ai.openai.chat.options.model=llama3-70b-8192
```

### Step 3: Run
```bash
mvn spring-boot:run
```

### Step 4: Open Browser
```
http://localhost:8080
```

---

## 📡 REST API Endpoints

### Analyze Resume
```http
POST /api/v1/career/analyze
Content-Type: application/json

{
  "resumeText": "Your full resume text...",
  "jobDescription": "Job description text...",
  "targetRole": "Senior Java Developer"
}
```

**Response:**
```json
{
  "matchScore": 78,
  "scoreLabel": "Good Match",
  "matchedSkills": ["Java", "Spring Boot", "REST APIs"],
  "missingSkills": ["Kubernetes", "Docker"],
  "strengths": ["Strong backend experience", "..."],
  "improvements": ["Add metrics to achievements", "..."],
  "interviewTips": ["Prepare STAR answers for...", "..."],
  "summary": "Strong candidate with...",
  "nextStep": "Add Docker certification to resume"
}
```

### Generate Cover Letter
```http
POST /api/v1/career/cover-letter
```

### Generate Interview Questions
```http
POST /api/v1/career/interview-questions
```

### Health Check
```http
GET /api/v1/career/health
```

---

## 🆓 Free Groq Model Options

Change model in `application.properties`:

| Model | Speed | Quality | Context |
|-------|-------|---------|---------|
| `llama3-70b-8192` | Medium | ⭐⭐⭐⭐⭐ | 8K tokens |
| `llama3-8b-8192` | Fast | ⭐⭐⭐⭐ | 8K tokens |
| `mixtral-8x7b-32768` | Medium | ⭐⭐⭐⭐ | 32K tokens |
| `gemma-7b-it` | Fast | ⭐⭐⭐ | 8K tokens |

---

## 📁 Project Structure

```
smart-career-advisor/
├── src/main/java/com/careeradvisor/
│   ├── SmartCareerAdvisorApplication.java   # Entry point
│   ├── config/
│   │   ├── AiConfig.java                    # Spring AI ChatClient bean
│   │   └── GlobalExceptionHandler.java      # Error handling
│   ├── controller/
│   │   ├── CareerAdvisorController.java      # REST API endpoints
│   │   └── WebController.java               # Thymeleaf UI controller
│   ├── service/
│   │   └── CareerAdvisorService.java         # Core AI logic
│   ├── model/
│   │   └── CareerAnalysis.java               # Response model
│   └── dto/
│       └── AnalysisRequest.java              # Request DTO + validation
├── src/main/resources/
│   ├── application.properties               # ← Configure API key here
│   └── templates/
│       ├── index.html                       # Home/Input form
│       ├── result.html                      # Analysis results
│       └── cover-letter.html               # Cover letter page
└── pom.xml
```

---

## 💡 How Spring AI Works Here

```java
// 1. ChatClient is auto-configured from application.properties
@Bean
public ChatClient chatClient(OpenAiChatModel model) {
    return ChatClient.builder(model)
        .defaultSystem("You are an expert career coach...")
        .build();
}

// 2. Call the AI with a prompt
String response = chatClient.prompt()
    .user(yourPrompt)
    .call()
    .content();

// 3. Parse the structured response
CareerAnalysis analysis = parseAIResponse(response);
```

**Why Groq is FREE?**
Groq is a hardware AI company that offers free API access to open-source models (LLaMA 3, Mixtral) to showcase their LPU chips. Rate limits apply but are generous for development and demos.

---

## 🎯 Resume Impact Points

- "Built AI-powered career tool using **Spring AI + LLaMA 3** that analyzes resumes against job descriptions, delivering ATS compatibility scores with 90%+ structured output accuracy"
- "Integrated **Groq AI API** (OpenAI-compatible) with Spring AI's ChatClient, implementing prompt engineering and structured response parsing"
- "Designed full-stack Java application with **REST API + Thymeleaf UI**, featuring input validation, global exception handling, and responsive dark-mode design"

---

## 📝 License
MIT License — Free to use and modify.
