# Bank System

A simple Java-based banking system that manages accounts, customers, transactions, and provides mini statements.

## Features

- Account management
- Customer information
- Transaction processing
- Mini statement generation
- Bank operations

## Project Structure

- `src/Main.java`: Entry point of the application
- `src/model/`: Contains model classes (Account, Bank, Customer, MiniStatement, Transaction)
- `src/service/`: Contains service classes (TransactionService)

## How to Run

1. Ensure you have Java installed on your system.
2. Navigate to the project root directory.
3. Compile the Java files:
   ```
   javac src/*.java src/model/*.java src/service/*.java
   ```
4. Run the application:
   ```
   java -cp . src.Main
   ```

