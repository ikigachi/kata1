# Kata 1

![Maven 3.9.16](https://img.shields.io/badge/Maven-3.9.16-C71A36)

## Objective

The objective of this kata is to become familiar with IntelliJ IDEA and with the basic development workflow using Java, Maven, Git, and GitHub.

The project was repeated several times using small domain classes in order to practice creating, running, navigating, refactoring, debugging, committing, and pushing code.

## Compilation and execution

From the project root on `task-version`, run the tests and the example with JDK 21 and Apache Maven 3.9.16.

```sh
mvn --version
mvn clean test
mvn exec:java
```

### Task validation

A task needs a nonblank title in either state. Its status is `Pending` when `completed` is false and `Completed` when it is true. The example prints `Pending` and `Completed: false`.

The record constructor rejects invalid values with `IllegalArgumentException`. [TaskTest](src/test/java/software/ulpgc/katas/TaskTest.java) checks valid examples, boundary conditions and invalid input.

## Technologies

- Java 21
- Apache Maven 3.9.16
- JUnit Jupiter 5.11.4 (tests only)
- IntelliJ IDEA
- Git
- GitHub

## Project Structure

The Java source is in `src/main/java/software/ulpgc/katas`. Each branch contains a `Main.java` that runs a small example using that branch's domain class.

## Branches

| Branch | Domain class | Example |
| --- | --- | --- |
| [`book-version`](https://github.com/ikigachi/kata1/tree/book-version) | `Book` | Prints a book's title and page count and checks whether it has more than 300 pages. |
| [`student-version`](https://github.com/ikigachi/kata1/tree/student-version) | `Student` | Calculates a student's average grade and checks whether they passed. |
| [`task-version`](https://github.com/ikigachi/kata1/tree/task-version) | `Task` | Prints a task's status and checks whether it is complete. |

## Git Workflow

The usual workflow was:

```
git add .
git commit -m "Commit message"
git push
```

## Clone Verification

To verify that the project works outside the original folder, the repository can be cloned with:

```
git clone --branch task-version https://github.com/ikigachi/kata1.git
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
