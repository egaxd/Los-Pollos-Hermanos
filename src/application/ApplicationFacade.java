package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.branch.Branch;
import model.secret.Especia;
import model.secret.Log;
import model.store.Warehouse;
import model.vehicle.Vehicle;
import persistence.FileReader;
import persistence.FileWriter;

public class ApplicationFacade {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Warehouse> warehouses = new ArrayList<>();
    private List<Branch> branches = new ArrayList<>();
    private List<Log> secretLogs = new ArrayList<>();
    private Especia especias = new Especia(0);
    private boolean secretDataLoaded;

    public void loadApplicationData() throws IOException {
        vehicles = FileReader.readVehicles();
        warehouses = FileReader.readWarehouses();
        branches = FileReader.readBranches();
    }

    public void loadSecretData() throws IOException {
        if (secretDataLoaded) {
            return;
        }

        Especia loadedEspecias = FileReader.readEspecias();
        List<Log> loadedSecretLogs = FileReader.readSales();
        especias = loadedEspecias;
        secretLogs = loadedSecretLogs;
        secretDataLoaded = true;
    }

    public void saveApplicationData() throws IOException {
        FileWriter.writeVehicles(vehicles);
        FileWriter.writeWarehouses(warehouses);
        FileWriter.writeProducts(warehouses);
        FileWriter.writeInventory(warehouses);
        FileWriter.writeAddresses(branches);
        FileWriter.writeBranches(branches);
    }

    public void saveSecretData() throws IOException {
        if (!secretDataLoaded) {
            return;
        }
        FileWriter.writeEspecias(especias);
        FileWriter.writeSales(secretLogs);
    }

    public List<Vehicle> getVehicles() { return vehicles; }

    public List<Warehouse> getWarehouses() { return warehouses; }

    public List<Branch> getBranches() { return branches; }

    public List<Log> getSecretLogs() { return secretLogs; }

    public Especia getEspecias() { return especias; }

    public boolean isSecretDataLoaded() { return secretDataLoaded; }
}
