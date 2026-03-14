# Chilli Chocolate Game 🍫🌶️

A Java console game where the player competes against the computer by taking chocolates from a pile.  
The player forced to take the **last chocolate loses** and must eat the chilli!

This project demonstrates Java programming concepts including arrays, file handling, records, and simple AI decision-making.

---

## Game Rules

- A pile of chocolates is placed on the table.
- The computer and the player take turns.
- On each turn, a player can take **1, 2, or 3 chocolates**.
- You **cannot take more chocolates than remain**.
- Whoever takes the **last chocolate loses**.

---

## Features

- Player vs Computer gameplay
- Computer "learning" system that records previous moves
- Multiple rounds of gameplay
- Transaction-style learning records stored in files
- Input validation
- Game statistics summary at the end

---

## Technologies Used

- Java
- File handling
- Random number generation
- Arrays and records
- Console input/output

---

## How to Run the Game

1. Install **Java JDK**
2. Compile the program:


javac ChilliChocolateGame_8.java


3. Run the game:


java ChilliChocolateGame_8


---

## Example Gameplay


Welcome to the Chilli Chocolate Game!

Please enter your username: Alex
Please enter the amount of chocolates to start with: 10

Computer takes 2 chocolates
Your turn! Take 1, 2 or 3 chocolates:


The game continues until one player takes the final chocolate.

---

## Learning Mechanism

The computer stores move data in a file named:


records_<startingChocolate>.txt


Example:


records_10.txt


This allows the computer to **adjust its strategy based on previous games**.

---

## Author

**Doğa Gül**

Mini Project – Level 8  
December 2025

---

## References

GeeksforGeeks – Java and programming tutorials  
https://www.geeksforgeeks.org/

Java Documentation  
https://docs.oracle.com/javase/
