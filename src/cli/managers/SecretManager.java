package cli.managers;

import java.util.Comparator;
import java.util.List;

import model.secret.Especia;
import model.secret.Log;
import util.Reader;

public class SecretManager {
    public static void showSecretLogs(Reader scan, List <Log> secretLogs){
        if(secretLogs.isEmpty()){
            System.out.println("Aún no se encuentra ningun regístro");
            return ;
        }
        for(Log aux : secretLogs){
            aux.show();
        }
    }
    public static void writeNewSecretLog(Reader scan, List <Log> secretLogs){
        System.out.println("Introduce la fecha de la venta en formato AAAA-MM-DD");
        String day = scan.readDate();
        System.out.println("Introduce las ganancias (o perdidas) de esa fecha");
        float earnings = scan.readFloat();
        secretLogs.add(new Log(day, earnings));
        secretLogs.sort(Comparator.comparing(Log::getDay));
    }
    public static void editSecretLog(Reader scan, List <Log> secretLogs){
        if(secretLogs.isEmpty()){
            System.out.println("Aún no se encuentra ningun regístro");
            return ;
        }System.out.println("Introduce la fecha del registro que deseas editar (AAAA-MM-DD): ");
        String day = scan.readDate();
        Log registro = buscarPorFecha(secretLogs, day);

        if (registro == null) {
            System.out.println("No se encontró un registro con esa fecha.");
            System.out.print("¿Deseas volver a intentarlo? (yes/no): ");
            if (scan.confirmationReader()) {
                editSecretLog(scan, secretLogs);
            }
            return;
        }

        boolean editing = true;
        while (editing) {
            System.out.println("\n--- Editando Registro ---");
            registro.show();
            System.out.println("\n¿Qué campo deseas modificar?");
            System.out.println("1. Fecha");
            System.out.println("2. Ganancias / Pérdidas");
            System.out.println("3. Terminar edición");
            System.out.print("Seleccione una opción: ");

            int op = scan.readInt(1, 3);
            switch (op) {
                case 1 -> {
                    System.out.print("Introduce la nueva fecha (AAAA-MM-DD): ");
                    registro.setDay(scan.readDate());
                    secretLogs.sort(Comparator.comparing(Log::getDay));
                }
                case 2 -> {
                    System.out.print("Introduce las nuevas ganancias (o pérdidas): ");
                    registro.setEarnings(scan.readFloat());
                }
                case 3 -> editing = false;
                }
            }
        }

    public static void deleteSecretLog(Reader scan, List<Log> secretLogs) {
        if (secretLogs.isEmpty()) {
            System.out.println("Aún no se encuentra ningun registro");
            return;
        }

        System.out.print("Introduce la fecha del registro a eliminar (AAAA-MM-DD): ");
        String day = scan.readDate();
        Log aux = buscarPorFecha(secretLogs, day);

        if (aux == null) {
            System.out.println("No existe un registro con esa fecha.");
            return;
        }

        secretLogs.remove(aux);
        System.out.println("Registro eliminado con éxito.");
    }

    private static Log buscarPorFecha(List<Log> lista, String fechaBuscada) {
        int inicio = 0;
        int fin = lista.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Log actual = lista.get(medio);
            int comparacion = actual.getDay().compareTo(fechaBuscada);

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

    public static void checkKg(Reader scan, Especia especias) {
        System.out.println("\n\t-----Kilogramos actuales de ESPECIA -----");
        System.out.println("\t"+especias.getAmount()+" kg");
    }

    public static void recordInventoryMovement(Reader scan, Especia especias) {
        int op;
        System.out.println("\n\t1. Registrar entrada de mercancia");
        System.out.println("\t2. Registrar Salida de mercancia");
        System.out.print("\tSeleccione una opcion: ");
        op = scan.readInt();
        while(op < 1 || 2 < op) {
            System.out.print("\tPor favor, seleccione una opción válida: ");
            op = scan.readInt();
        }

        switch(op) {
            case 1 -> {
                double amount;
                System.out.println("\tEscriba la cantidad de producto a ingresar:");
                System.out.print("\t");
                amount = scan.readDouble(true);
                especias.addAmount(amount);
                System.out.println("\tMercancia ingresada");
            }
            case 2 -> {
                if(especias.getAmount() == 0) {
                    System.out.println("\tActualmente no hay mercancia para retirar");
                } else {
                    boolean repeat = false;
                    double amount;
                    do{
                        repeat = false;
                        System.out.println("\tEscriba la cantiad de producto a retirar");
                        System.out.print("\t");
                        amount = scan.readDouble(true);
                        if(especias.withDrawAmount(amount)) {
                            System.out.println("\tMercancia retirada");
                        } else {
                            System.out.println("\tLa cantidad solicitada excede la existente");
                        }
                        if(especias.getAmount() > 0) {
                            System.out.print("\t¿Desea retirar otra cantidad? (Y/N): ");
                            repeat = scan.confirmationReader();
                        }
                    }while(repeat);
                }
            }
        }
    }

    public static void modifyEspecias (Reader scan, Especia especias) {
        double amount;
        System.out.println("\n\tIngrese la nueva cantidad de ESPECIAS");
        System.out.print("\t");
        amount = scan.readDouble(true);
        especias.setAmount(amount);
        System.out.println("\tCantidad de producto actualizada");
    }
}
