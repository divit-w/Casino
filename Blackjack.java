package casino;

import java.util.*;

class Blackjack extends Game {
    Blackjack() { super("Blackjack", 70, 2); }

    public boolean play() {
        loading("Dealing Cards");
        int user = 15 + new Random().nextInt(7);
        int dealer = 17 + new Random().nextInt(5);
        return user > dealer && user <= 21;
    }
}
