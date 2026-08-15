package casino;

import java.util.*;

 class Slot extends Game {
    Slot() { super("Classic Slot", 30, 3); }

    public boolean play() {
        loading("Spinning");
        int a = new Random().nextInt(5);
        return a == 3;
    }
}
