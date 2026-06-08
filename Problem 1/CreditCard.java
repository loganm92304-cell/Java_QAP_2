public class CreditCard {
    private Person owner;
    private Money balance;
    private Money creditLimit;

    public CreditCard(Person owner, Money limit) {
        this.owner = owner;
        this.creditLimit = new Money(limit); // copy constructor
        this.balance = new Money(0.0);
    }

    public Money getBalance() {
        return new Money(balance); // return copy
    }

    public Money getCreditLimit() {
        return new Money(creditLimit);
    }

    public String getPersonals() {
        return owner.toString();
    }

    public void charge(Money amount) {
        Money newBalance = new Money(balance);
        newBalance.add(amount);

        if (newBalance.compareTo(creditLimit) > 0) {
            System.out.println("Exceeds credit limit");
        } else {
            balance.add(amount);
            System.out.println("Charge: " + amount);
        }
    }

    public void payment(Money amount) {
        balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }
}