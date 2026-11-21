package cli;

import java.util.List;

import cli.managers.VehiclesManager;
import model.vehicle.Vehicle;
import util.*;

public class VehiclesMenu {
    public static Reader scan = new Reader();

    public static void run(List <Vehicle> vehiculosAlmacenados) {
        boolean repeat= true;
        while (repeat) {
            Print.vehiculesMenu();
            int op = scan.readInt();
             while (op < 1 || 5 < op) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                op = scan.readInt();
            }
            switch(op){
                case 1 ->{VehiclesManager.createNewVehicle(scan, vehiculosAlmacenados);}
                case 2 ->{VehiclesManager.deleteVehicle(scan, vehiculosAlmacenados);}
                case 3 ->{VehiclesManager.showAllVehicles(scan, vehiculosAlmacenados);}
                case 4 ->{VehiclesManager.editVehicleData(scan, vehiculosAlmacenados);}
                case 5 ->{repeat= false;}
            }

           
        }
        
    }
}
