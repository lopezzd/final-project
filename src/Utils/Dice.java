package Utils;

import java.util.concurrent.ThreadLocalRandom;

public final class Dice {

    private Dice() {
        throw new UnsupportedOperationException("Esta é uma classe utilitária e não pode ser instanciada.");
    }
    public static int roll(int faces) {
        if (faces < 1) {
            throw new IllegalArgumentException("O número de faces do dado deve ser pelo menos 1.");
        }
        return ThreadLocalRandom.current().nextInt(1, faces + 1);
    }
}
