package Domain.Enemy;

import Domain.Character.Character;
import Utils.Dice;

public class Dragon extends Character {

    public Dragon() {
        super("Dragão", 150, 25, 15, 10);
    }

    public Dragon(Dragon other) {
        super(other);
    }

    @Override
    public void attack(Character target) {
        int diceRoll = Dice.roll(20);
        int effectiveAttack = getDamage() + diceRoll;

        System.out.printf("%s cospe uma rajada de fogo em %s! (Rolagem de dado: %d)%n",
                getName(), target.getName(), diceRoll);

        target.takeDamage(effectiveAttack);
    }
}
