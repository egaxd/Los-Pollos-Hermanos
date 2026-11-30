package model.store;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.location.Address;

public class Warehouse {
    private static int numOfWareHouses = 0;
    private final String id;
    private Address address;
    private boolean active;
    private final ArrayList<Product> products = new ArrayList<>();

    public Warehouse(Address address) {
        this(address, null);
    }

    public Warehouse(Address address, String restoredId) {
        this.address = address;
        this.active = true;
        if (restoredId == null || restoredId.isBlank()) {
            numOfWareHouses++;
            this.id = generarID();
        } else {
            this.id = restoredId;
            int restoredNumber = warehouseNumber(restoredId);
            numOfWareHouses = Math.max(numOfWareHouses, restoredNumber);
        }
    }

    private static int warehouseNumber(String id) {
        int separator = id.lastIndexOf('-');
        if (separator < 0 || separator == id.length() - 1) return 0;
        try {
            return Integer.parseInt(id.substring(separator + 1));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    private String generarID() {
        String auxID = String.format("%02d", numOfWareHouses);
        return ("ALMACEN-" + auxID);
    }

    public String getId() { return id; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public List<Product> getProducts() { return products; }

    public Product findProduct(String id) {
        for(Product i : this.products) {
            if(i.isActive() && id != null && id.trim().equalsIgnoreCase(i.getId().trim()))
                return i;
        }
        return null;
    }

    public void addProduct(Product product) {
        Product target = findProduct(product.getId());
        if(target != null) {
            target.addAmount(product.getAmount());
        } else {
            for (Product existing : products) {
                if (existing.getId().equals(product.getId()) && !existing.isActive()) {
                    existing.setActive(true);
                    existing.setAmount(product.getAmount());
                    existing.setWeightPerUnit(product.getWeightPerUnit());
                    return;
                }
            }
            products.add(product);
        }
    }

    public void addProduct(String id, int amount) {
        Product target = findProduct(id);
        if(target != null) {
            target.addAmount(amount);
        }
    }

    public boolean removeFromProduct (String id, int amount) {
        Product target = findProduct(id);
        if(target != null) {
            return target.withDrawAmount(amount);
        }
        return false;
    }

    public void removeAllProduct(String id) {
        Product target = findProduct(id);
        if(target != null) {
            target.setActive(false);
        }
    }

    public void showProducts() {
        if(isEmpty()) {
            System.out.print("\tEl almacén se encuentra vacío\n");
            return;
        }

        products.sort(
            Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER).thenComparing(Product::getId)
        );

        for(Product i : products) {
            if (i.isActive()) System.out.println(i);
        }
    }

    public void showAddress() { address.showAddress(); }

    public void showWarehouse() {
        System.out.printf("\tID: %s\n", id);
        address.showAddress();
        System.out.print("\n\tP R O D U C T O S :\n");
        showProducts();
    }

    public List<Product> findByName(String name) {
        List<Product> coincidences = new ArrayList<>();
        if (name == null) {
            return coincidences;
        }

        String cleanName = name.trim();
        for (Product i : products) {
            if (i.isActive() && i.getName() != null && i.getName().trim().equalsIgnoreCase(cleanName)) {
                coincidences.add(i);
            }
        }
        return coincidences;
    }

    public boolean isEmpty() { return products.stream().noneMatch(Product::isActive); }
}
