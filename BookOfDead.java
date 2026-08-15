package casino;

import java.util.*;

 class BookOfDead extends Game {
    BookOfDead() { super("Book of Dead", 50, 4); }

    public boolean play() {
        loading("Spinning");
        int win = new Random().nextInt(2);
        return win == 1;
    }
}
