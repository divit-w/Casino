<h1 align="center">Casino Paradise</h1>
<p align="center"><strong>A fully-featured terminal-based casino simulator suite featuring table, machine, and random number games.</strong></p>

---

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/CLI_Application-000000?style=for-the-badge&logo=windows-terminal&logoColor=white" alt="CLI App" />
</p>

---

## Overview / Problem Statement
**Casino Paradise** is an object-oriented Java console application designed to simulate a complete casino experience right in your terminal. It provides a modular framework where different game types inherit from a base `Game` class, allowing for an extensible, realistic gambling simulation with persistent session wallets.

## Key Features
- **Machine Games**: Includes games of chance like Slot, Mega Moolah, and Book of Dead.
- **Table Games**: Standard casino classics including Roulette, Blackjack, and Baccarat.
- **Random Number Games**: Features High/Lower, Craps, and Red/Black.
- **Wallet & Stat Tracking**: Players can add funds, place bets, and track their wins/losses across a single session.

## Architecture & Workflow
The project heavily utilizes **Object-Oriented Programming (OOP)** principles:
- **Inheritance**: All specific game classes (`Blackjack.java`, `Roulette.java`) extend a base abstract class or interface (`Game.java` or `CasinoGame.java`).
- **Encapsulation**: Player stats, balances, and session histories are securely managed within the `Player` class.
- **Event Loop**: A central while-loop in `CasinoGame.main()` acts as the casino lobby, routing the user to their desired game instance.

## Directory Structure
```text
Casino/
├── Baccarat.java         # Baccarat game logic
├── Blackjack.java        # Blackjack game logic
├── BookOfDead.java       # Book of Dead slot logic
├── CasinoGame.java       # Main entry point and lobby loop
├── Craps.java            # Craps game logic
├── Game.java             # Base Game class definition
├── HighLower.java        # High/Lower number guessing
├── MegaMoolah.java       # Mega Moolah game logic
├── Player.java           # Player entity, wallet, and stats
├── RedBlack.java         # Red or Black choice game
├── Roulette.java         # Roulette game logic
└── Slot.java             # Classic slot machine logic
```
*(Note: `.class` compiled bytecodes are also present in the repository).*

## Getting Started & Local Setup

### Prerequisites
- **Java Development Kit (JDK) 8+** installed on your machine.

### Step-by-Step Setup
1. **Clone the repository**:
   ```bash
   git clone https://github.com/divit-w/Casino.git
   cd Casino
   ```
2. **Compile the Java files**:
   ```bash
   javac *.java
   ```
3. **Run the Casino Application**:
   ```bash
   java casino.CasinoGame
   ```
4. **Gameplay**: Follow the interactive terminal prompts to set your name, age, starting balance, and choose your games!

## License & Credits
- **Author**: divit-w
- **License**: MIT License
