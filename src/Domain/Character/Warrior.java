package Domain.Character;

import Domain.Inventory.Inventory;
import Utils.Dice;

public class Warrior extends Character {

    public Warrior(String name, int health, int damage, int defense, int level, Inventory inventory) {
        super(name, health, damage, defense, level, inventory);
    }

    public Warrior(String name, int health, int damage, int defense, int level) {
        super(name, health, damage, defense, level);
    }

    public Warrior(Warrior other) {
        super(other);
    }

    @Override
    public void attack(Character target) {
        int diceRoll = Dice.roll(8);
        int effectiveAttack = getDamage() + diceRoll;

        System.out.printf("%s ataca %s com sua espada! (Rolagem de dado: %d)%n",
                getName(), target.getName(), diceRoll);

        target.takeDamage(effectiveAttack);
    }
}
