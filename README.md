# Student Record System

The Student Record System is a simple Java application for keeping student information organized in one place.

## What you will need

Before starting, make sure your computer has:

- A computer running Windows, macOS, or Linux
- Java Development Kit (JDK) 17 or newer
- Git, used to download the project
- A Java code editor, such as Visual Studio Code or IntelliJ IDEA
- Internet access

You do not need to be a programmer to start using the project, but some basic familiarity with opening a terminal will be helpful.

## Check that Java is installed

Open your terminal or command prompt and run:

```bash
java -version
```

If Java is installed, it will show the version number. The version should be 17 or newer.

If Java is not installed, download JDK 17 or a newer LTS release from a trusted Java provider.

## Download the project

Open a terminal and run:

```bash
git clone https://github.com/Godspeed715/Student-Record-System.git
```

Move into the project folder:

```bash
cd Student-Record-System
```

## Set up the project

1. Open the project folder in Visual Studio Code or IntelliJ IDEA.
2. Allow the editor to find and configure Java.
3. Make sure the editor is using JDK 17 or newer.
4. If the project uses Maven or Gradle, open the project from its build file and let the editor download its dependencies.

## Run the application

In a terminal inside the project folder, try:

```bash
javac *.java
java Main
```

If the application uses a build tool, use one of these instead:

### Maven

```bash
mvn clean compile
mvn spring-boot:run
```

### Gradle

```bash
./gradlew run
```

On Windows, you may need to use:

```bash
grads.bat run
```

If these commands do not match the project yet, open the project in your Java editor and run the class that contains the `main` method.

## Using the application

Follow the on-screen instructions to add, view, update, or manage student records. Keep the terminal open while the application is running.

To stop the application, press `Ctrl + C` in the terminal.

## Getting help

If something does not work:

1. Confirm that Java 17 or newer is installed.
2. Confirm that you are inside the project folder.
3. Look at the error shown in the terminal.
4. Make sure all project files are downloaded.

You can also open an issue on the project's GitHub page with a description of the problem and the steps you followed.
