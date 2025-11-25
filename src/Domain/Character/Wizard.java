package Domain.Character;

import Domain.Inventory.Inventory;
import Utils.Dice;

public class Wizard extends Character {

    private int mana;
    private final int maxMana;
    private static final int SPELL_COST = 15;

    public Wizard(String name, int health, int damage, int defense, int level, Inventory inventory) {
        super(name, health, damage, defense, level, inventory);
        this.maxMana = 80;
        this.mana = this.maxMana;
    }

    public Wizard(String name, int health, int damage, int defense, int level) {
        super(name, health, damage, defense, level);
        this.maxMana = 80;
        this.mana = this.maxMana;
    }

    public Wizard(Wizard other) {
        super(other);
        this.maxMana = other.maxMana;
        this.mana = other.mana;
    }

    @Override
    public void attack(Character target) {
        if (this.mana < SPELL_COST) {
            System.out.printf("%s tenta lançar um feitiço, mas não tem mana suficiente!%n", getName());
            return;
        }

        this.mana -= SPELL_COST;
        int diceRoll = Dice.roll(12);
        int effectiveAttack = getDamage() + diceRoll;

        System.out.printf("%s lança um feitiço arcano em %s! (Custo de mana: %d, Rolagem: %d)%n",
                getName(), target.getName(), SPELL_COST, diceRoll);

        target.takeDamage(effectiveAttack);
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void restoreMana(int amount) {
        this.mana = Math.min(this.maxMana, this.mana + amount);
        System.out.printf("%s restaurou %d de mana. Mana atual: %d/%d%n", getName(), amount, this.mana, this.maxMana);
    }
}
