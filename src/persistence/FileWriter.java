package persistence;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.branch.Branch;
import model.location.Address;
import model.secret.Especia;
import model.secret.Log;
import model.store.Product;
import model.store.Warehouse;
import model.vehicle.SUV;
import model.vehicle.Sprinter;
import model.vehicle.Truck;
import model.vehicle.Vehicle;

public class FileWriter {
    private static final Path DATA_DIRECTORY = Path.of("src", "persistence");

    private static List<String> row(Object... values) {
        List<String> result = new ArrayList<>(values.length);
        for (Object value : values) result.add(value == null ? "" : value.toString());
        return result;
    }

    public static void writeAddresses(List<Branch> branches) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("address_id", "street", "number", "suburb", "zip_code", "city", "phone_number", "active"));
        for (int i = 0; i < branches.size(); i++) {
            Address address = branches.get(i).getAddress();
            rows.add(row(i + 1, address.getStreet(), address.getNumber(), address.getSuburb(),
                address.getZipCode(), address.getCity(), address.getPhoneNumber(), address.isActive()));
        }
        Csv.write(DATA_DIRECTORY.resolve("addresses.csv"), rows);
    }

    public static void writeBranches(List<Branch> branches) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("address_id", "employee_count", "surface_m2", "previous_month_income", "active"));
        for (int i = 0; i < branches.size(); i++) {
            Branch branch = branches.get(i);
            rows.add(row(i + 1, branch.getEmployeeCount(), branch.getSurface(),
                branch.getPreviousMonthIncome(), branch.isActive()));
        }
        Csv.write(DATA_DIRECTORY.resolve("branches.csv"), rows);
    }

    public static void writeWarehouses(List<Warehouse> warehouses) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("warehouse_id", "street", "number", "suburb", "zip_code", "city",
            "phone_number", "active", "address_active"));
        for (Warehouse warehouse : warehouses) {
            Address address = warehouse.getAddress();
            rows.add(row(warehouse.getId(), address.getStreet(), address.getNumber(), address.getSuburb(),
                address.getZipCode(), address.getCity(), address.getPhoneNumber(),
                warehouse.isActive(), address.isActive()));
        }
        Csv.write(DATA_DIRECTORY.resolve("warehouses.csv"), rows);
    }

    public static void writeProducts(List<Warehouse> warehouses) throws IOException {
        Map<String, Product> products = new LinkedHashMap<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) products.putIfAbsent(product.getId(), product);
        }

        List<List<String>> rows = new ArrayList<>();
        rows.add(row("product_id", "name", "description", "weight_per_unit"));
        for (Product product : products.values()) {
            rows.add(row(product.getId(), product.getName(), product.getDescription(), product.getWeightPerUnit()));
        }
        Csv.write(DATA_DIRECTORY.resolve("products.csv"), rows);
    }

    public static void writeInventory(List<Warehouse> warehouses) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("warehouse_id", "product_id", "quantity", "active", "weight_per_unit"));
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                rows.add(row(warehouse.getId(), product.getId(), product.getAmount(),
                    product.isActive(), product.getWeightPerUnit()));
            }
        }
        Csv.write(DATA_DIRECTORY.resolve("inventory.csv"), rows);
    }

    public static void writeVehicles(List<Vehicle> vehicles) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("type", "id", "model", "available", "maintenance_cost", "seats",
            "standing_passengers", "vehicle_cost", "max_speed", "max_load", "can_cross_mexico", "active"));

        for (Vehicle vehicle : vehicles) {
            String type;
            String seats = "";
            String standingPassengers = "";
            String vehicleCost = "";
            String maxSpeed = "";
            String maxLoad = "";
            String canCross = "";

            if (vehicle instanceof Sprinter sprinter) {
                type = "SPRINTER";
                seats = String.valueOf(sprinter.getAmountOfSeats());
                standingPassengers = String.valueOf(sprinter.getPeopleCanTravelStandUp());
                vehicleCost = String.valueOf(sprinter.getCostOfTheVehicle());
            } else if (vehicle instanceof SUV suv) {
                type = "SUV";
                seats = String.valueOf(suv.getAmountOfSeats());
                vehicleCost = String.valueOf(suv.getCostOfTheVehicle());
                maxSpeed = String.valueOf(suv.getMaxSpeed());
            } else {
                Truck truck = (Truck) vehicle;
                type = "TRUCK";
                maxLoad = String.valueOf(truck.getMaxLoad());
                canCross = String.valueOf(truck.getCanCrossToMexico());
            }

            rows.add(row(type, vehicle.getID(), vehicle.getModelo(), vehicle.isAvailableInStorage(),
                vehicle.getYearlyCostOfMaintenance(), seats, standingPassengers, vehicleCost,
                maxSpeed, maxLoad, canCross, vehicle.isActive()));
        }
        Csv.write(DATA_DIRECTORY.resolve("vehicles.csv"), rows);
    }

    public static void writeEspecias(Especia especias) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("amount_kg", "active"));
        rows.add(row(especias.getAmount(), especias.isActive()));
        Csv.write(DATA_DIRECTORY.resolve("especias.csv"), rows);
    }

    public static void writeSales(List<Log> sales) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        rows.add(row("date", "earnings", "active"));
        for (Log sale : sales) rows.add(row(sale.getDay(), sale.getEarnings(), sale.isActive()));
        Csv.write(DATA_DIRECTORY.resolve("sales.csv"), rows);
    }
}
