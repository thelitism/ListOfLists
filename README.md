# ListOfLists

A Java project developed as a coursework assignment for the Softwaretechnik (SWT) course at TU Dortmund.

## Overview

`ListOfLists` is a generic data structure that stores multiple lists and allows their elements to be accessed through a single iterator.

It also supports customizable aggregation operations through the Strategy Design Pattern.

## Features

- Generic data structure supporting different element types.
- Custom iterator for traversing nested lists as a flattened sequence.
- Strategy-based aggregation of individual lists.
- Type-safe aggregation using Java Generics.
- Input validation for negative list indices.
- Tests for iteration, aggregation, and invalid input handling.

## Concepts Demonstrated

- Java Generics
- Java Collections Framework
- Iterator Pattern
- Strategy Design Pattern
- Exception Handling
- Basic testing

## Project Structure

```text
ListOfLists/
├── src/
│   ├── ListOfLists.java
│   ├── ConcatStrategy.java
│   └── SumUpStrategy.java
├── test/
│   ├── ListOfListsTest.java
│   ├── NegativeIndexTest.java
│   └── StrategyTest.java
├── README.md
└── .gitignore
```

## Requirements

- Java Development Kit (JDK) 11 or later

## Compilation

Compile the source files:

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
```

## Running the Tests

Compile the source and test files:

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java test/*.java
```

Run the tests:

```bash
java -cp out ListOfListsTest
java -cp out NegativeIndexTest
java -cp out StrategyTest
```

## Academic Context

This project was developed as an individual university coursework assignment at TU Dortmund.

It has been further refined with additional input validation, type-safe generics, and manually implemented tests.

## License

This project is provided just for educational and portfolio purposes.


## Example Output

Running `Main.java` demonstrates flattening nested lists and applying aggregation strategies.

```text
All names:
John
Eve
Bob

Concatenated lists:
[John-Eve, Bob]

Sum of each list:
[30, 20]
```

## Running the Example

Compile the source files:

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
```

Run the example:

```bash
java -cp out Main
```