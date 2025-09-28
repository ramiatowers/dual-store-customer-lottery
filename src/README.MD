Customer Lottery (Dual-Store)

A tiny Java 17 demo that defines one interface for customer sign-ups and result announcements across two different stores (stationery and computer). One contract, two implementations, shared behavior. Includes a random draw (1..1000) for the winning number.

What it does
•	Defines an interface CustomerLottery with:
•	enrollData(String name, String phone)
•	announceResult(int winningNumber)
•	Implements the interface in two stores: StationeryStore and ComputerStore.
•	Stores enrollments locally and prints confirmations.
•	Performs a random draw (1..1000) and announces the winning number from both stores.

How to run
•	Java 17+
•	Compile and run Main:
•	javac -d out src/main/java/com/ramiro/lottery/*.java
•	java -cp out com.ramiro.lottery.Main

Project structure
•	CustomerLottery — interface (contract)
•	StationeryStore, ComputerStore — implementations
•	CustomerEntry — simple value type for name/phone
•	Main — demo that enrolls customers and announces the draw

Notes
•	Replace the sample enrollments with user input if needed (Scanner).
•	The draw is intentionally simple (Random().nextInt(1000)+1).