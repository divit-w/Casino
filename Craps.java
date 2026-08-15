package casino;

import java.util.*;

class Craps extends Game {
    Craps() { super("Dice Roll", 30, 3); }

    public boolean play() {
        loading("Rolling Dice");
        int dice = 1 + new Random().nextInt(6);
        return dice == 6;
    }
}
