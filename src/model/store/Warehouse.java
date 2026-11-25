package model.store;

import java.util.ArrayList;
import model.location.Address;

public class Warehouse {
    private static int numOfWareHouses = 0;
    private String id;
    private Address address;
    private ArrayList<Product> products = new ArrayList<>();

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

    public void setAddress(Address address) {
        this.address = address;
    }

    public Product findProduct(String id) {
        for(Product i : this.products) {
            if(id.equals(i.getId()))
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

    public boolean removeFromProduct (String id, int amount) {
        Product target = findProduct(id);
        if(target != null) {
            if(target.withDrawAmount(amount)) {
                if(target.getAmount() == 0)
                    products.remove(target);
                return true;
            }
        }
        return false;
    }

    //Sobreescribir para eliminar todo
}