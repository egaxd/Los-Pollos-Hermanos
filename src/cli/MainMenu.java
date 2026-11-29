package cli;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import model.vehicle.Vehicle;
import model.secret.Especia;
import model.secret.Log;
import model.store.Warehouse;
import model.branch.Branch;
import persistence.FileReader;
import persistence.FileWriter;
import util.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {

        boolean repeat = true;
       
        List <Vehicle> vehiculosAlmacenados = new ArrayList<>();
        List <Warehouse> almacenes = new ArrayList<>();
        List <Branch> sucursales = new ArrayList<>();
        List <Log> secretLogs = new ArrayList<>();
        Especia especias = new Especia(0);

        try {
            vehiculosAlmacenados = FileReader.readVehicles();
            almacenes = FileReader.readWarehouses();
            sucursales = FileReader.readBranches();
            secretLogs = FileReader.readSales();
            especias = FileReader.readEspecias();
        } catch (IOException exception) {
            System.out.println("\tNo se pudieron cargar todos los datos: " + exception.getMessage());
        }
        
        do {
            Print.welcome();
            Print.mainMenu();
            String option = scan.readString();
            
            if(!option.equals("FR1NG")) {
                int intOption = Integer.parseInt(option);

                while(intOption < 1 || 4 < intOption) {
                    System.out.print("\tPor favor, seleccione una opción válida: ");
                    option = scan.readString();

                    if(option.equals("FR1NG")) 
                        break;

                    intOption = Integer.parseInt(option);
                }
            }

            switch (option) {
                case ("FR1NG") -> { SecretMenu.run(secretLogs, especias); }
                case "1" -> { VehiclesMenu.run(vehiculosAlmacenados); }
                case "2" -> { StoresMenu.run(almacenes); }
                case "3" -> { BranchesMenu.run(sucursales); }
                case "4" -> {
                    try {
                        FileWriter.writeVehicles(vehiculosAlmacenados);
                        FileWriter.writeWarehouses(almacenes);
                        FileWriter.writeProducts(almacenes);
                        FileWriter.writeInventory(almacenes);
                        FileWriter.writeAdresses(sucursales);
                        FileWriter.writeBranches(sucursales);
                        FileWriter.writeEspecias(especias);
                        FileWriter.writeSales(secretLogs);
                    } catch (IOException exception) {
                        System.out.println("\tNo se pudieron guardar todos los datos: " + exception.getMessage());
                    }
                    repeat = false;
                    Print.exit();
                }
            }
        } while(repeat);
        
    }
}
