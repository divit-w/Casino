package casino;

import java.util.*;

 class MegaMoolah extends Game {
    MegaMoolah() { super("Mega Moolah", 100, 6); }

    public boolean play() {
        loading("Spinning");
        int x = new Random().nextInt(10);
        return x > 6;
    }
}
