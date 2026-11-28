package cli;

import java.util.ArrayList;
import java.util.List;

import model.vehicle.Vehicle;
import model.secret.Especia;
import model.secret.Log;
import model.store.Warehouse;
import util.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {

        boolean repeat = true;
       
        List <Vehicle> vehiculosAlmacenados = new ArrayList<>(); // necesario para el funcionamiento de Vehiculos
        List <Warehouse> almacenes = new ArrayList<>();
        List <Log> secretLogs = new ArrayList<>();
        Especia especias = new Especia(0);
        
        do{
            String option;;
            Print.welcome();
            Print.mainMenu();
            option = scan.readString();
            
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
                case ("FR1NG") -> {SecretMenu.run(secretLogs, especias);}
                case "1" -> {VehiclesMenu.run(vehiculosAlmacenados);}
                case "2" -> {StoresMenu.run(almacenes);}
                case "3" -> {BranchesMenu.run();}
                case "4" -> {repeat = false;
                    System.out.println("HASTA LUEGO");
                }
            }
        }while(repeat);
        
    }
}