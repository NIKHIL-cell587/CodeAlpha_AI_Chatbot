# CodeAlpha_AI_Chatbot
# 🤖 LumiAI — Intelligent Java Chatbot

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![NLP](https://img.shields.io/badge/NLP-Natural_Language_Processing-blueviolet?style=for-the-badge)
![TF-IDF](https://img.shields.io/badge/java -versionTF--IDF-Cosine_Similarity-blue?style=for-the-badge)
![Swing](https://img.shields.io/badge/Java_Swing-GUI-orange?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)

<br/>

> **An AI-powered chatbot built entirely in Java — featuring NLP pipelines, TF-IDF vector matching,
> 128+ FAQs across multiple knowledge domains, Roman Urdu support, persistent chat history,
> and a polished pink-themed Swing GUI.**

<br/>

*Developed as part of the **CodeAlpha Internship Program***

</div>

---

## 📸 Preview

<img width="811" height="503" alt="image" src="https://github.com/user-attachments/assets/c00df32e-3437-4c8d-87e6-057a4e18946c" />


<img width="812" height="499" alt="image" src="https://github.com/user-attachments/assets/8a5fc4ee-8f80-44d1-91e8-8331a9ab0fc4" />


---

## ✨ Features

| Feature | Description |
|---|---|
| 🧠 **NLP Pipeline** | Tokenization → Stop-word removal → Light stemming |
| 📐 **TF-IDF Matching** | Term Frequency-Inverse Document Frequency vectors |
| 📏 **Cosine Similarity** | Per-phrasing scoring for maximum accuracy |
| 💬 **128+ FAQs** | AI, ML, DL, NLP, Geography, History, Science, Math, Tech, Health, Sports, Pakistan |
| 🇵🇰 **Roman Urdu Support** | "kese ho", "kya hal hai", "Pakistan ka capital" — all understood |
| 🕐 **Chat History** | All conversations saved to disk and restored on restart |
| 🌙 **Dark / Light Mode** | Toggle with one click — both themes polished |
| 🎨 **Custom Vector Icons** | 100% hand-drawn with Graphics2D — no emoji font issues |
| ⚡ **Zero Dependencies** | Pure JDK — no external libraries needed |
| 🖥️ **Cross Platform** | Runs on Windows, macOS, and Linux |

---

## 🗂️ Knowledge Base — 128 FAQs

```
📚 Category Breakdown:
┌─────────────────────┬────────┐
│ Category            │ FAQs   │
├─────────────────────┼────────┤
│ 🤖 AI Basics        │   8    │
│ 🧠 Machine Learning │   9    │
│ 🔬 Deep Learning    │   4    │
│ 💬 NLP              │   8    │
│ 🌐 Applications     │   6    │
│ ⚖️  Ethics           │   3    │
│ 💻 General CS       │  13    │
│ 😊 Casual / Chat    │  20    │
│ 🌍 Geography        │  12    │
│ 📜 History          │   6    │
│ 🔭 Science          │  11    │
│ ➕ Math              │   4    │
│ 💡 Technology       │   7    │
│ 🏥 Health           │   4    │
│ ⚽ Sports           │   4    │
│ 🇵🇰 Pakistan Facts  │   9    │
├─────────────────────┼────────┤
│ TOTAL               │  128   │
└─────────────────────┴────────┘
```

---

## 🏗️ Project Structure

```
CodeAlpha_AI_Chatbot/
│
├── 📁 src/
│   └── 📁 com/lumiai/
│       │
│       ├── 📄 Main.java                    # App entry point
│       │
│       ├── 📁 core/
│       │   ├── ChatBot.java                # Brain: NLP + FAQ matching engine
│       │   └── SessionManager.java         # Save/load chat sessions to disk
│       │
│       ├── 📁 data/
│       │   └── FAQRepository.java          # 128 FAQs — the knowledge base
│       │
│       ├── 📁 nlp/
│       │   ├── NLPProcessor.java           # Tokenize, stop-words, stemming
│       │   ├── SimilarityEngine.java       # TF-IDF + Cosine Similarity
│       │   └── StopWords.java              # English + Urdu stop word list
│       │
│       ├── 📁 model/
│       │   ├── FAQEntry.java               # FAQ data model
│       │   ├── Message.java                # Chat message model
│       │   └── ChatSession.java            # Conversation session model
│       │
│       ├── 📁 util/
│       │   └── TimeUtil.java               # "Yesterday", "3 days ago" etc.
│       │
│       └── 📁 gui/
│           ├── LumiAIFrame.java            # Main application window
│           ├── ChatPanel.java              # Message display area
│           ├── SidebarPanel.java           # Chat history sidebar
│           ├── ChatBubble.java             # Individual message bubble
│           ├── WelcomePanel.java           # Empty-state welcome screen
│           ├── HistoryItem.java            # Sidebar conversation item
│           ├── Theme.java                  # Dark / Light theme manager
│           ├── UIColors.java               # Color palette constants
│           ├── RoundedPanel.java           # Rounded corner panel
│           ├── RoundedButton.java          # Rounded button component
│           ├── CircleIconButton.java       # Circular icon button
│           ├── ToggleSwitch.java           # Dark/Light mode toggle
│           ├── RobotIcon.java              # 🤖 Bot avatar (vector)
│           ├── SendIcon.java               # ➤ Send button icon (vector)
│           ├── TrashIcon.java              # 🗑 Delete icon (vector)
│           ├── SmileyIcon.java             # 😊 Emoji button (vector)
│           ├── CheckIcon.java              # ✓ Read receipt (vector)
│           ├── DotIcon.java                # • Online indicator (vector)
│           └── ThreeDotsIcon.java          # ⋯ Menu icon (vector)
│
├── 📄 Compile_And_Run.bat     # Windows: compile + run
├── 📄 Compile_And_Run.sh      # Mac/Linux: compile + run
├── 📄 Run_Lumi_AI.bat         # Windows: quick run
├── 📄 Run_Lumi_AI.sh          # Mac/Linux: quick run
└── 📄 README.md               # This file
```

---

## 🧠 How the NLP Works

```
User types: "what is machine learning?"
                    │
                    ▼
        ┌───────────────────────┐
        │   1. TOKENIZATION     │
        │   ["what","is",       │
        │    "machine",         │
        │    "learning"]        │
        └───────────┬───────────┘
                    │
                    ▼
        ┌───────────────────────┐
        │  2. STOP-WORD REMOVAL │
        │   ["machine",         │
        │    "learning"]        │
        └───────────┬───────────┘
                    │
                    ▼
        ┌───────────────────────┐
        │   3. STEMMING         │
        │   ["machin",          │
        │    "learn"]           │
        └───────────┬───────────┘
                    │
                    ▼
        ┌───────────────────────┐
        │  4. TF-IDF VECTORS    │
        │  Query vector built   │
        │  from processed terms │
        └───────────┬───────────┘
                    │
                    ▼
        ┌───────────────────────┐
        │ 5. COSINE SIMILARITY  │
        │ Scored against every  │
        │ FAQ phrasing (128×)   │
        └───────────┬───────────┘
                    │
                    ▼
        ┌───────────────────────┐
        │  6. BEST MATCH WINS   │
        │  "What is Machine     │
        │   Learning?" → Answer │
        └───────────────────────┘
```

---

## 🚀 How to Run

### ✅ Requirements
- **Java JDK 8 or higher** — [Download here](https://www.oracle.com/java/technologies/downloads/)
- No other libraries needed!

### ▶️ Windows
```bash
# Option 1 - Double click:
Compile_And_Run.bat

# Option 2 - Command Prompt:
javac -d build -encoding UTF-8 src\com\lumiai\Main.java
java -cp build com.lumiai.Main
```

### 🍎 Mac / Linux
```bash
# Give permission first:
chmod +x Compile_And_Run.sh

# Then run:
./Compile_And_Run.sh

# Or manually:
find src -name "*.java" > sources.txt
javac -d build -encoding UTF-8 @sources.txt
java -cp build com.lumiai.Main
```

---

## 💬 Sample Conversations

```
You  ›  What is Artificial Intelligence?
Lumi ›  Artificial Intelligence (AI) is a branch of computer science
        that enables machines to perform tasks that typically require
        human intelligence...

You  ›  What is the capital of Pakistan?
Lumi ›  The capital of Pakistan is Islamabad.

You  ›  What is the speed of light?
Lumi ›  The speed of light in a vacuum is approximately 299,792
        kilometers per second...

You  ›  kese ho
Lumi ›  Main ek program hoon isliye thakta nahi, lekin aap ka
        sawal sunne ke liye hamesha tayyar hoon! Aap kaise hain?


---

## 🛠️ Tech Stack

```
Language   :  Java (JDK 8+)
GUI        :  Java Swing
AI/NLP     :  Custom NLP Pipeline
              ├── Tokenization
              ├── Stop-word Removal (English + Roman Urdu)
              └── Porter-style Light Stemming
Matching   :  TF-IDF + Cosine Similarity (custom implementation)
Storage    :  Java Serialization (chat history to disk)
Icons      :  100% custom Graphics2D vector drawing
Build      :  javac (no Maven/Gradle needed)
```

---

## 📖 Adding More FAQs

Open `src/com/lumiai/data/FAQRepository.java` and add:

```java
faqs.add(new FAQEntry(
    "Category",                          // category name
    "Your main question?",               // canonical question
    Arrays.asList(
        "alternate phrasing 1",          // alternate ways to ask
        "alternate phrasing 2",
        "roman urdu version"
    ),
    "Your detailed answer goes here."    // answer
));
```

Recompile and run — the NLP engine picks it up automatically! ✅

---

## 👨‍💻 Developer

<div align="center">

**Developed for CodeAlpha Internship**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue?style=for-the-badge&logo=linkedin)](https://linkedin.com/in/rubana-gilal)


*If you found this project useful, please ⭐ star the repository!*

</div>

---

## 📄 License

This project was developed as part of an academic internship program.
Feel free to use it as a reference or learning resource.

---

<div align="center">

**Made with ❤️ using Java**

*CodeAlpha Internship — Artificial Intelligence Domain*

</div>
