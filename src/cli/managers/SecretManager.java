package cli.managers;

import java.util.Comparator;
import java.util.List;

import model.secret.Especia;
import model.secret.Log;
import util.Reader;

public class SecretManager {

    private static void header(String title) {
        System.out.print("\n\t" + title + "\n");
        System.out.print("\t------------------------------------------\n");
    }

    private static final Reader scan = new Reader();

    public static void showSecretLogs(List <Log> secretLogs){
        header("SHOW SALES LOG");
        if(secretLogs.stream().noneMatch(Log::isActive)){
            System.out.print("\tAún no se encuentra ningún regístro\n");
            return ;
        }
        for(Log aux : secretLogs){
            if (aux.isActive()) aux.show();
        }
    }
    public static void writeNewSecretLog(List <Log> secretLogs){
        header("ADD SALES LOG");
        System.out.print("\tIntroduce la fecha de la venta en formato AAAA-MM-DD\n");
        String day = scan.readDate();
        if (buscarPorFecha(secretLogs, day) != null) {
            System.out.print("\tYa existe un registro activo para esa fecha.\n");
            return;
        }
        System.out.print("\tIntroduce las ganancias (o perdidas) de esa fecha\n");
        float earnings = scan.readFloat();
        secretLogs.add(new Log(day, earnings));
        secretLogs.sort(Comparator.comparing(Log::getDay));
    }
    public static void editSecretLog(List <Log> secretLogs){
        header("EDIT SALES LOG");
        if(secretLogs.stream().noneMatch(Log::isActive)){
            System.out.print("\tAún no se encuentra ningún regístro\n");
            return ;
        }System.out.print("\tIntroduce la fecha del registro que deseas editar (AAAA-MM-DD): \n");
        String day = scan.readDate();
        Log registro = buscarPorFecha(secretLogs, day);

        if (registro == null) {
            System.out.print("\tNo se encontró un registro con esa fecha.\n");
            System.out.print("\t¿Deseas volver a intentarlo? (yes/no): ");
            if (scan.confirmationReader()) {
                editSecretLog(secretLogs);
            }
            return;
        }

        boolean editing = true;
        while (editing) {
            System.out.print("\n\t--- Editando Registro ---\n");
            registro.show();
            System.out.print("\n\t¿Qué campo deseas modificar?\n");
            System.out.print("\t1. Fecha\n");
            System.out.print("\t2. Ganancias / Pérdidas\n");
            System.out.print("\t3. Terminar edición\n");
            System.out.print("\tSeleccione una opción: ");

            int op = scan.readInt(1, 3);
            switch (op) {
                case 1 -> {
                    System.out.print("\tIntroduce la nueva fecha (AAAA-MM-DD): ");
                    String newDay = scan.readDate();
                    Log existing = buscarPorFecha(secretLogs, newDay);
                    if (existing != null && existing != registro) {
                        System.out.print("\tYa existe un registro activo para esa fecha.\n");
                    } else {
                        registro.setDay(newDay);
                        secretLogs.sort(Comparator.comparing(Log::getDay));
                    }
                }
                case 2 -> {
                    System.out.print("\tIntroduce las nuevas ganancias (o pérdidas): ");
                    registro.setEarnings(scan.readFloat());
                }
                case 3 -> editing = false;
                }
            }
        }

    public static void deleteSecretLog(List<Log> secretLogs) {
        header("DELETE SALES LOG");
        if (secretLogs.stream().noneMatch(Log::isActive)) {
            System.out.print("\tAún no se encuentra ningún registro\n");
            return;
        }

        System.out.print("\tIntroduce la fecha del registro a eliminar (AAAA-MM-DD): ");
        String day = scan.readDate();
        Log aux = buscarPorFecha(secretLogs, day);

        if (aux == null) {
            System.out.print("\tNo existe un registro con esa fecha.\n");
            return;
        }

        aux.setActive(false);
        System.out.print("\tRegistro desactivado con éxito.\n");
    }

    private static Log buscarPorFecha(List<Log> lista, String fechaBuscada) {
        for (Log log : lista)
            if (log.isActive() && log.getDay().equals(fechaBuscada)) return log;
        return null;
    }

    public static void checkKg(Especia especias) {
        header("CHECK ESPECIAS INVENTORY");
        System.out.print("\n\t-----Kilogramos actuales de ESPECIA -----\n");
        System.out.print("\t"+especias.getAmount()+" [kg]\n");
    }

    public static void recordInventoryMovement(Especia especias) {
        header("UPDATE ESPECIAS INVENTORY");
        int op;
        System.out.print("\n\t1. Registrar entrada de mercancía\n");
        System.out.print("\t2. Registrar Salida de mercancía\n");
        System.out.print("\tSeleccione una opción: ");
        op = scan.readInt();
        while(op < 1 || 2 < op) {
            System.out.print("\tPor favor, seleccione una opción válida: ");
            op = scan.readInt();
        }

        switch(op) {
            case 1 -> {
                double amount;
                System.out.print("\tEscriba la cantidad de producto a ingresar:\n");
                System.out.print("\t");
                amount = scan.readDouble(true);
                especias.addAmount(amount);
                System.out.print("\tMercancía ingresada\n");
            }
            case 2 -> {
                if(especias.getAmount() == 0) {
                    System.out.print("\tActualmente no hay mercancía para retirar\n");
                } else {
                    boolean repeat = false;
                    double amount;
                    do{
                        repeat = false;
                        System.out.print("\tEscriba la cantidad de producto a retirar\n");
                        System.out.print("\t");
                        amount = scan.readDouble(true);
                        if(especias.withDrawAmount(amount)) {
                            System.out.print("\tMercancía retirada\n");
                        } else {
                            System.out.print("\tLa cantidad solicitada excede la existente\n");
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

    public static void modifyEspecias (Especia especias) {
        header("MODIFY ESPECIAS INVENTORY");
        double amount;
        System.out.print("\n\tIngrese la nueva cantidad de ESPECIAS\n");
        System.out.print("\t");
        amount = scan.readDouble(true);
        especias.setAmount(amount);
        System.out.print("\tCantidad de producto actualizada\n");
    }
}
