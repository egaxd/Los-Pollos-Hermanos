package model.store;

public class Product {
    private final String id;
    private String name;
    private String description;
    private int amount;
    private double weightPerUnit;
    private boolean active;

    private static final long MODULE = 1000000007L;

    public Product (String name, String description, int amount, double weightPerUnit) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.weightPerUnit = weightPerUnit;
        this.active = true;
        this.id = generateID();
    }

    private int condensation(String name, String description) {
        String nameL = name.trim().toLowerCase();
        String descriptionL = description.trim().toLowerCase();
        String base = nameL + " " + descriptionL;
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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public double getWeightPerUnit() { return weightPerUnit; }
    public void setWeightPerUnit(double weightPerUnit) { this.weightPerUnit = weightPerUnit; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public double getTotalWeight() {
        return (this.amount * this.weightPerUnit);
    }

    public void addAmount(int amount) {
        this.amount += amount;
    }

    public boolean withDrawAmount(int amount) {
        if((this.amount - amount) >= 0) {
            this.amount -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String descriptionText = this.description;
        if(descriptionText == null) {
            descriptionText = "";
        }

        String descriptionLine;
        String descriptionLine2 = "";
        String descriptionLine3 = "";

        if(descriptionText.length() <= 40) {
            descriptionLine = descriptionText;
        } else {
            descriptionLine = descriptionText.substring(0, 40);
            String spare = descriptionText.substring(40);
            if(spare.length() <= 40) {
                descriptionLine2 = spare;
            } else {
                descriptionLine2 = spare.substring(0, 40);
                String spare2 = spare.substring(40);
                if(spare2.length() > 40)
                    descriptionLine3 = spare2.substring(0, 37) + "...";
                else
                    descriptionLine3 = spare2;
            }
        }

        String line1 = String.format("\t| %-14s | %-20s | %-40s | cantidad: %-4s | %-6.2f kg P.U | %-9.2f kg Totales |",
            this.id,
            this.name,
            descriptionLine,
            this.amount,
            this.weightPerUnit,
            this.getTotalWeight());

        if(descriptionLine2.isEmpty())
            return line1;

        String line2 = String.format("\t| %-14s | %-20s | %-40s | cantidad: %-4s | %-13s | %-20s |",
            "",
            "",
            descriptionLine2,
            "",
            "",
            "");

        if(descriptionLine3.isEmpty())
            return line1 + "\n" + line2;

        String line3 = String.format("\t| %-14s | %-20s | %-40s | cantidad: %-4s | %-13s | %-20s |",
            "",
            "",
            descriptionLine3,
            "",
            "",
            "");
        return line1 + "\n" + line2 + "\n" + line3;
    }
}
