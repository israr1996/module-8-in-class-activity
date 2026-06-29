public class Card {
    // TODO 1: fields
    private char suit;
    private int value;

    // TODO 2: constructor
    public Card(char suit, int value) {
        this.suit = suit;
        setValue(value);
    }

    public char getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public void setSuit(char suit) {
        this.suit = suit;
    }

    // TODO 3: setValue with validation
    public void setValue(int value) {
        if (value < 1 || value > 13) {
            this.value = 1;
        } else {
            this.value = value;
        }
    }

    @Override
    public String toString() {
        return value + " of " + suitToName(suit);
    }

    private String suitToName(char s) {
        return switch (s) {
            case 's' -> "Spades";
            case 'h' -> "Hearts";
            case 'd' -> "Diamonds";
            case 'c' -> "Clubs";
            default -> "Unknown";
        };
    }
}
