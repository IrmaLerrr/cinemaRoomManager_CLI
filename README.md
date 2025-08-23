# Cinema Room Manager

A Java-based cinema management system that runs in the command line. This project allows you to manage a cinema theater, including seat booking, room visualization, and sales statistics. This project was completed as part of the [Hyperskill](https://hyperskill.org/projects/133) educational project.

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen)
![Architecture](https://img.shields.io/badge/Architecture-OOP-blue)

## How to Run It

**Prerequisites:** Make sure you have Java 17 or later installed on your machine.

1.  **Clone & Navigate:**
    ```bash
    git clone https://github.com/IrmaLerrr/cinemaRoomManager_CLI.git
    cd cinemaRoomManager_CLI/src/cinema
    ```

2.  **Compile & Play:**
    ```bash
    # Compile the Java source files
    javac *.java

    # Run the game!
    java Main
    ```

## How to Use

1.  **Initial Setup:** When you start the program, you'll be asked to define your cinema room dimensions (number of rows and seats per row).

2.  **Main Menu:** You'll see a menu with options:
    ```
    1. Show the seats
    2. Buy a ticket
    3. Statistics
    0. Exit
    ```

3.  **Key Features:**
    - **Show Seats:** Displays the cinema room with available (S) and booked (B) seats
    - **Buy Ticket:** Allows you to book a seat by specifying row and seat numbers
    - **Statistics:** Shows current sales statistics including:
      - Number of purchased tickets
      - Percentage of occupancy
      - Current income
      - Total potential income

4.  **Pricing:** Tickets have dynamic pricing:
    - $10 for seats in the first half of rows
    - $8 for seats in the back half
    - Total income calculation includes all potential revenue

## Project Architecture

This project follows an Object-Oriented Programming (OOP) design:

- **Main.java**
Entry point. Handles the main menu and program flow
- **ScreenRoom.java**
Represents the cinema room - manages seating arrangement
- **Seat.java** 
Models individual seats with state (available/booked)
- **Statistics.java**
Handles calculations and reporting of sales metrics
- **InputHandler.java**
Manages user input validation and parsing

