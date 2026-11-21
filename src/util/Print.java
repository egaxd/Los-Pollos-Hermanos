package util;

public class Print {
    public static void welcome() {
        System.out.print("\n");
        System.out.print("============================================================\n");
        System.out.print("\tBIENVENID@ AL SISTEMA DE GESTIÓN DE LOS POLLOS HERMANOS\n");
        System.out.print("============================================================\n");
    }

    public static void mainMenu() {
        System.out.print("\n");
        System.out.print("\tMENU PRINCIPAL:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Gestionar vehículos\n");
        System.out.print("\t2. Gestionar almacenes\n");
        System.out.print("\t3. Gestionar sucursales\n");
        System.out.print("\t4. Salir del programa\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }
    // Vehicles prints
    public static void vehiculesMenu() {
        System.out.print("\n");
        System.out.print("\tMENU VEHÍCULOS:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Agregar un nuevo vehículo\n");
        System.out.print("\t2. Eliminar un vehículo\n");
        System.out.print("\t3. Mostrar los vehículos almacenados\n");
        System.out.print("\t4. Editar los datos de un vehículo\n");
        System.out.print("\t5. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }

    public static void showVehiclesTypes(boolean cancelar){
        System.out.print("\tTipos de vehículos existentes\n");
        System.out.print("\t1. De pasajeros | 2. Personal | 3. De carga \n");
        if(cancelar){
            System.out.println("4. Cancelar");
        }
        System.out.print("\tPor favor, seleccione una opción: ");
    }
//stores prints
    public static void storesMenu() {
        System.out.print("\n");
        System.out.print("\tMENU ALMACÉNES:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Opción 1\n");
        System.out.print("\t2. Opción 2\n");
        System.out.print("\t3. Opción 3\n");
        System.out.print("\t4. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }

    public static void branchesMenu() {
        System.out.print("\n");
        System.out.print("\tMENU SUCURSALES:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Añadir sucursal\n");
        System.out.print("\t2. Modificar sucursal\n");
        System.out.print("\t3. Eliminar sucursal\n");
        System.out.print("\t4. Ver una sucursal\n");
        System.out.print("\t5. Ver todas las sucursales\n");
        System.out.print("\t6. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }

    public static void secretMenu() {
        System.out.print("\n");
        System.out.print("\tMENU ESPECIAL:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Opción 1\n");
        System.out.print("\t2. Opción 2\n");
        System.out.print("\t3. Opción 3\n");
        System.out.print("\t4. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }

    public static void exit() {
        System.out.print("\n");
        System.out.print("============================================================\n");
        System.out.print("\tSALIENDO DEL PROGRAMA...\n");
        System.out.print("============================================================\n\n");
    }
}
