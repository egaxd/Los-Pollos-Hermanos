package model.store;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.location.Address;

public class Warehouse {
    private static int numOfWareHouses = 0;
    private final String id;
    private Address address;
    private final ArrayList<Product> products = new ArrayList<>();

    public Warehouse(Address address) {
        numOfWareHouses ++;
        this.address = address;
        this.id = generarID();
    }

    private String generarID() {
        String auxID = String.format("%02d", numOfWareHouses);
        return ("ALMACEN-" + auxID);
    }

    public String getId() {
        return id;
    }

    public Address getAddress() {
        return address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Product findProduct(String id) {
        for(Product i : this.products) {
            if(id.equalsIgnoreCase(i.getId().trim()))
                return i;
        }
        return null;
    }

    public void addProduct(Product product) {
        Product target = findProduct(product.getId());
        if(target != null) {
            target.addAmount(product.getAmount());
        } else {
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
            if(target.withDrawAmount(amount)) {
                return true;
            }
        }
        return false;
    }

    public boolean removeAllProduct(String id) {
        Product target = findProduct(id);
        if(target != null) {
            products.remove(target);
            return true;
        }
        return false;
    }

    public void showProducts() {
        if(products.isEmpty()) {
            System.out.println("\tEl almacen se encuentra vacio");
            return;
        }

        products.sort(
            Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER).thenComparing(Product::getId)
        );

        for(Product i : products) {
            System.out.println(i);
        }
    }

    public void showAddress() {
        address.showAddress();
    }

    public void showWarehouse() {
        System.out.println("\tID : "+id);
        address.showAddress();
        System.out.println("\n\tP R O D U C T O S :");
        showProducts();
    }

    public List<Product> findByName(String name) {
        List<Product> coincidences = new ArrayList<>();
        if (name == null) {
            return coincidences;
        }

        String cleanName = name.trim();
        for (Product i : products) {
            if (i.getName() != null && i.getName().trim().equalsIgnoreCase(cleanName)) {
                coincidences.add(i);
            }
        }
        return coincidences;
    }

    public boolean isEmpty() {
        return products.isEmpty() ? true : false;
    }
}
