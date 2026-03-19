# Car Rental System - Technical Assessment

## Overview
A Java-based simulation of a car rental reservation engine, focusing on thread-safety and date-overlap logic.

## Tech Stack
* Java
* Maven
* JUnit 5

## How to Run
1. **Tests:** Right-click `src/test/java` and run as JUnit Test, or run `mvn test` from the terminal.
2. **Demo:** Run the `Main.java` class located in `com.service` to see a console demonstration of the reservation logic.

## Key Design Decisions
* **Concurrency:** Used synchronized blocks to prevent overbooking in a multi-threaded environment.
* **Logic:** Implemented a date-range overlap algorithm to ensure cars are only marked unavailable if their rental periods actually clash.