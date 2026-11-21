package cli.managers;

import java.util.Comparator;
import java.util.List;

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
}
