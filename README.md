# Laundry Management System 🧺
A Java-based system implementing Design Patterns (Strategy, State, Observer, Factory).

## Architecture
![UML Diagram](./docs/uml_diagram.png)

## Design Patterns Used
* **Strategy:** Pricing logic.
* **State:** Order lifecycle management.
* **Observer:** Decoupled notifications.
* **Factory:** Centralized object creation.

## How to Run
```bash
javac -d bin -sourcepath src src/com/laundry/Main.java
java -cp bin com.laundry.Main