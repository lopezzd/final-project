package Domain.Character;

import Domain.Inventory.Inventory;
import Utils.Dice;

public class Archer extends Character {

    private static final int CRITICAL_CHANCE = 25; // Chance de 25% de acerto crítico

    public Archer(String name, int health, int damage, int defense, int level, Inventory inventory) {
        super(name, health, damage, defense, level, inventory);
    }

    public Archer(String name, int health, int damage, int defense, int level) {
        super(name, health, damage, defense, level);
    }

    public Archer(Archer other) {
        super(other);
    }

    @Override
    public void attack(Character target) {
        int diceRoll = Dice.roll(10);
        boolean isCritical = Dice.roll(100) <= CRITICAL_CHANCE;

        System.out.printf("%s dispara uma flecha em %s! (Rolagem de dado: %d)%n",
                getName(), target.getName(), diceRoll);

        if (isCritical) {
            System.out.println("### ACERTO CRÍTICO! ###");
            diceRoll *= 2; // Dobra o valor do dado
        }

        int effectiveAttack = getDamage() + diceRoll;
        target.takeDamage(effectiveAttack);
    }
}
