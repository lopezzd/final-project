package Domain.Enemy;

import Domain.Character.Character;
import Utils.Dice;

public class Goblin extends Character {

    public Goblin() {
        super("Goblin", 30, 5, 2, 1);
    }

    public Goblin(Goblin other) {
        super(other);
    }

    @Override
    public void attack(Character target) {
        int diceRoll = Dice.roll(4);
        int effectiveAttack = getDamage() + diceRoll;

        System.out.printf("%s ataca %s com seu punhal enferrujado! (Rolagem de dado: %d)%n",
                getName(), target.getName(), diceRoll);

        target.takeDamage(effectiveAttack);
    }
}
