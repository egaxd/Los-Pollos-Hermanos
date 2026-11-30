package persistence;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
        List<List<String>> lines = Csv.read(DATA_DIRECTORY.resolve("addresses.csv"));
        Map<Integer, Address> addresses = new HashMap<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).toArray(String[]::new);

            int id = Integer.parseInt(fields[0].trim());
            String street = fields[1].trim();
            int number = Integer.parseInt(fields[2].trim());
            String suburb = fields[3].trim();
            String zipCode = fields[4].trim();
            String city = fields[5].trim();
            String phoneNumber = fields[6].trim();

            Address address = new Address(street, number, suburb, zipCode, city, phoneNumber);
            if (fields.length > 7) address.setActive(Boolean.parseBoolean(fields[7].trim()));
            addresses.put(id, address);
        }
        return addresses;
    }

    public static List<Branch> readBranches() throws IOException {
        Map<Integer, Address> addresses = readAddresses();
        List<List<String>> lines = Csv.read(DATA_DIRECTORY.resolve("branches.csv"));
        List<Branch> branches = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).toArray(String[]::new);

            int addressId = Integer.parseInt(fields[0].trim());
            int employeeCount = Integer.parseInt(fields[1].trim());
            double surface = Double.parseDouble(fields[2].trim());
            double previousMonthIncome = Double.parseDouble(fields[3].trim());
            boolean active = Boolean.parseBoolean(fields[4].trim());

            Address address = addresses.get(addressId);
            if (address == null) {
                System.err.printf("No se cargó branches.csv, fila %d: no existe la dirección %d.%n", i + 1, addressId);
                continue;
            }
            Branch branch = new Branch(address, employeeCount, surface, previousMonthIncome);
            branch.setActive(active);
            branches.add(branch);
        }
        return branches;
    }

    public static List<Warehouse> readWarehouses() throws IOException {
        List<List<String>> warehouseLines = Csv.read(DATA_DIRECTORY.resolve("warehouses.csv"));
        List<Warehouse> warehouses = new ArrayList<>();
        Map<String, Warehouse> warehouseById = new LinkedHashMap<>();

        for (int i = 1; i < warehouseLines.size(); i++) {
            String[] fields = warehouseLines.get(i).toArray(String[]::new);

            String id = fields[0].trim();
            String street = fields[1].trim();
            int number = Integer.parseInt(fields[2].trim());
            String suburb = fields[3].trim();
            String zipCode = fields[4].trim();
            String city = fields[5].trim();
            String phoneNumber = fields[6].trim();

            Address address = new Address(street, number, suburb, zipCode, city, phoneNumber);
            Warehouse warehouse = new Warehouse(address, id);
            if (fields.length > 7) warehouse.setActive(Boolean.parseBoolean(fields[7].trim()));
            if (fields.length > 8) address.setActive(Boolean.parseBoolean(fields[8].trim()));
            warehouses.add(warehouse);
            warehouseById.put(id, warehouse);
        }

        List<List<String>> productLines = Csv.read(DATA_DIRECTORY.resolve("products.csv"));
        Map<String, Product> productsById = new HashMap<>();

        for (int i = 1; i < productLines.size(); i++) {
            String[] fields = productLines.get(i).toArray(String[]::new);

            String id = fields[0].trim();
            String name = fields[1].trim();
            String description = fields[2].trim();
            double weightPerUnit = Double.parseDouble(fields[3].trim());

            Product product = new Product(name, description, 0, weightPerUnit);
            productsById.put(id, product);
        }

        List<List<String>> inventoryLines = Csv.read(DATA_DIRECTORY.resolve("inventory.csv"));

        for (int i = 1; i < inventoryLines.size(); i++) {
            String[] fields = inventoryLines.get(i).toArray(String[]::new);

            String warehouseId = fields[0].trim();
            String productId = fields[1].trim();
            int quantity = Integer.parseInt(fields[2].trim());

            Warehouse warehouse = warehouseById.get(warehouseId);
            Product productData = productsById.get(productId);
            if (warehouse == null || productData == null) {
                if (warehouse == null) {
                    System.err.printf("Se omitió inventory.csv, fila %d: no existe el almacén %s.%n", i + 1, warehouseId);
                }
                if (productData == null) {
                    System.err.printf("Se omitió inventory.csv, fila %d: no existe el producto %s.%n", i + 1, productId);
                }
                continue;
            }
            double weightPerUnit = fields.length > 4 && !fields[4].isBlank()
                ? Double.parseDouble(fields[4].trim())
                : productData.getWeightPerUnit();
            Product product = new Product(productData.getName(), productData.getDescription(), quantity, weightPerUnit);
            if (fields.length > 3) product.setActive(Boolean.parseBoolean(fields[3].trim()));
            warehouse.addProduct(product);
        }
        return warehouses;
    }

    public static List<Vehicle> readVehicles() throws IOException {
        List<List<String>> lines = Csv.read(DATA_DIRECTORY.resolve("vehicles.csv"));
        List<Vehicle> vehicles = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).toArray(String[]::new);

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
                if (seats < 1 || seats > 4) {
                    System.err.printf("Se omitió vehicles.csv, fila %d: un SUV debe tener entre 1 y 4 asientos.%n", i + 1);
                    continue;
                }
                int vehicleCost = Integer.parseInt(fields[7].trim());
                int maxSpeed = Integer.parseInt(fields[8].trim());
                vehicle = new SUV(model, seats, maxSpeed, vehicleCost);
            } else {
                int maxLoad = Integer.parseInt(fields[9].trim());
                boolean canCross = Boolean.parseBoolean(fields[10].trim());
                vehicle = new Truck(model, canCross, maxLoad);
            }

            vehicle.setID(id);
            int generatedNumber = numericIdSuffix(id);
            if (vehicle instanceof Sprinter) Sprinter.restoreVehiclesCreated(generatedNumber);
            else if (vehicle instanceof SUV) SUV.restoreVehiclesCreated(generatedNumber);
            else if (vehicle instanceof Truck) Truck.restoreVehiclesCreated(generatedNumber);
            if (fields.length > 11) vehicle.setActive(Boolean.parseBoolean(fields[11].trim()));
            vehicle.setAvailableInStorage(available);
            vehicle.setYearlyCostOfMaintenance(maintenanceCost);
            vehicles.add(vehicle);
        }
        vehicles.sort(Comparator.comparing(Vehicle::getID));
        return vehicles;
    }

    private static int numericIdSuffix(String id) {
        int separator = id.lastIndexOf('-');
        if (separator < 0 || separator == id.length() - 1) return 0;
        try {
            return Integer.parseInt(id.substring(separator + 1));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    public static Especia readEspecias() throws IOException {
        List<List<String>> lines = Csv.read(DATA_DIRECTORY.resolve("especias.csv"));
        if (lines.size() < 2 || lines.get(1).isEmpty() || lines.get(1).get(0).isBlank()) {
            System.err.println("especias.csv no contiene una cantidad; se inicializa el inventario en 0 kg.");
            return new Especia(0);
        }
        String[] fields = lines.get(1).toArray(String[]::new);

        double amount;
        try {
            amount = Double.parseDouble(fields[0].trim());
        } catch (NumberFormatException exception) {
            System.err.println("La cantidad de especias en especias.csv no es válida; se inicializa en 0 kg.");
            return new Especia(0);
        }
        Especia especias = new Especia(amount);
        if (fields.length > 1) especias.setActive(Boolean.parseBoolean(fields[1].trim()));
        return especias;
    }

    public static List<Log> readSales() throws IOException {
        List<List<String>> lines = Csv.read(DATA_DIRECTORY.resolve("sales.csv"));
        List<Log> sales = new ArrayList<>();
        Set<String> activeDates = new HashSet<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).toArray(String[]::new);

            String date = fields[0].trim();
            float earnings = Float.parseFloat(fields[1].trim());

            Log sale = new Log(date, earnings);
            if (fields.length > 2) sale.setActive(Boolean.parseBoolean(fields[2].trim()));
            if (sale.isActive() && !activeDates.add(date)) {
                sale.setActive(false);
                System.err.printf("La venta de sales.csv, fila %d, repite una fecha activa; se conserva inactiva.%n", i + 1);
            }
            sales.add(sale);
        }
        sales.sort(Comparator.comparing(Log::getDay));
        return sales;
    }
}
