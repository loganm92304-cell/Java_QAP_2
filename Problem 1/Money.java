public class Money implements Comparable<Money> {
    private long dollars;
    private int cents;

    // Constructor using double
    public Money(double amount) {
        dollars = (long) amount;
        cents = (int) Math.round((amount - dollars) * 100);

        if (cents == 100) {
            dollars++;
            cents = 0;
        }
    }

    // Copy Constructor
    public Money(Money other) {
        this.dollars = other.dollars;
        this.cents = other.cents;
    }

    public void add(Money amount) {
        this.dollars += amount.dollars;
        this.cents += amount.cents;

        if (cents >= 100) {
            dollars++;
            cents -= 100;
        }
    }

    public void subtract(Money amount) {
        this.dollars -= amount.dollars;
        this.cents -= amount.cents;

        if (cents < 0) {
            dollars--;
            cents += 100;
        }
    }

    public boolean equals(Money other) {
        return this.dollars == other.dollars && this.cents == other.cents;
    }

    public int compareTo(Money other) {
        if (this.dollars != other.dollars)
            return Long.compare(this.dollars, other.dollars);
        return Integer.compare(this.cents, other.cents);
    }

    public String toString() {
        return String.format("$%d.%02d", dollars, cents);
    }
}