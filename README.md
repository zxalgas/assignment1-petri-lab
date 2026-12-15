# Assignment 1 — Petri Lab

**Student:** Oryngaliyev Zhalgas  
**Group:** IT-2607  
**Course:** Object-Oriented Programming (Java)

## 1. Project Description

This project simulates a colony of microbes in a Petri dish.
Each microbe has a name, species, energy, size, generation and life status.
Microbes can eat, lose energy, divide and die.
The simulation runs for eight ticks and displays the results after each tick.
The project demonstrates basic OOP concepts such as encapsulation, constructors and methods.

## 2. How to Compile and Run

### Requirements

- Java 17 or newer

### Compile the project

```bash
javac -d out src/*.java
```

### Run the simulation

```bash
java -cp out Main
```

### Run the tests

```bash
java -cp out PetriTests
```

## 3. Screenshots and Results

### Main Program

![Simulation results](docs/screenshots/main.png)

### Test Results

![Test results](docs/screenshots/tests.png)

- Total tests: 30
- Passed: 30
- Failed: 0

### UML Class Diagram

![Class diagram](docs/classes.png)

## 4. Questions and Bug Fix

### Why are there no setters for species, energy and generation?

The species of a microbe cannot change after creation.
Energy changes when a microbe eats, lives or divides.
Generation is determined when a new microbe is created.
These restrictions protect the data from incorrect changes.

### Why does tick() save the variable before?

The variable before stores the number of microbes at the beginning of a tick.
New microbes should start their lifecycle during the next tick.
Even though daughter microbes cannot divide immediately, this approach prevents unnecessary processing and keeps the simulation consistent.

### One bug and how I fixed it

During development, I accidentally placed one constructor inside another constructor.
This caused a compilation error.
I fixed the problem by moving the closing bracket to the correct position.

## 5. AI Usage

I used ChatGPT to understand Java concepts, troubleshoot errors
and learn how to work with GitHub Codespaces.

ChatGPT also helped generate the Java classes, test cases,
UML diagram and README documentation.

I compiled the project and ran the simulation and tests
in GitHub Codespaces.