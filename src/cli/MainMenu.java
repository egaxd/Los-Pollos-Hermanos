package cli;

import java.util.ArrayList;
import java.util.List;

import model.vehicle.Vehicle;
import model.secret.Log;
import util.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {

        boolean repeat = true;
       
        List <Vehicle> vehiculosAlmacenados = new ArrayList<>(); // necesario para el funcionamiento de Vehiculos
        List <Log> secretLogs = new ArrayList<>();
        
        do{
            int option;
            Print.welcome();
            Print.mainMenu();
            option = scan.readInt();

            while (option < 1 || 4 < option) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {VehiclesMenu.run(vehiculosAlmacenados);}
                case 2 -> {StoresMenu.run();}
                case 3 -> {BranchesMenu.run();}
                case 4 -> {repeat = false;
                    System.out.println("HASTA LUEGO");
                } // RECORDAR ENVIAR secretLogs al llamar al menú secreto
            }
        }while(repeat);
        
    }
}