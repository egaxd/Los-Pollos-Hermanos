package model.store;

public class Product {
    private String id;
    private String name;
    private String description;
    private int amount;
    private double weightPerUnit;

    private static final long MODULE = 1000000007L;

    public Product (String name, String description, int amount, double weightPerUnit) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.weightPerUnit = weightPerUnit;
        this.id = generateID();
    }

    private int condensation(String name, String description) {
        String base = name + " " + description;
        long h = 0L; 
        for (int i = 0; i < base.length(); i++) {
            h = (h * 31 + base.charAt(i)) % (MODULE);
        }
        return (int)h;
    }

    private String generateID() {
        int h = condensation(this.name, this.description);
        String id = Integer.toString(h);
        return ("PROD-" + id);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getWeightPerUnit() {
        return weightPerUnit;
    }

    public void setWeightPerUnit(double weightPerUnit) {
        this.weightPerUnit = weightPerUnit;
    }

    public double getTotalWeight() {
        return (this.amount * this.weightPerUnit);
    }

    public boolean addAmount(int amount) {
        this.amount += amount;
        return true;
    }

    public boolean withDrawAmount(int amount) {
        if((this.amount - amount) >= 0) {
            this.amount -= amount;
            return true;
        }
        return false;
    }
}
