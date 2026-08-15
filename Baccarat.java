package casino;

import java.util.*;

class Baccarat extends Game {
    Baccarat() { super("Baccarat", 60, 3); }

    public boolean play() {
        loading("Drawing Cards");
        int player = 1 + new Random().nextInt(9);
        int banker = 1 + new Random().nextInt(9);
        return player > banker;
    }
}
