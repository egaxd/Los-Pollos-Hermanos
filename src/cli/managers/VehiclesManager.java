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
        if(vehiculosAlmacenados.isEmpty()){
            System.out.println("Aun no existe ningún vehículo almacenado");
            return;
        }
        System.out.print("Introduce el ID del vehículo a eliminar:");
        String id = scan.readString();
        Vehicle aux = buscarPorId(vehiculosAlmacenados, id.strip().toUpperCase());
        if(aux == null){
            System.out.println("No existe un vehículo con ese ID");
            return;
        }else{
            vehiculosAlmacenados.remove(aux);
            System.out.println("Vehículo eliminado con éxito");
        }
        return;
        
    }

    public static Vehicle buscarPorId(List<Vehicle> lista, String idBuscado) {
    int inicio = 0;
    int fin = lista.size() - 1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        Vehicle actual = lista.get(medio);
        int comparacion = actual.getID().compareTo(idBuscado);

        if (comparacion == 0) {
            return actual; 
        } else if (comparacion < 0) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }
    return null;
}

    public static void showAllVehicles(Reader scan, List <Vehicle> vehiculosAlmacenados){
        if(vehiculosAlmacenados.isEmpty()){
            System.out.println("Aun no existe ningún vehículo almacenado");
            return;
        }
        System.out.println("¿Que deseas mostrar?");
        System.out.println("1. Solo ID y modelo");
        System.out.println("2. Toda la información de cada vehículo");
        System.out.println("3. Cancelar");
        int op= scan.readInt();
        switch (op) {
            case 1->{
                for(Vehicle aux : vehiculosAlmacenados){
                aux.showVehicle();}
            }
            case 2->{
                for(Vehicle aux : vehiculosAlmacenados){
                aux.showDetailedVehicle();}
            }
            case 3->{}
            default->{
                System.out.println("Opción inválida, cancelando operación");
            }
        }
    }

    public static void editVehicleData(Reader scan, List <Vehicle> vehiculosAlmacenados){
        if(vehiculosAlmacenados.isEmpty()){
            System.out.println("Aun no existe ningún vehículo almacenado");
            return;
        }
        System.out.println("Introduce el ID del vehículo que deseas editar su información");
        String idAux= scan.readString();
        Vehicle vehiculo= buscarPorId(vehiculosAlmacenados, idAux.strip().toUpperCase());
        if(vehiculo==null){
            System.out.println("No se encontró un vehículo con ese ID");
            System.out.println("¿Deseas volver a intentarlo? (yes/no)");
            boolean tryAgain = scan.confirmationReader();
            if(tryAgain)editVehicleData(scan, vehiculosAlmacenados);
            return;
        }
        if (vehiculo instanceof Sprinter sprinter) {
            editSprinter(scan, sprinter);
        } else if (vehiculo instanceof SUV suv) {
            editSUV(scan, suv);
        } else if (vehiculo instanceof Truck truck) {
            editTruck(scan, truck);
        }
    }

    private static void editSprinter(Reader scan, Sprinter sprinter) {
    boolean editing = true;
    while (editing) {
        System.out.println("\n--- Editando Sprinter ---");
        sprinter.showDetailedVehicle();
        System.out.println("\n¿Qué campo deseas modificar?");
        System.out.println("1. Modelo");
        System.out.println("2. Disponibilidad en almacén");
        System.out.println("3. Cantidad de asientos");
        System.out.println("4. Personas que pueden viajar de pie");
        System.out.println("5. Costo del vehículo");
        System.out.println("6. Terminar edición");
        System.out.print("Seleccione una opción: ");

        int op = scan.readInt(1, 6);
        switch (op) {
            case 1 -> {
                System.out.print("Introduce el nuevo modelo: ");
                sprinter.setModelo(scan.readString());
            }
            case 2 -> {
                System.out.print("¿El vehículo está disponible en almacén? (yes/no): ");
                sprinter.setAviableInStorage(scan.confirmationReader());
            }
            case 3 -> {
                System.out.print("Introduce la nueva cantidad de asientos: ");
                sprinter.setAmoutOfSeats(scan.readInt(true));
                sprinter.calculateCostOfMaintenance();
            }
            case 4 -> {
                System.out.print("Introduce la nueva cantidad de personas de pie: ");
                sprinter.setPeopleCanTravelStandUp(scan.readInt(true));
                sprinter.calculateCostOfMaintenance();
            }
            case 5 -> {
                System.out.print("Introduce el nuevo costo del vehículo: ");
                sprinter.setCostOfTheVehicle(scan.readInt(true));
                sprinter.calculateCostOfMaintenance();
            }
            case 6 -> editing = false;
        }
    }
}

    private static void editSUV(Reader scan, SUV suv) {
        boolean editing = true;
        while (editing) {
            System.out.println("\n--- Editando SUV ---");
            suv.showDetailedVehicle();
            System.out.println("\n¿Qué campo deseas modificar?");
            System.out.println("1. Modelo");
            System.out.println("2. Disponibilidad en almacén");
            System.out.println("3. Cantidad de asientos");
            System.out.println("4. Costo del vehículo");
            System.out.println("5. Velocidad máxima");
            System.out.println("6. Terminar edición");
            System.out.print("Seleccione una opción: ");

            int op = scan.readInt(1, 6);
            switch (op) {
                case 1 -> {
                    System.out.print("Introduce el nuevo modelo: ");
                    suv.setModelo(scan.readString());
                }
                case 2 -> {
                    System.out.print("¿El vehículo está disponible en almacén? (yes/no): ");
                    suv.setAviableInStorage(scan.confirmationReader());
                }
                case 3 -> {
                    System.out.print("Introduce la nueva cantidad de asientos (1 a 4): ");
                    suv.setAmoutOfSeats(scan.readInt(1, 4));
                }
                case 4 -> {
                    System.out.print("Introduce el nuevo costo del vehículo: ");
                    suv.setCostOfTheVehicle(scan.readInt(true));
                    suv.calculateCostOfMaintenance();
                }
                case 5 -> {
                    System.out.print("Introduce la nueva velocidad máxima: ");
                    suv.setMaxSpeed(scan.readInt(true));
                    suv.calculateCostOfMaintenance();
                }
                case 6 -> editing = false;
            }
        }
    }

    private static void editTruck(Reader scan, Truck truck) {
        boolean editing = true;
        while (editing) {
            System.out.println("\n--- Editando Truck ---");
            truck.showDetailedVehicle();
            System.out.println("\n¿Qué campo deseas modificar?");
            System.out.println("1. Modelo");
            System.out.println("2. Disponibilidad en almacén");
            System.out.println("3. Carga máxima en kg");
            System.out.println("4. Permiso para cruzar a México");
            System.out.println("5. Terminar edición");
            System.out.print("Seleccione una opción: ");

            int op = scan.readInt(1, 5);
            switch (op) {
                case 1 -> {
                    System.out.print("Introduce el nuevo modelo: ");
                    truck.setModelo(scan.readString());
                }
                case 2 -> {
                    System.out.print("¿El vehículo está disponible en almacén? (yes/no): ");
                    truck.setAviableInStorage(scan.confirmationReader());
                }
                case 3 -> {
                    System.out.print("Introduce la nueva carga máxima (kg): ");
                    truck.setMaxLoad(scan.readInt(true));
                    truck.calculateCostOfMaintenance();
                }
                case 4 -> {
                    System.out.print("¿Cuenta con permisos para cruzar a México? (yes/no): ");
                    truck.setCanCrossToMexico(scan.confirmationReader());
                    truck.calculateCostOfMaintenance();
                }
                case 5 -> editing = false;
            }
        }
    }

    
}
