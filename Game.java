package casino;

import java.util.*;

abstract class Game {
    String name;
    double minBet, multiplier;

    Game(String name, double minBet, double multiplier) {
        this.name = name;
        this.minBet = minBet;
        this.multiplier = multiplier;
    }

    public abstract boolean play();

    public String getName() { return name; }
    public double getMinBet() { return minBet; }
    public double getMultiplier() { return multiplier; }

    void loading(String msg) {
        System.out.print(msg);
        for (int i = 0; i < 3; i++) {
            try { Thread.sleep(400); } catch (Exception e) {}
            System.out.print(".");
        }
        System.out.println();
    }

    void blink(String msg, int times) {
        for (int i = 0; i < times; i++) {
            System.out.print("\r" + msg);
            try { Thread.sleep(300); } catch (Exception e) {}
            System.out.print("\r      ");
            try { Thread.sleep(300); } catch (Exception e) {}
        }
        System.out.println("\r" + msg);
    }
}
