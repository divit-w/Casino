package casino;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Player {
    String name;
    double balance;
    int gamesPlayed, gamesWon;
    ArrayList<String> history = new ArrayList<>();

    Player(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void updateStats(boolean won, double amount, String game) {
        gamesPlayed++;
        if (won) {
            balance += amount;
            gamesWon++;
            history.add(game + " - WON $" + amount);
        } else {
            balance -= amount;
            history.add(game + " - LOST $" + amount);
        }
    }

void showStats() {
    Frame f = new Frame("Player Statistics");

    f.setLayout(null); // manual positioning

    // Labels for basic info
    Label l1 = new Label("🎰 Player Statistics 🎰");
    l1.setBounds(130, 50, 200, 30);
    f.add(l1);

    Label nameL = new Label("Name: " + name);
    nameL.setBounds(50, 100, 250, 20);
    f.add(nameL);

    Label balL = new Label("Balance: $" + String.format("%.2f", balance));
    balL.setBounds(50, 130, 250, 20);
    f.add(balL);

    Label playL = new Label("Games Played: " + gamesPlayed);
    playL.setBounds(50, 160, 250, 20);
    f.add(playL);

    Label wonL = new Label("Games Won: " + gamesWon);
    wonL.setBounds(50, 190, 250, 20);
    f.add(wonL);

    Label histL = new Label("History:");
    histL.setBounds(50, 220, 100, 20);
    f.add(histL);

    // TextArea to show game history
  TextArea historyArea = new TextArea();
historyArea.setBounds(50, 250, 300, 120);
historyArea.setEditable(false); // 👈 makes it read-only
for (String h : history) {
    historyArea.append(h + "\n");
}
f.add(historyArea);


    // Close Button
    Button closeBtn = new Button("Close");
    closeBtn.setBounds(150, 390, 80, 30);
    f.add(closeBtn);

    closeBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            f.dispose(); // close frame
        }
    });

    // Frame setup
    f.setSize(400, 450);
    f.setVisible(true);

    // Handle close button (X)
    f.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            f.dispose();
        }
    });
}

}

