package Domain.Enemy;

import Domain.Character.Character;
import Utils.Dice;

public class Orc extends Character {

    public Orc() {
        super("Orc", 50, 10, 5, 3);
    }

    public Orc(Orc other) {
        super(other);
    }

    @Override
    public void attack(Character target) {
        int diceRoll = Dice.roll(6);
        int effectiveAttack = getDamage() + diceRoll;

        System.out.printf("%s ataca %s com seu machado velho! (Rolagem de dado: %d)%n",
                getName(), target.getName(), diceRoll);

        target.takeDamage(effectiveAttack);
    }
}
