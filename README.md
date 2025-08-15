# 🎯 Quiz App (Console Edition)

A colorful, fast, and flexible **console-based quiz application** built in Java.  
Test your skills in **Java**, **Python**, and **C** — with **MCQs**, **short-answer questions**, or a **mix of both**.

---

## ✨ Features

- 🎨 **Colorful Console UI**  
  Powered by ANSI color codes for a fun and visually clear experience.

- 📚 **Multiple Topics**  
  Choose from **Java**, **Python**, or **C** quizzes.

- 📝 **Two Question Types**
    - **MCQ Mode** → Multiple-choice questions only.
    - **Short Answer Mode** → Type your answer.
    - **Mixed Mode** → A blend of both.

- 🔍 **Fuzzy Answer Matching**  
  Minor typos or spelling differences are still accepted in short-answer mode.

- 🔢 **Custom Question Count**  
  Answer all questions or choose how many you want.

- 🏆 **High Scores**  
  Top scores are saved in a CSV file and displayed after each quiz.

- 🔄 **Scalable Structure**  
  Questions are stored in a `QuestionBank` class — easy to add or replace with a file/DB later.

- ⏳ **Time Tracking**  
  See how long you took to complete the quiz.

---

## 📂 Project Structure

```aiignore
src/
└─ com.quiz
├─ Main.java # Entry point — menu, topic selection, and run quiz
├─ ConsoleColors.java # ANSI color codes for console output
├─ ui/ConsoleUI.java # Styled console message printing
├─ util/FuzzyMatcher.java # Fuzzy string matching for typos
├─ model/
│ ├─ Question.java # Question data structure
│ ├─ QuestionType.java # Enum: MCQ or TEXT
│ ├─ QuizTopic.java # Enum: Java, Python, C
│ └─ QuizResult.java # Quiz result details
├─ repo/QuestionBank.java # Question database (hardcoded for now)
└─ service/
  ├─ AnswerEvaluator.java # Checks user answers
  ├─ QuizEngine.java # Core quiz logic
  └─ HighScoreService.java# Save & load top scores
```


---

## 🚀 How to Run

1. **Clone the repo**
   ```bash
   git clone https://github.com/yourusername/Console-quiz-app.git
   cd online-quiz-app
2. **Open in IntelliJ IDEA (or any Java IDE).**
```aiignore
Create a Plain Java Project and copy the src folder into it.
```
3. **Run**
```aiignore
Open Main.java → Right-click → Run Main.main().
```
4. **Play the Quiz! 🎉**

---
## 🎮 Sample Output
Below is an example of Console Quiz App (With All features Covered):


https://github.com/user-attachments/assets/e434a400-5eb0-4de0-afa5-d7631ae49ab7



---
## 🔮 Future Enhancements

I am open to suggestions and plan to continue developing this Application with new Ideas :).

---

## 🤝 Contact

#### 🧑‍💻 Isa Shaikh - [isashaikh2005@gmail.com](mailto:isashaikh2005@gmail.com)

#### 🔗Project Link: [Console-based-Quiz-App](https://github.com/IsaShaikh/Console-quiz-app)
