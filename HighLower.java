package casino;

import java.util.*;

class HighLower extends Game {
    HighLower() { super("High or Lower", 20, 2); }

    public boolean play() {
        loading("Drawing Number");
        int num = new Random().nextInt(10);
        return num >= 5;
    }
}
