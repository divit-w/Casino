package casino;

import java.util.*;

class Roulette extends Game {
    Roulette() { super("Roulette", 40, 3); }

    public boolean play() {
        loading("Spinning Wheel");
        int r = new Random().nextInt(36);
        return r % 2 == 0;
    }
}
