package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.branch.Branch;
import model.location.Address;
import model.store.Product;
import model.store.Warehouse;
import model.secret.Especia;
import model.secret.Log;
import model.vehicle.SUV;
import model.vehicle.Sprinter;
import model.vehicle.Truck;
import model.vehicle.Vehicle;

public class FileReader {
    private static final Path DATA_DIRECTORY = Path.of("src", "persistence");

    private static Map<Integer, Address> readAddresses() throws IOException {
        List<String> lines = Files.readAllLines(DATA_DIRECTORY.resolve("addresses.csv"), StandardCharsets.UTF_8);
        Map<Integer, Address> addresses = new HashMap<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);

            int id = Integer.parseInt(fields[0].trim());
            String street = fields[1].trim();
            int number = Integer.parseInt(fields[2].trim());
            String suburb = fields[3].trim();
            String zipCode = fields[4].trim();
            String city = fields[5].trim();
            String phoneNumber = fields[6].trim();

            Address address = new Address(street, number, suburb, zipCode, city, phoneNumber);
            addresses.put(id, address);
        }
        return addresses;
    }

    public static List<Branch> readBranches() throws IOException {
        Map<Integer, Address> addresses = readAddresses();
        List<String> lines = Files.readAllLines(DATA_DIRECTORY.resolve("branches.csv"), StandardCharsets.UTF_8);
        List<Branch> branches = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);

            int addressId = Integer.parseInt(fields[0].trim());
            int employeeCount = Integer.parseInt(fields[1].trim());
            double surface = Double.parseDouble(fields[2].trim());
            double previousMonthIncome = Double.parseDouble(fields[3].trim());
            boolean active = Boolean.parseBoolean(fields[4].trim());

            Address address = addresses.get(addressId);
            Branch branch = new Branch(address, employeeCount, surface, previousMonthIncome);
            branch.setActive(active);
            branches.add(branch);
        }
        return branches;
    }

    public static List<Warehouse> readWarehouses() throws IOException {
        List<String> warehouseLines = Files.readAllLines(DATA_DIRECTORY.resolve("warehouses.csv"), StandardCharsets.UTF_8);
        List<Warehouse> warehouses = new ArrayList<>();
        Map<String, Warehouse> warehouseById = new LinkedHashMap<>();

        for (int i = 1; i < warehouseLines.size(); i++) {
            String[] fields = warehouseLines.get(i).split(",", -1);

            String id = fields[0].trim();
            String street = fields[1].trim();
            int number = Integer.parseInt(fields[2].trim());
            String suburb = fields[3].trim();
            String zipCode = fields[4].trim();
            String city = fields[5].trim();
            String phoneNumber = fields[6].trim();

            Address address = new Address(street, number, suburb, zipCode, city, phoneNumber);
            Warehouse warehouse = new Warehouse(address);
            warehouses.add(warehouse);
            warehouseById.put(id, warehouse);
        }

        List<String> productLines = Files.readAllLines(DATA_DIRECTORY.resolve("products.csv"), StandardCharsets.UTF_8);
        Map<String, Product> productsById = new HashMap<>();

        for (int i = 1; i < productLines.size(); i++) {
            String[] fields = productLines.get(i).split(",", -1);

            String id = fields[0].trim();
            String name = fields[1].trim();
            String description = fields[2].trim();
            double weightPerUnit = Double.parseDouble(fields[3].trim());

            Product product = new Product(name, description, 0, weightPerUnit);
            productsById.put(id, product);
        }

        List<String> inventoryLines = Files.readAllLines(DATA_DIRECTORY.resolve("inventory.csv"), StandardCharsets.UTF_8);

        for (int i = 1; i < inventoryLines.size(); i++) {
            String[] fields = inventoryLines.get(i).split(",", -1);

            String warehouseId = fields[0].trim();
            String productId = fields[1].trim();
            int quantity = Integer.parseInt(fields[2].trim());

            Warehouse warehouse = warehouseById.get(warehouseId);
            Product productData = productsById.get(productId);
            Product product = new Product(productData.getName(), productData.getDescription(), quantity, productData.getWeightPerUnit());
            warehouse.addProduct(product);
        }
        return warehouses;
    }

    public static List<Vehicle> readVehicles() throws IOException {
        List<String> lines = Files.readAllLines(DATA_DIRECTORY.resolve("vehicles.csv"), StandardCharsets.UTF_8);
        List<Vehicle> vehicles = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);

            String type = fields[0].trim();
            String id = fields[1].trim();
            String model = fields[2].trim();
            boolean available = Boolean.parseBoolean(fields[3].trim());
            int maintenanceCost = Integer.parseInt(fields[4].trim());

            Vehicle vehicle;
            if (type.equals("SPRINTER")) {
                int seats = Integer.parseInt(fields[5].trim());
                int standingPassengers = Integer.parseInt(fields[6].trim());
                int vehicleCost = Integer.parseInt(fields[7].trim());
                vehicle = new Sprinter(model, standingPassengers, vehicleCost, seats);
            } else if (type.equals("SUV")) {
                int seats = Integer.parseInt(fields[5].trim());
                int vehicleCost = Integer.parseInt(fields[7].trim());
                int maxSpeed = Integer.parseInt(fields[8].trim());
                vehicle = new SUV(model, seats, maxSpeed, vehicleCost);
            } else {
                int maxLoad = Integer.parseInt(fields[9].trim());
                boolean canCross = Boolean.parseBoolean(fields[10].trim());
                vehicle = new Truck(model, canCross, maxLoad);
            }

            vehicle.setID(id);
            vehicle.setAvailableInStorage(available);
            vehicle.setYearlyCostOfMaintenance(maintenanceCost);
            vehicles.add(vehicle);
        }
        return vehicles;
    }

    public static Especia readEspecias() throws IOException {
        List<String> lines = Files.readAllLines(DATA_DIRECTORY.resolve("especias.csv"), StandardCharsets.UTF_8);
        String[] fields = lines.get(1).split(",", -1);

        double amount = Double.parseDouble(fields[0].trim());
        return new Especia(amount);
    }

    public static List<Log> readSales() throws IOException {
        List<String> lines = Files.readAllLines(DATA_DIRECTORY.resolve("sales.csv"), StandardCharsets.UTF_8);
        List<Log> sales = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);

            String date = fields[0].trim();
            float earnings = Float.parseFloat(fields[1].trim());

            sales.add(new Log(date, earnings));
        }
        return sales;
    }
}
