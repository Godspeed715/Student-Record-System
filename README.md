# Student Record System

The Student Record System is a Java application for keeping student information organized in one place.

## System requirements

Before you begin, make sure you have:

- A computer running Windows, macOS, or Linux
- Java Development Kit (JDK) 17 or newer
- A Java code editor, such as Visual Studio Code or IntelliJ IDEA
- Internet access for the first setup, so Maven can download the project’s supporting files

This project uses Maven. Maven takes care of preparing the project and getting the extra files it needs.

## Setup

### Step 1: Install Java

Open the terminal or Command Prompt and enter:

```bash
java -version
```

The result should show Java 17 or newer. If Java is missing or too old, install JDK 17 or a newer version before continuing.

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

After Maven has finished, open the project in your code editor and use its Run button to start the application’s main program. If you are unsure which file to run, look for the Java file named `Main` or ask the project owner which one starts the application.

To stop a program running in the terminal, press `Ctrl + C`.

## If you need help

If setup does not work, check that Java is installed, that you opened the `Student-Record-System` folder, and that your internet connection is working. If an error appears, share its message when asking for help.
