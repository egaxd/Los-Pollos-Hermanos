package cli;

import java.util.List;
import util.Reader;
import cli.managers.SecretManager;
import util.Print;
import model.secret.Especia;
import model.secret.Log;

public class SecretMenu {
    public static Reader scan = new Reader();

    

    public static void run(List <Log> secretLogs, Especia especias) {
        int option;

        while (true) {
            Print.secretMenu();
            option = scan.readInt();

            while (option < 1 || 3 < option) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {runMercanciaSecreta(especias);}
                case 2 -> {runLogsMenu(secretLogs);}
                case 3 -> {return;}
                default -> {System.out.println("¿how?");}
            }
        }
    }
    private static void runLogsMenu(List <Log> secretLogs){
        int option;

        while (true) {
            Print.menuVentas();
            option = scan.readInt();

            while (option < 1 || 5 < option) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {SecretManager.showSecretLogs(scan,secretLogs);}
                case 2 -> {SecretManager.writeNewSecretLog(scan,secretLogs);}
                case 3 -> {SecretManager.editSecretLog(scan,secretLogs);}
                case 4 -> {SecretManager.deleteSecretLog(scan,secretLogs);}
                case 5 -> {return;}
            }
        }
    }

    private static void runMercanciaSecreta(Especia especias){
        int option;

        while (true) {
            Print.menuInventarioEspecial();
            option = scan.readInt();
          
            while (option < 1 || 4 < option) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readInt();
            }

            switch(option) {
                case 1 -> {SecretManager.checkKg(scan, especias);}
                case 2 -> {SecretManager.recordInventoryMovement(scan, especias);}
                case 3 -> {SecretManager.modifyEspecias(scan, especias);}
                case 4 -> {return;}
            }
        }
    }
}
