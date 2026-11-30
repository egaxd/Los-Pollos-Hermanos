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

    private static void header(String title) {
        System.out.print("\n\t" + title + "\n");
        System.out.print("\t------------------------------------------\n");
    }

    public static void createNewVehicle(Reader scan, List <Vehicle> vehiculosAlmacenados){
        header("ADD VEHICLE");
        System.out.print("\t¿Qué tipo de vehículo desea crear?\n");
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
            default->{System.out.print("\t¿How did you get here?\n");}
                
        }
    }

    private static Vehicle createNewSprinter(Reader scan) {
        System.out.print("\tIntroduce el modelo del vehículo: ");
        String name = scan.readString();
        System.out.print("\tIntroduce la cantidad de asientos: ");
        int asientos = scan.readInt(true);
        System.out.print("\tIntroduce la cantidad de personas que pueden viajar de pie: ");
        int parados = scan.readInt(true);
        System.out.print("\tIntroduce el costo del vehículo: ");
        int costo = scan.readInt(true);

        return new Sprinter(name, parados, costo, asientos);
    }

    private static Vehicle createNewSUV(Reader scan) {
        System.out.print("\tIntroduce el modelo del vehículo: ");
        String name = scan.readString();
        System.out.print("\tIntroduce la cantidad de asientos: ");
        int asientos = scan.readInt(1,4);
        System.out.print("\tIntroduce el costo del vehículo: ");
        int costo = scan.readInt(true);
        System.out.print("\tIntroduce la velocidad máxima: ");
        int maxSpeed = scan.readInt(true);

        return new SUV(name, asientos, maxSpeed, costo);
    }
    private static Vehicle createNewTruck(Reader scan) {
        System.out.print("\tIntroduce el modelo del vehículo: ");
        String name = scan.readString();
        System.out.print("\tIntroduce la cantidad máxima de mercancía que puede transportar (kg): ");
        int carga = scan.readInt(true);
        System.out.print("\tIntroduce si cuenta con permisos para cruzar a México (yes/no): ");
        boolean permisos = scan.confirmationReader();

        return new Truck(name, permisos, carga);
    }

    public static void deleteVehicle(Reader scan, List <Vehicle> vehiculosAlmacenados) {
        header("DELETE VEHICLE");
        if(vehiculosAlmacenados.stream().noneMatch(Vehicle::isActive)) {
            System.out.print("\tAun no existe ningún vehículo almacenado\n");
            return;
        }
        System.out.print("\tIntroduce el ID del vehículo a eliminar: ");
        String id = scan.readString();
        Vehicle aux = buscarPorId(vehiculosAlmacenados, id.strip().toUpperCase());
        if(aux == null){
            System.out.print("\tNo existe un vehículo con ese ID\n");
        } else {
            aux.setActive(false);
            System.out.print("\tVehículo desactivado con éxito\n");
        }
    }

    public static Vehicle buscarPorId(List<Vehicle> lista, String idBuscado) {
    int inicio = 0;
    int fin = lista.size() - 1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        Vehicle actual = lista.get(medio);
        int comparacion = actual.getID().compareTo(idBuscado);

        if (comparacion == 0) {
            return actual.isActive() ? actual : null;
        } else if (comparacion < 0) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }
    return null;
}

    public static void showAllVehicles(Reader scan, List <Vehicle> vehiculosAlmacenados) {
        header("SHOW VEHICLES");
        if(vehiculosAlmacenados.stream().noneMatch(Vehicle::isActive)) {
            System.out.print("\tAun no existe ningún vehículo almacenado\n");
            return;
        }
        System.out.print("\t¿Que deseas mostrar?\n");
        System.out.print("\t1. Solo ID y modelo\n");
        System.out.print("\t2. Toda la información de cada vehículo\n");
        System.out.print("\t3. Cancelar\n\n");
        System.out.print("\tPor favor, seleccione una opción: ");
        System.out.print("\n\n");
        int op = scan.readInt();
        switch (op) {
            case 1-> {
                for(Vehicle aux : vehiculosAlmacenados) {
                    if (aux.isActive()) aux.showVehicle();
                }
            }
            case 2-> {
                for(Vehicle aux : vehiculosAlmacenados) {
                    if (aux.isActive()) aux.showDetailedVehicle();
                }
            }
            case 3-> {}
            default-> {
                System.out.print("\tOpción inválida, cancelando operación\n");
            }
        }
    }

    public static void editVehicleData(Reader scan, List <Vehicle> vehiculosAlmacenados) {
        header("EDIT VEHICLE");
        if(vehiculosAlmacenados.stream().noneMatch(Vehicle::isActive)) {
            System.out.print("\tAun no existe ningún vehículo almacenado\n");
            return;
        }
        System.out.print("\tIntroduce el ID del vehículo que deseas editar su información\n");
        String idAux = scan.readString();
        Vehicle vehiculo = buscarPorId(vehiculosAlmacenados, idAux.strip().toUpperCase());

        switch (vehiculo) {
            case null -> {
                System.out.print("\tNo se encontró un vehículo con ese ID\n");
                System.out.print("\t¿Deseas volver a intentarlo? (yes/no)\n");
                boolean tryAgain = scan.confirmationReader();
                if (tryAgain) editVehicleData(scan, vehiculosAlmacenados);
            }
            case Sprinter sprinter -> editSprinter(scan, sprinter);
            case SUV suv -> editSUV(scan, suv);
            case Truck truck -> editTruck(scan, truck);
            default -> {}
        }
    }

    private static void editSprinter(Reader scan, Sprinter sprinter) {
        boolean editing = true;
        while (editing) {
            System.out.print("\n\t--- Editando Sprinter ---\n");
            sprinter.showDetailedVehicle();
            System.out.print("\n\t¿Qué campo deseas modificar?\n");
            System.out.print("\t1. Modelo\n");
            System.out.print("\t2. Disponibilidad en almacén\n");
            System.out.print("\t3. Cantidad de asientos\n");
            System.out.print("\t4. Personas que pueden viajar de pie\n");
            System.out.print("\t5. Costo del vehículo\n");
            System.out.print("\t6. Terminar edición\n");
            System.out.print("\tSeleccione una opción: ");

            int op = scan.readInt(1, 6);
            switch (op) {
                case 1 -> {
                    System.out.print("\tIntroduce el nuevo modelo: ");
                    sprinter.setModelo(scan.readString());
                }
                case 2 -> {
                    System.out.print("\t¿El vehículo está disponible en almacén? (yes/no): ");
                    sprinter.setAvailableInStorage(scan.confirmationReader());
                }
                case 3 -> {
                    System.out.print("\tIntroduce la nueva cantidad de asientos: ");
                    sprinter.setAmountOfSeats(scan.readInt(true));
                    sprinter.calculateCostOfMaintenance();
                }
                case 4 -> {
                    System.out.print("\tIntroduce la nueva cantidad de personas de pie: ");
                    sprinter.setPeopleCanTravelStandUp(scan.readInt(true));
                    sprinter.calculateCostOfMaintenance();
                }
                case 5 -> {
                    System.out.print("\tIntroduce el nuevo costo del vehículo: ");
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
            System.out.print("\n\t--- Editando SUV ---\n");
            suv.showDetailedVehicle();
            System.out.print("\n\t¿Qué campo deseas modificar?\n");
            System.out.print("\t1. Modelo\n");
            System.out.print("\t2. Disponibilidad en almacén\n");
            System.out.print("\t3. Cantidad de asientos\n");
            System.out.print("\t4. Costo del vehículo\n");
            System.out.print("\t5. Velocidad máxima\n");
            System.out.print("\t6. Terminar edición\n");
            System.out.print("\tSeleccione una opción: ");

            int op = scan.readInt(1, 6);
            switch (op) {
                case 1 -> {
                    System.out.print("\tIntroduce el nuevo modelo: ");
                    suv.setModelo(scan.readString());
                }
                case 2 -> {
                    System.out.print("\t¿El vehículo está disponible en almacén? (yes/no): ");
                    suv.setAvailableInStorage(scan.confirmationReader());
                }
                case 3 -> {
                    System.out.print("\tIntroduce la nueva cantidad de asientos (1 a 4): ");
                    suv.setAmountOfSeats(scan.readInt(1, 4));
                }
                case 4 -> {
                    System.out.print("\tIntroduce el nuevo costo del vehículo: ");
                    suv.setCostOfTheVehicle(scan.readInt(true));
                    suv.calculateCostOfMaintenance();
                }
                case 5 -> {
                    System.out.print("\tIntroduce la nueva velocidad máxima: ");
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
            System.out.print("\n\t--- Editando Truck ---\n");
            truck.showDetailedVehicle();
            System.out.print("\n\t¿Qué campo deseas modificar?\n");
            System.out.print("\t1. Modelo\n");
            System.out.print("\t2. Disponibilidad en almacén\n");
            System.out.print("\t3. Carga máxima en kg\n");
            System.out.print("\t4. Permiso para cruzar a México\n");
            System.out.print("\t5. Terminar edición\n");
            System.out.print("\tSeleccione una opción: ");

            int op = scan.readInt(1, 5);
            switch (op) {
                case 1 -> {
                    System.out.print("\tIntroduce el nuevo modelo: ");
                    truck.setModelo(scan.readString());
                }
                case 2 -> {
                    System.out.print("\t¿El vehículo está disponible en almacén? (yes/no): ");
                    truck.setAvailableInStorage(scan.confirmationReader());
                }
                case 3 -> {
                    System.out.print("\tIntroduce la nueva carga máxima (kg): ");
                    truck.setMaxLoad(scan.readInt(true));
                    truck.calculateCostOfMaintenance();
                }
                case 4 -> {
                    System.out.print("\t¿Cuenta con permisos para cruzar a México? (yes/no): ");
                    truck.setCanCrossToMexico(scan.confirmationReader());
                    truck.calculateCostOfMaintenance();
                }
                case 5 -> editing = false;
            }
        }
    }
}
