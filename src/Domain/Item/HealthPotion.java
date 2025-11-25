package Domain.Item;

import Domain.Item.Effect;
import Domain.Item.Item;

public class HealthPotion extends Item {
    public HealthPotion() {
        super("Poção de vida", "Cura 20 pontos de vida.", Effect.HEAL, 1);
    }
}
