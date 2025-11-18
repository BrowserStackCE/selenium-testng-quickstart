🚀 Selenium + TestNG Automation Framework (Java)
<p align="center"> <img src="https://via.placeholder.com/900x200?text=Selenium+TestNG+Automation+Framework" alt="Framework Banner"/> </p> <p align="center"> <img src="https://img.shields.io/badge/Java-11%2B-blue" /> <img src="https://img.shields.io/badge/Selenium-4.x-green" /> <img src="https://img.shields.io/badge/TestNG-Testing%20Framework-orange" /> <img src="https://img.shields.io/badge/Maven-Build%20Tool-yellow" /> </p>

A lightweight, modular, and easy-to-extend UI Automation Framework built with:

Java 11+

Selenium 4

TestNG

WebDriverManager

Maven

Perfect for quick POCs, interview-ready demo frameworks, and scalable UI automation setups.

📁 Folder Structure
selenium-testng/
├── pom.xml
├── testng.xml
└── src
└── test
└── java
├── base
│   └── BaseTest.java
└── tests
└── GoogleTest.java

🔧 Tech Stack
Tool	Purpose
Java 11+	Programming language
Selenium 4.23.0	Browser automation
TestNG	Test orchestration
WebDriverManager	Auto driver management
Maven	Build management
▶️ Getting Started
1️⃣ Clone the repository
git clone https://github.com/your/repo-name.git
cd selenium-testng

2️⃣ Install dependencies
mvn clean install

3️⃣ Run the TestNG Suite
mvn clean test -DsuiteXmlFile=testng.xml

4️⃣ Run from an IDE

Open the project in IntelliJ or Eclipse

Navigate to: src/test/java/tests/GoogleTest.java

Right-click → Run