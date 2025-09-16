Banking Application (Frontend + Java Backend)
--------------------------------------------

What's included:
- index.html       -> frontend demo (Observer + Strategy + Command) (open in browser)
- banking.js       -> frontend JS logic
- BankingApplication.java -> Java console backend demonstrating same patterns
- README.txt       -> this file

How to run the frontend:
1. Unzip the package and open `index.html` in a web browser.
2. Click buttons to see live updates and notifications in the log box.

How to compile & run the Java backend:
1. Make sure you have Java (JDK) installed (javac + java on PATH).
2. In a terminal, cd to the folder containing BankingApplication.java
3. Compile: javac BankingApplication.java
4. Run:     java BankingApplication
5. You will see console notifications printed for each action.

Sample Java output (expected):
--------------------------------
Notification for Rama: Rama deposited 2000.0. Balance: 7000.0
Notification for Shiva: Rama deposited 2000.0. Balance: 7000.0
Notification for Rama: Rama withdrew 1000.0 (Fee: 10.0). Balance: 5990.0
Notification for Shiva: Rama withdrew 1000.0 (Fee: 10.0). Balance: 5990.0
Notification for Rama: Shiva withdrew 3000.0 (Fee: 60.0). Balance: 6940.0

Let me know if you'd like:
- a Maven/Gradle project setup for the Java code,
- more command types (Transfer, PrintStatement),
- undo/redo for commands, or
- a REST backend that the frontend can call.
