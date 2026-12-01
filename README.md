# GRE-Project-
1. Project Title
Rule-Based System for Difficulty Ranking of Competitive Exam Questions
Module: DifficultyRankingEngine.java | Language: Java 17 | Type: Rule-Based,
Deterministic
2. Project Description
This project is a modular, rule-based analytical system that evaluates and classifies GRE-style
exam questions by their relative difficulty. Instead of relying on manually assigned labels or machine
learning models, the system computes a numerical difficulty score for each question using three
measurable parameters:
• Error Rate — percentage of candidates who answered the question incorrectly
• Time Pressure Index — average time taken relative to the standard expected time
• Concept Complexity — number of distinct concepts involved (scale 1 to 5)
Each question is classified into one of three tiers — Easy, Medium, or Hard — using a weighted
formula and configurable threshold rules. The system also produces an adaptive recommendation
per question, guiding whether the next exam question should be harder, the same level, or easier.
• Deterministic: identical inputs always produce identical outputs
• Explainable: every classification is traceable to its parameters
• Modular: six independent modules, each with defined inputs and outputs
• No ML dependencies: no training data, no external APIs, no probabilistic logic
3. Purpose of the Project
Online examination platforms today rely on subjective, manually assigned difficulty tags for their
question banks. This leads to inconsistency — the same question may be labelled differently by
different educators, making it impossible to design truly balanced or adaptive exams.
This project addresses that problem by:
• Eliminating subjectivity — difficulty is computed from measurable data, not human opinion
• Enabling fair exam design — questions can be selected to produce a balanced distribution
of Easy, Medium, and Hard items
• Supporting adaptive testing — the per-question adaptive recommendation can drive
intelligent question sequencing in online exams GRE Question Difficulty Ranking Algorithm — README Page 2
Amogh Atri Katara & Ansh Yadav
• Providing transparency — every difficulty decision is fully auditable, suitable for academic
and professional examination contexts
The system is intended for use in online examination platforms, competitive test portals, and
academic assessment systems where objective and explainable question difficulty classification is
required.
4. Steps to Run the Code
Step 1 — Install Java
Ensure Java Development Kit (JDK) 17 or higher is installed. Verify by running:
java -version
javac -version
If Java is not installed, download JDK 17 from https://adoptium.net (Windows) or use the following
commands:
# macOS
brew install openjdk@17
# Ubuntu / Debian
sudo apt update && sudo apt install openjdk-17-jdk
Step 2 — Get the Project File
Place DifficultyRankingEngine.java in a folder of your choice. No additional libraries or
dependencies are required.
Step 3 — Open a Terminal
Open Command Prompt (Windows) or Terminal (macOS / Linux) and navigate to the project folder:
cd path/to/your/project/folder
Step 4 — Compile the Code
javac DifficultyRankingEngine.java
This creates Question.class and DifficultyRankingEngine.class in the same folder. No
output on the terminal means compilation was successful.
Step 5 — Run the Program
java DifficultyRankingEngine
The program runs immediately with the built-in dataset of 120 questions and prints all results to the
terminal. No additional setup is needed. GRE Question Difficulty Ranking Algorithm — README Page 3
Amogh Atri Katara & Ansh Yadav
5. Required Inputs and Expected Outputs
Required Inputs
No external files or user input are required at runtime. All question data is defined inside the source
file. Each question takes four values:
Parameter Type Valid Range Example
Question ID Integer Any positive integer 101
Accuracy % Decimal 0.0 — 100.0 55.0
Average Time (seconds) Decimal Greater than 0 72.0
Concept Complexity Integer 1 — 5 3
To add a question in the source code:
// Question(ID, accuracy%, avgTimeSeconds, conceptComplexity)
questions.add(new Question(101, 55.0, 72.0, 3));
Expected Output
For every question, one line is printed to the terminal:
Question [ID] -> [Difficulty] -> [Adaptive Recommendation]
Sample output:
Question 101 -> Medium -> Keep same level
Question 102 -> Hard -> Reduce difficulty next
Question 103 -> Medium -> Keep same level
Question 104 -> Easy -> Next level can be Medium
... (continues for all 120 questions)
Output Label Score Range Adaptive Recommendation Printed
Easy Below 0.40 Next level can be Medium
Medium 0.40 — 0.69 Keep same level
Hard 0.70 and above Reduce difficulty next
6. Individual Contribution of Students
The project was developed equally by both students, with responsibilities divided by system module
and documentation as follows: GRE Question Difficulty Ranking Algorithm — README Page 4
Amogh Atri Katara & Ansh Yadav
Amogh Atri Katara
System Design & Core Engine
• Designed the overall system architecture and
six-module structure
• Implemented the Question class (data model)
and input validation logic
• Developed the Feature Extraction module —
error rate, time pressure, concept complexity
• Wrote the core Difficulty Scoring Engine with
the weighted formula
• Defined and implemented the IF-ELSE
classification thresholds
• Authored the SLPD project document and
algorithm reference sections
Ansh Yadav
Testing, Rules & Documentation
• Designed and populated the 120-question
dataset across Quantitative and Verbal
domains
• Implemented the Ranking & Classification
module and adaptive output logic
• Developed the Rule Engine — candidate
behaviour, adaptive exam, and performance
rules
• Executed all 120 test cases and documented
results in the test report
• Performed root cause analysis (RC-01 to
RC-05) and drafted recommendations (R-01 to
R-07)
• Authored the README execution guide and
test report documentation
Both students contributed equally. Amogh Atri Katara — 50% | Ansh Yadav — 50%
