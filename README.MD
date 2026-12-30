<h1 align="center">Kata 1 · Java Development Workflow</h1>

<p align="center">
  <strong>Getting started with Java, Maven, and IntelliJ IDEA</strong><br>
  Practice the development workflow with small domain classes and Git branches.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange" alt="Java 21">
  <img src="https://img.shields.io/badge/Maven-3.9.16-C71A36" alt="Maven 3.9.16">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-IDE-7B42BC" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/Git-version_control-F05032" alt="Git version control">
</p>

<p align="center">
  <a href="#compilation-and-execution">Quick start</a> ·
  <a href="#branches-and-git-workflow">Branches</a> ·
  <a href="#video">Video demo</a> ·
  <a href="#clone-verification">Verification</a>
</p>

## Table of contents

| # | Section | # | Section |
| :---: | --- | :---: | --- |
| 1 | [Objective](#objective) | 5 | [Branches and Git workflow](#branches-and-git-workflow) |
| 2 | [Compilation and execution](#compilation-and-execution) | 6 | [Clone verification](#clone-verification) |
| 3 | [Technologies](#technologies) | 7 | [Video](#video) |
| 4 | [Project structure](#project-structure) | 8 | [Shortcuts](#shortcuts) |

## Objective

The objective of this kata is to become familiar with IntelliJ IDEA and with the basic development workflow using Java, Maven, Git, and GitHub.

The project was repeated several times using small domain classes in order to practice creating, running, navigating, refactoring, debugging, committing, and pushing code.

## Compilation and execution

From the project root on `student-version`, run the tests and the example with JDK 21 and Apache Maven 3.9.16.

```sh
mvn --version
mvn clean test
mvn exec:java
```

### Student validation

A student needs a nonblank name and two finite grades from 0 to 10 inclusive. An average of 5 or higher passes. The example uses 7.5 and 6.0, so Lucas passes with an average of 6.75.

The record constructor rejects invalid values with `IllegalArgumentException`. [StudentTest](src/test/java/software/ulpgc/katas/StudentTest.java) checks valid examples, boundary conditions and invalid input.

## Technologies

- Java 21
- Apache Maven 3.9.16
- JUnit Jupiter 5.11.4 (tests only)
- IntelliJ IDEA
- Git
- GitHub

## Project Structure

The Java source is in `src/main/java/software/ulpgc/katas`. Each branch contains a `Main.java` that runs a small example using that branch's domain class.

## Branches and Git Workflow

| Branch | Domain class | Example |
| --- | --- | --- |
| [`book-version`](https://github.com/ikigachi/kata1/tree/book-version) | `Book` | Prints a book's title and page count and checks whether it has more than 300 pages. |
| [`student-version`](https://github.com/ikigachi/kata1/tree/student-version) | `Student` | Calculates a student's average grade and checks whether they passed. |
| [`task-version`](https://github.com/ikigachi/kata1/tree/task-version) | `Task` | Prints a task's status and checks whether it is complete. |

### Git Workflow

The usual workflow was:

```
git add .
git commit -m "Commit message"
git push
```

## Clone Verification

To verify that the project works outside the original folder, the repository can be cloned with:

```
git clone --branch student-version https://github.com/ikigachi/kata1.git
```

Then:

```
cd kata1
mvn clean test
mvn exec:java
```

## Video

[![Kata 1 - Video Explanation](https://img.youtube.com/vi/pdYwJjdA4Qg/maxresdefault.jpg?v=2)](https://youtu.be/pdYwJjdA4Qg)

## Shortcuts

- `Ctrl + N`: Quickly search for and open a class in the project by typing its name.
- `Ctrl + Alt + L`: Automatically format code by adjusting indentation, spaces, and line breaks according to code style rules.
- `Shift + F6`: Rename classes, methods, or variables using refactoring, automatically updating all references.
- `Alt + Enter`: Show quick fixes and suggested actions to correct errors, import classes, simplify expressions, or improve code.
- `Alt + Insert`: Generate code such as constructors, getters, setters, and other class members.
- `Alt + 9`: Open the Git tool window to view changes, commits, and history.
- `Alt + F12`: Open the integrated terminal to execute commands.
- `Alt + 4`: Open the Run tool window to view program output and execution results.
