package model.secret;

public class Especia {
    private double amount;
    private boolean active;

    public Especia(double amount) {
        this.amount = amount;
        this.active = true;
    }

    public double getAmount() { return this.amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void addAmount(double amount) { this.amount += amount; }
    public boolean withDrawAmount(double amount) {
        if ((this.amount - amount) >= 0) {
            this.amount -= amount;
            return true;
        }
        return false;
    }
}
