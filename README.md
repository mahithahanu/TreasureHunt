# Treasure Hunt – Core Java Project

Treasure Hunt is a console-based adventure game developed using **Core Java and Object-Oriented Programming (OOP)** concepts. The player explores a dungeon consisting of seven different rooms, fights monsters, collects coins, purchases weapons and potions, and ultimately defeats the King Goblin to obtain the hidden treasure.

## Project Overview

The dungeon contains seven unique rooms, and the treasure is randomly hidden in one of them. The treasure room is guarded by the King Goblin, while the remaining rooms contain randomly spawned Goblins or Creatures.

The player's objective is to survive the battles, manage health and inventory, collect rewards, and defeat the King Goblin to win the game.

## Features

- **Random Treasure Placement:** The treasure is randomly placed in one of the seven dungeon rooms.
- **Random Monster Spawning:** Normal rooms randomly contain Goblins or Creatures.
- **Combat System:** Fight monsters using attacks, weapons, and potions.
- **Weapon Management:** Purchase and equip different weapons to increase attack damage.
- **Potion System:** Use healing potions and attack-boost potions during gameplay.
- **Inventory Management:** Store, view, equip, and use purchased items.
- **Shop System:** Purchase weapons and potions using collected coins.
- **Health and Coin Management:** Maintain player health, track monster health, and collect rewards.
- **Win/Lose Conditions:** Defeat the King Goblin to win. If player health reaches zero, the game ends.
- **Exception Handling:** Handle invalid inputs, insufficient coins, and other exceptional situations.

## Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- Exception Handling
- Random Class

## Java Concepts Implemented

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields with getter and setter methods |
| Inheritance | Monster and Item parent classes with subclasses |
| Abstraction | Abstract classes for common structures and behaviors |
| Polymorphism | Parent-class references for different monster and item objects |
| Collections | ArrayList and List for managing rooms and inventory |
| Exception Handling | Try-catch and custom exceptions |
| Constructors | Initializing player, monsters, rooms, and items |
| Method Overriding | Providing subclass-specific implementations |
| Randomization | Random treasure placement and monster spawning |

## Project Structure

```text
TreasureHunt/
│
├── Game.java
├── Player.java
├── Dungeon.java
├── Room.java
├── Combat.java
├── Monster.java
├── Goblin.java
├── Creature.java
├── KingGoblin.java
├── Item.java
├── Weapon.java
├── Potion.java
├── AttackPotion.java
├── Inventory.java
├── Shop.java
└── InsufficientCoinsException.java
```

*Note: The structure lists the main classes. Update it if your final project contains additional classes or different filenames.*

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK) installed.
- Any Java IDE or terminal.
- Basic knowledge of running Java applications.

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/mahithahanu/TreasureHunt
```

**2. Navigate to the project directory**

```bash
cd TreasureHunt
```

**3. Compile the Java files**

If your source files are inside the `TreasureHunt` package folder, run this command from its parent directory:

```bash
javac TreasureHunt/*.java
```

**4. Run the application**

```bash
java TreasureHunt.Game
```

## Game Objective

1. Start the game by entering your player name.
2. Explore the seven dungeon rooms.
3. Fight Goblins and Creatures to collect coins.
4. Visit the shop to purchase weapons and potions.
5. Manage your health and inventory carefully.
6. Find the randomly selected treasure room.
7. Defeat the King Goblin to claim victory.

## Winning and Losing Conditions

- **Winning:** Defeat the King Goblin in the treasure room.
- **Losing:** The player's health reaches zero during combat.

## Future Enhancements

- Add more monster types and difficulty levels.
- Introduce additional weapons and special abilities.
- Add save and load game functionality.
- Implement a graphical user interface (GUI).
- Add player statistics and leaderboard functionality.
