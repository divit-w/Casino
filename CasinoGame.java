package casino;

import java.util.*;

public class CasinoGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🎰 Welcome to Casino Paradise 🎰");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
        if (age < 18) {
            System.out.println("Sorry, you must be 18 or older to play!");
            return;
        }

        System.out.print("Enter starting balance: ");
        double bal = sc.nextDouble();
        sc.nextLine();

        Player player = new Player(name, bal);

        while (true) {
            System.out.println("\n--- Game Categories ---");
          System.out.println("1. Machine Games");
        System.out.println("2. Table Games");
        System.out.println("3. Random Number Games");
        System.out.println("4. View Stats");
          System.out.println("5. Add Money");
          System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
         int ch = sc.nextInt();

           if (ch == 6) { // Exit
    System.out.println("Thank you for playing, " + player.name + "!");
    break;
}

else if (ch == 5) { // Add Money feature
    System.out.print("Enter amount to add: ");
    double add = sc.nextDouble();
    if (add <= 0) {
        System.out.println("Invalid amount! Try again.");
    } else {
        player.balance += add;
        System.out.println("💵 Successfully added $" + add);
        System.out.printf("New Balance: $%.2f%n", player.balance);
    }
    continue;
}

            Game game = null;
            if (ch == 1) {
                System.out.println("Choose a Machine Game:");
                System.out.println("1. Book of Dead");
                System.out.println("2. Mega Moolah");
                System.out.println("3. Classic Slot");
                int s = sc.nextInt();
                if (s == 1) game = new BookOfDead();
                else if (s == 2) game = new MegaMoolah();
                else game = new Slot();
            } else if (ch == 2) {
                System.out.println("Choose a Table Game:");
                System.out.println("1. Roulette");
                System.out.println("2. Blackjack");
                System.out.println("3. Baccarat");
                int s = sc.nextInt();
                if (s == 1) game = new Roulette();
                else if (s == 2) game = new Blackjack();
                else game = new Baccarat();
            } else if (ch == 3) {
                System.out.println("Choose a Random Number Game:");
                System.out.println("1. High or Lower");
                System.out.println("2. Craps");
                System.out.println("3. Red or Black");
                int s = sc.nextInt();
                if (s == 1) game = new HighLower();
                else if (s == 2) game = new Craps();
                else game = new RedBlack();
            } else if (ch == 4) {
                player.showStats();
                continue;
            } else {
                System.out.println("Invalid choice!");
                continue;
            }

            if (game == null) {
                System.out.println("Invalid game choice!");
                continue;
            }

            System.out.print("Enter bet amount (Min $" + game.getMinBet() + "): ");
            double bet = sc.nextDouble();
            if (bet < game.getMinBet()) {
                System.out.println("Bet too low!");
                continue;
            }
            if (bet > player.balance) {
                System.out.println("You don’t have enough balance!");
                continue;
            }

            boolean won = game.play();
            double amount = won ? bet * game.getMultiplier() : bet;
            player.updateStats(won, amount, game.getName());

            if (won) game.blink("🎉 YOU WIN! 🎉", 3);
            else game.blink("❌ YOU LOST ❌", 3);

            System.out.printf("New Balance: $%.2f%n", player.balance);
        }

        sc.close();
    }
}
