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

    public static void showVehiclesTypes(boolean cancelar) {
        System.out.print("\tTipos de vehículos existentes\n");
        System.out.print("\t1. De pasajeros | 2. Personal | 3. De carga \n");
        if (cancelar) {
            System.out.println("\t4. Cancelar");
        }
        System.out.print("\tPor favor, seleccione una opción: ");
    }

    //stores prints
    public static void storesMenu() {
        System.out.print("\n");
        System.out.print("\tMENU ALMACÉNES:\n");
        System.out.print("------------------------------------------\n");
        System.out.print("\t1. Mostrar almacenes\n");
        System.out.print("\t2. Seleccionar un almacén\n");
        System.out.print("\t3. Crear un nuevo almacén\n");
        System.out.print("\t4. Eliminar un almacén\n");
        System.out.print("\t5. Buscar un producto\n");
        System.out.print("\t6. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }

    public static void warehouseOptions() {
        System.out.print("\n\t1. Mostrar Productos\n");
        System.out.print("\t2. Buscar un producto\n");
        System.out.print("\t3. Agregar un producto\n");
        System.out.print("\t4. Retirar algún producto\n");
        System.out.print("\t5. Modificar un producto\n");
        System.out.print("\t6. Regresar a la selección de almacenes\n\n");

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
        System.out.print("\t6. Consultar ingresos totales del mes anterior\n");
        System.out.print("\t7. Regresar al menú principal\n\n");

        System.out.print("\tPor favor, seleccione una opción: ");
    }
    // MENÚ SECRETO
    public static void secretMenu() {
        final String RED = "\u001B[31m";
        final String DARK_GRAY = "\u001B[90m";
        final String RESET = "\u001B[0m";

        System.out.print("\n");
        System.out.print(DARK_GRAY + "▓▒░ [CONEXIÓN ENCRIPTADA // NIVEL OMEGA] ░▒▓\n" + RESET);
        System.out.print(RED + "\t[!] M3NÚ_S0MBR4 :: 4CC3S0 R3STR1NG1D0 [!]\n" + RESET);
        System.out.print(DARK_GRAY + "═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═\n" + RESET);
        System.out.print("\t1. Acceder al menú de ESPECIAS\n");
        System.out.print("\t2. Acceder al menú de ventas\n");
        System.out.print("\t3. Regresar al menú principal\n\n");

        System.out.print(RED + "\t>> Ingrese comando: " + RESET);
    }

    public static void menuVentas(){
        final String RED = "\u001B[31m";
        final String DARK_GRAY = "\u001B[90m";
        final String RESET = "\u001B[0m";

        System.out.print("\n");
        System.out.print(DARK_GRAY + "▓▒░ [REGISTRO CONTABLE NO OFICIAL] ░▒▓\n" + RESET);
        System.out.print(RED + "\t[!] R3G1STR0_D3_V3NT4S_3SP3C14L3S [!]\n" + RESET);
        System.out.print(DARK_GRAY + "═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═\n" + RESET);
        System.out.print("\t1. Consultar todos los registros\n");
        System.out.print("\t2. Registrar un nuevo día de venta\n");
        System.out.print("\t3. Editar un registro\n");
        System.out.print("\t4. Eliminar un registro\n");
        System.out.print("\t5. Volver al menú\n\n");

        System.out.print(RED + "\t>> Ingrese comando: " + RESET);
    }

    public static void menuInventarioEspecial() {
    final String RED = "\u001B[31m";
    final String DARK_GRAY = "\u001B[90m";
    final String RESET = "\u001B[0m";

    System.out.print("\n");
    System.out.print(DARK_GRAY + "▓▒░ [BÓVEDA SUBTERRÁNEA // CARGA RESTRINGIDA] ░▒▓\n" + RESET);
    System.out.print(RED + "\t[!] 1NV3NT4R10_D3_3SP3C14S [!]\n" + RESET);
    System.out.print(DARK_GRAY + "═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═╪═\n" + RESET);
    System.out.print("\t1. Consultar kilogramos almacenados\n");
    System.out.print("\t2. Registrar entrada o salida de mercancía\n");
    System.out.print("\t3. Realizar ajuste de inventario\n");
    System.out.print("\t4. Volver al menú anterior\n\n");

    System.out.print(RED + "\t>> Ingrese comando: " + RESET);
    }

    public static void exit() {
        System.out.print("\n");
        System.out.print("============================================================\n");
        System.out.print("\tSALIENDO DEL PROGRAMA...\n");
        System.out.print("============================================================\n\n");
    }
}
