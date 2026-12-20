# Personal Expense Tracker

A simple Java Swing GUI project for recording and tracking personal expenses.

## Features

- Add a new expense
- View all expenses in a table
- Search by Expense ID
- Update expense details
- Delete an expense
- Select expense category and payment method
- Show summary: total spent, remaining budget, category wise total, and highest expense

## OOP concepts demonstrated

- **Class and Object:** `Person`, `Student`, and `Expense`
- **Encapsulation:** private fields with getters and setters
- **Inheritance:** `Student` extends `Person`
- **Abstraction:** `Person` is an abstract class
- **Polymorphism:** `Student` overrides `displayDetails()`
- **Constructor:** used to create `Student` and `Expense` objects
- **ArrayList:** stores expenses in `ExpenseService`

## Requirements

- Java JDK 9 or later
- Eclipse, IntelliJ IDEA, or another Java IDE

## Run in Eclipse

1. Click **Code > Download ZIP** on GitHub and extract the ZIP file.
2. Open Eclipse and choose **File > New > Java Project**. Name it `PersonalExpenseTracker`.
3. Do not tick "Create module-info.java file", because it is already included.
4. Copy everything inside the extracted `src` folder (packages and `module-info.java`) into the `src` folder of your new project.
5. Open `src/main/Main.java`.
6. Run it as a Java Application.

## Important note

This beginner version stores expenses in an `ArrayList`. Data is kept only while the application is running. Closing the program clears the expense list. File or database storage can be added later.
