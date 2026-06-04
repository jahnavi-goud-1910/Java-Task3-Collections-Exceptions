# Task 3 - Collections and Exception Handling

## Project Description
This task demonstrates the use of Java Collections Framework and Exception Handling concepts. It shows how to manage data efficiently using ArrayList, HashMap, and HashSet, and how to handle runtime errors using try-catch blocks and custom exceptions.

## Features Implemented

### Collections Framework
- ArrayList for storing student names.
- HashSet for storing unique student names.
- HashMap for storing student ID and student name pairs.

### Exception Handling
- try-catch block to handle ArithmeticException.
- Custom exception (InvalidAgeException) to validate student age.

## Concepts Used

### ArrayList
Stores multiple student names and allows duplicate values.

### HashSet
Stores unique student names and automatically removes duplicates.

### HashMap
Stores key-value pairs where the key is the student ID and the value is the student name.

### Try-Catch Block
Used to catch and handle runtime exceptions without terminating the program.

### Custom Exception
A user-defined exception named InvalidAgeException is created and thrown when an invalid age is entered.

## Files Included
- StudentManagement.java
  

## How to Run

### Compile
```bash
javac StudentManagement.java
```

### Run
```bash
java StudentManagement
```

## Sample Output

```text
ArrayList:
[Rahul, Priya, Rahul]

HashSet:
[Rahul, Priya]

HashMap:
101 -> Rahul
102 -> Priya

Exception Caught: / by zero

Custom Exception: Age must be 18 or above.
```

## Author
Jahnavi Goud
