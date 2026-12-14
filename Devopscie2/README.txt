DEVOPSCIE2 - MAVEN PROJECT FOR ECLIPSE AND SONARQUBE

Requirements:
- JDK 17
- Eclipse IDE with Maven support
- Maven
- SonarQube Community server (for the SonarQube experiment)

IMPORT INTO ECLIPSE:
1. Extract Devopscie2.zip.
2. Open Eclipse.
3. Select File > Import.
4. Select Maven > Existing Maven Projects, then click Next.
5. Browse to the extracted Devopscie2 folder.
6. Select the pom.xml project and click Finish.
7. Wait for Maven dependencies to download.

RUN THE PROGRAM:
1. Open src/main/java > com.example.calculator > Main.java.
2. Right-click Main.java > Run As > Java Application.

RUN TESTS:
Open a terminal in the project folder and run:
    mvn clean test

RUN SONARQUBE ANALYSIS:
1. Start your SonarQube server and confirm http://localhost:9000 opens.
2. Create a project in SonarQube with project key: devopscie2
3. Generate a SonarQube token. Keep it private; do not put it in GitHub or share it.
4. In Windows Command Prompt, run:
    set SONAR_TOKEN=PASTE_YOUR_TOKEN_HERE
    mvn clean verify sonar:sonar -Dsonar.token=%SONAR_TOKEN%

For PowerShell, use:
    $env:SONAR_TOKEN="PASTE_YOUR_TOKEN_HERE"
    mvn clean verify sonar:sonar "-Dsonar.token=$env:SONAR_TOKEN"

Then open http://localhost:9000 and view the Devopscie2 project dashboard.

Expected console output:
Simple Calculator
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2.0
