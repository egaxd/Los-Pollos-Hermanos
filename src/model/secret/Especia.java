package model.secret;

public class Especia {
    private double amount;

    public Especia(double amount) {
        this.amount = amount;
    }

    public double getAmount() { return this.amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public void addAmount(double amount) { this.amount += amount; }
    public boolean withDrawAmount(double amount) {
        if ((this.amount - amount) >= 0) {
            this.amount -= amount;
            return true;
        }
        return false;
    }
}
