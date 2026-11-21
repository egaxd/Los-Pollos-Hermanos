package cli.managers;

import java.util.Comparator;
import java.util.List;

import model.vehicle.SUV;
import model.vehicle.Sprinter;
import model.vehicle.Truck;
import model.vehicle.Vehicle;
import util.Print;
import util.Reader;

public class VehiclesManager {
    public static void createNewVehicle(Reader scan, List <Vehicle> vehiculosAlmacenados){
        System.out.println("¿Qué tipo de vehículo desea crear?");
        Print.showVehiclesTypes(true);
        int op = scan.readInt();
        while(op<1 || 4<op){
            System.out.print("\tPor favor, seleccione una opción válida: ");
            op = scan.readInt();
        }
        
        switch (op) {
            case 1->{
                vehiculosAlmacenados.add(createNewSprinter(scan));
                vehiculosAlmacenados.sort(Comparator.comparing(Vehicle::getID));
            }
            case 2->{
                vehiculosAlmacenados.add(createNewSUV(scan));
                vehiculosAlmacenados.sort(Comparator.comparing(Vehicle::getID));
            }
            case 3->{
                vehiculosAlmacenados.add(createNewTruck(scan));
                vehiculosAlmacenados.sort(Comparator.comparing(Vehicle::getID));
            }
            case 4->{}
            default->{System.out.println("¿How did you get here?");}
                
        }
    }

    private static Vehicle createNewSprinter(Reader scan){
        System.out.print("Introduce el modelo del vehículo:");
        String name = scan.readString();
        System.out.print("Introduce la cantidad de asientos: ");
        int asientos = scan.readInt(true);
        System.out.print("Introduce la cantidad de personas que pueden viajar de pie: ");
        int parados = scan.readInt(true);
        System.out.print("Introduce el costo del vehículo: ");
        int costo = scan.readInt(true);
        Sprinter nuevo = new Sprinter(name, parados, costo, asientos);
        return nuevo;
    }
    private static Vehicle createNewSUV(Reader scan){
        System.out.print("Introduce el modelo del vehículo:");
        String name = scan.readString();
        System.out.print("Introduce la cantidad de asientos: ");
        int asientos = scan.readInt(1,4);
        System.out.print("Introduce el costo del vehículo: ");
        int costo = scan.readInt(true);
        System.out.print("Introduce la velocidad máxima: ");
        int maxSpeed = scan.readInt(true);
        SUV nuevo = new SUV(name, asientos, maxSpeed, costo);
        return nuevo;
    }
    private static Vehicle createNewTruck(Reader scan){
        System.out.print("Introduce el modelo del vehículo:");
        String name = scan.readString();
        System.out.print("Introduce la cantidad máxima de mercancia que puede transportar (kg): ");
        int carga = scan.readInt(true);
        System.out.print("Introduce si cuenta con permisos para cruzar a México (yes/no): ");
        boolean permisos = scan.confirmationReader();
        Truck nuevo = new Truck(name, permisos, carga);
        return nuevo;
    }

    public static void deleteVehicle(Reader scan, List <Vehicle> vehiculosAlmacenados){
        
    }

    public static void showAllVehicles(Reader scan, List <Vehicle> vehiculosAlmacenados){
        for(Vehicle aux : vehiculosAlmacenados){
            aux.showVehicle();
        }
    }

    public static void editVehicleData(Reader scan, List <Vehicle> vehiculosAlmacenados){

    }

    
}
