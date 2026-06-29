import java.util.Random;

public class War {

    private static final char[] SUITS = {'s','h','d','c'};
    private static final Random RNG = new Random();

    private static char randomSuit() {
        return SUITS[RNG.nextInt(SUITS.length)];
    }

    private static int randomValue() {
        return RNG.nextInt(13) + 1; // 1..13 (Ace = 1 low)
    }

    // TODO 4 (helper): return a suit different from current
    private static char differentSuit(char current) {
        char s;
        do {
            s = randomSuit();
        } while (s == current);
        return s;
    }

    public static void main(String[] args) {
        // TODO 1: Create two cards
        Card player = new Card(randomSuit(), randomValue());
        Card computer = new Card(randomSuit(), randomValue());

        // TODO 2: Ensure not exactly the same (same suit AND value)
        if (player.getSuit() == computer.getSuit()
                && player.getValue() == computer.getValue()) {
            computer.setSuit(differentSuit(computer.getSuit()));
        }

        // TODO 3: Print both cards
        System.out.println("Player card: " + player);
        System.out.println("Computer card: " + computer);

        // TODO 5: Compare values only
        if (player.getValue() == computer.getValue()) {
            System.out.println("It's a tie!");
        } else if (player.getValue() > computer.getValue()) {
            System.out.println("Player wins!");
        } else {
            System.out.println("Computer wins!");
        }
    }
}
