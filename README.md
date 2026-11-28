# Student Record System

The Student Record System is a Java application for keeping student information organized in one place.

## System requirements

Before you begin, make sure you have:

- A computer running Windows, macOS, or Linux
- Java Development Kit (JDK) 25 or newer
- A Java code editor, such as Visual Studio Code or IntelliJ IDEA
- Internet access for the first setup, so Maven can download the project’s supporting files

This project uses Maven. Maven takes care of preparing the project and getting the extra files it needs.

## Setup

### Step 1: Install Java

Open the terminal or Command Prompt and enter:

```bash
java -version
```

The result should show Java 25 or newer. If Java is missing or too old, install JDK 25 or a newer version before continuing.

### Step 2: Download the project

Open the terminal or Command Prompt and enter:

```bash
git clone https://github.com/Godspeed715/Student-Record-System.git
```

This downloads the project into a folder on your computer.

### Step 3: Open the project folder

Enter:

```bash
cd Student-Record-System
```

Then open this folder in Visual Studio Code or IntelliJ IDEA.

### Step 4: Let Maven prepare the project

Find the file named `pom.xml` in the project folder. This file tells Maven how to prepare the application.

- In IntelliJ IDEA, open the project folder and choose to load or import it as a Maven project if asked.
- In Visual Studio Code, open the folder and allow its Java tools to import the Maven project if prompted.
- Keep the internet connection on while Maven downloads the files it needs. This may take a little while the first time.

### Step 5: Build the project

If the project folder contains a file named `mvnw` (or `mvnw.cmd` on Windows), use the matching command below from inside the project folder:

**Windows:**

```bash
mvnw.cmd clean package
```

**macOS or Linux:**

```bash
./mvnw clean package
```

If there is no `mvnw` file, use this command instead (Maven must be installed on your computer):

```bash
mvn clean package
```

Maven will prepare the project and show whether the build succeeded. The first build may take a few minutes.

### Step 6: Start the application

You can start the application using your code editor, or from the terminal.

**Option 1: Run it in IntelliJ IDEA or Visual Studio Code**

Open `src/main/java/org/example/Main.java` and click the Run button (the small play icon) near the `main` method. If your editor asks, allow it to use the project's Java 25 setup and Maven dependencies.

**OR**

**Option 2: Run it from the terminal**

From inside the project folder, use the command for your computer:

**Windows:**

```bash
mvnw.cmd compile exec:java -Dexec.mainClass=org.example.Main
```

**macOS or Linux:**

```bash
./mvnw compile exec:java -Dexec.mainClass=org.example.Main
```

If Maven is installed separately and you do not have the wrapper, use:

```bash
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

The first run may take a little longer while Maven downloads what it needs. To exit the application, press `Ctrl + C` in the terminal.

## If you need help

If setup does not work, check that Java is installed, that you opened the `Student-Record-System` folder, and that your internet connection is working. If an error appears, share its message when asking for help.
