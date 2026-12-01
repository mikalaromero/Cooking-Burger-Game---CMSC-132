## Cooking Burger Game

A Java cooking game where players take on the role of a chef, assemble burgers to fulfill customer orders, and race against the clock!

## Overview

Burger Master Chef is a 2D cooking game developed for a partner project in my object-oriented programming course. Players navigate a kitchen, collect ingredients, and assembling burgers according to customer recipes before their patience runs out. The goal is to score as many points as you can before the 3-minute gaming timer goes off.

The game features multiple burger recipes, interactive kitchen elements, and a scoring system that rewards players for completing orders correctly.

[View Gameplay Here!](https://www.youtube.com/watch?v=2N1_wvRFanc)

## Features

- **Interactive Player Movement:** Navigate the kitchen using WASD or arrow keys.
- **Ingredient Collection:** Pick up ingredients from the kitchen counter.
- **Burger Assembly:** Stack ingredients on a tray to build customer orders.
- **Multiple Recipes:** Prepare cheeseburgers, hamburgers, veggie burgers, and chicken sandwiches.
- **Customer Orders:** View requested ingredients and track customer patience with a countdown bar.
- **Scoring System:** Earn 100 points for correctly completing an order and lose 50 points when a customer's timer expires.
- **Trash System:** Discard individual ingredients or clear the entire tray.
- **Timed Gameplay:** Complete as many orders as possible within a three-minute game.

## Controls

| Key | Action |
|---|---|
| W / ↑ | Move up |
| A / ← | Move left |
| S / ↓ | Move down |
| D / → | Move right |

Move into ingredients to pick them up, then bring them to the tray to assemble a burger. Use the trash can to discard an incorrect burger if ingredients are placed on tray in the wrong order.

## Technologies

- Java
- Java AWT (`Graphics`, `Color`, `KeyListener`)
- Object-Oriented Programming
- Java Collections (`ArrayList`, `List`)
- Enums and Interfaces
- Inner Classes

## Project Structure

- `CookingBurger.java` — Main game loop, rendering, customer management, and scoring.
- `Player.java` — Player movement, ingredient pickup, and collision detection.
- `Customer.java` — Customer behavior, order tracking, and patience timer.
- `RecipeType.java` — Defines available burger recipes and their required ingredients.
- `IngredientElement.java` — Represents individual ingredients.
- `TrayElement.java` — Handles burger assembly and ingredient stacking.
- `TrashElement.java` — Handles discarding ingredients.
- `Order.java` — Manages order completion and timer logic.
- `Element.java` — Interface defining shared game element behavior.
- `Droppable.java` — Interface defining ingredient drop interactions.
- `Polygon.java` / `Point.java` — Provides the geometric foundation for game objects.
- `Game.java` — Provides the game window and rendering loop.

---

Developed collaboratively by **Mikala Romero and Hansika Yan**.
