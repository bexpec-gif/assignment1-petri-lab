# Petri Lab: Grow Your First Colony

## 1. What the program does
This program simulates a colony of microbes living inside a Petri dish over discrete time ticks. Each microbe has a name, species, energy, size, generation, and living status, and protects its data through strict validation rules. On each tick, living microbes burn energy based on their size, die if their energy reaches zero, and divide when their energy is at least 80. The Petri dish stores microbes in a fixed-size array, manages feeding, advances time, removes dead microbes without leaving gaps, and reports colony statistics.

## 2. How to compile and run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
### Main output
![Main output](docs/screenshots/main.png)

### PetriTests output
![PetriTests output](docs/screenshots/tests.png)

## 4. Reflection
- **Why no setters for `species`, `energy`, and `generation`:** A microbe's species is a permanent biological identity, so it must never change after creation. Energy should only change through controlled actions (`eat`, `live`, `divide`) to guarantee bounds (0–100) and proper death/overflow handling. Generation is determined strictly by division (`parent.generation + 1`) and should not be modified arbitrarily from outside.
- **Why `tick()` saves `before`:** Even though a newborn daughter has at most 50 energy and cannot divide on the same tick, saving `before` ensures newly added daughters are not processed by `live()` or `divide()` during the tick they were born, keeping the loop boundary clear and preventing newborn microbes from losing energy before their first full tick.
- **Bug met and fixed:** When implementing `eat(int food)` with large inputs like `Integer.MAX_VALUE`, writing `energy + food > 100` causes integer overflow into a negative number. I fixed it by checking `food >= 100 - energy` instead.

## 5. AI use
I used Gemini to understand Java syntax such as `final`, `this(...)`, `isBlank()`, and array management