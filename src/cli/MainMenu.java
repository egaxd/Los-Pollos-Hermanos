package cli;

import java.io.IOException;

import util.*;
import application.ApplicationFacade;
import application.secret.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {

        boolean repeat = true;
        ApplicationFacade application = new ApplicationFacade();
        SecretSection secretSection = new SecretSectionProxy(new SecretSectionService(application));

        try {
            application.loadApplicationData();
        } catch (IOException exception) {
            System.out.println("\tNo se pudieron cargar todos los datos: " + exception.getMessage());
        }
        
        do {
            Print.welcome();
            Print.mainMenu();
            String option = scan.readString().strip();
            int intOption = -1;

            while (!option.equals("FR1NG")) {
                try {
                    intOption = Integer.parseInt(option);
                    if (1 <= intOption && intOption <= 4) {
                        option = Integer.toString(intOption);
                        break;
                    }
                } catch (NumberFormatException exception) {
                    intOption = -1;
                }

                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readString().strip();
            }

            switch (option) {
                case ("FR1NG") -> {
                    try {
                        secretSection.open();
                    } catch (IOException exception) {
                        System.out.println("\tNo se pudieron cargar los datos secretos: " + exception.getMessage());
                    }
                }
                case "1" -> { VehiclesMenu.run(application.getVehicles()); }
                case "2" -> { StoresMenu.run(application.getWarehouses()); }
                case "3" -> { BranchesMenu.run(application.getBranches()); }
                case "4" -> {
                    try {
                        application.saveApplicationData();
                        application.saveSecretData();
                    } catch (IOException exception) {
                        System.out.println("\tNo se pudieron guardar todos los datos: " + exception.getMessage());
                    }
                    repeat = false;
                    Print.exit();
                }
            }
        } while(repeat);
    }
}
