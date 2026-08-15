package casino;

import java.util.*;

class RedBlack extends Game {
    RedBlack() { super("Red or Black", 25, 2.5); }

    public boolean play() {
        loading("Drawing Card");
        int c = new Random().nextInt(2);
        return c == 0;
    }
}
