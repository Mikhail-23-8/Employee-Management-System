# Employee Management System

## 📌 Project Overview

The **Employee Management System** is a console-based application developed using Core Java to manage employee records efficiently. It provides a menu-driven interface to perform operations such as adding, displaying, searching, updating, deleting, sorting, and filtering employee details.

The project demonstrates important Core Java concepts, including Object-Oriented Programming (OOP), inheritance, polymorphism, encapsulation, collections, exception handling, and file handling. Java Serialization is used to store employee records in a file named `employees.dat`, allowing data to persist even after the application is closed.

## ✨ Features

- Add Permanent and Contract Employees.
- Display all employee records.
- Search employees using their unique ID.
- Update employee salary.
- Delete employee records.
- Sort employees by salary or name.
- Filter employees by department.
- Display the total number of employees.
- Validate employee details and prevent duplicate IDs.
- Handle errors using custom exceptions.
- Automatically save and load employee data using Java Serialization.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Java Version:** JDK 8 or above
- **Concepts:** OOP, Inheritance, Polymorphism, Encapsulation
- **Collections:** ArrayList, HashMap, HashSet
- **Exception Handling:** Custom and built-in exceptions
- **File Handling:** ObjectInputStream and ObjectOutputStream
- **Serialization:** Java Object Serialization

## 📂 Project Structure

```text
EmployeeManagementSystem/
│
├── Employee.java
├── PermanentEmployee.java
├── ContractEmployee.java
├── EmployeeService.java
├── Main.java
│
├── DuplicateEmployeeException.java
├── EmployeeNotFoundException.java
├── InvalidSalaryException.java
│
├── employees.dat
└── README.md
```

*Note: `employees.dat` is generated automatically when employee data is saved successfully.*

## ⚙️ How to Run the Project

### Prerequisites
- Install JDK 8 or above.
- Install an IDE such as Eclipse, IntelliJ IDEA, or VS Code, or use the terminal.

### Step 1: Clone the Repository

git clone <your-repository-url>

### Step 2: Navigate to the Project Directory

cd EmployeeManagementSystem

### Step 3: Compile the Java Files

javac *.java

### Step 4: Run the Application

java Main

## 💾 Data Persistence Using Serialization

The project uses Java Serialization to store employee objects permanently in a file called `employees.dat`.

- `Serializable` allows employee objects to be serialized.
- `ObjectOutputStream` writes employee data into the file.
- `ObjectInputStream` reads previously saved employee data.
- Data is automatically saved after successful add, update, and delete operations.
- Previously saved records are loaded when the application starts.

The file is created in the Java application's working directory.

## 📚 Concepts Demonstrated

1. **Encapsulation:** Private fields and public getter/setter methods.
2. **Inheritance:** PermanentEmployee and ContractEmployee extend Employee.
3. **Polymorphism:** Different implementations of the `calculateSalary()` method.
4. **Collections:** Managing employee records using ArrayList, HashMap, and HashSet.
5. **Exception Handling:** Handling invalid inputs, duplicate IDs, and missing employees.
6. **Serialization:** Saving and restoring employee objects using file handling.
7. **Comparable and Comparator:** Sorting employee records.
