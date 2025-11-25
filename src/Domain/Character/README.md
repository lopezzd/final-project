# Character

This is the base class for all characters in the game, including the player and enemies.

## Attributes

- `name` (String): The name of the character.
- `health` (int): The health of the character.
- `damage` (int): The damage the character deals.
- `defense` (int): The defense of the character.
- `level` (int): The level of the character.
- `inventory` (Inventory): The character's inventory.

## Methods

- `attack(Character target)`: Attacks another character.
- `takeDamage(int damage)`: Reduces the character's health by a certain amount.
- `isAlive()`: Checks if the character is still alive.
- `useItem(Item item)`: Uses an item from the inventory.
