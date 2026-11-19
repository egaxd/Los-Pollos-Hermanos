package cli;

import util.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {
        Print.welcome();
        Print.mainMenu();

        int option;

        option = scan.readInt();

        while (option < 1 || 4 < option) {
            System.out.print("\tPor favor, seleccione una opción válida: ");
            option = scan.readInt();
        }

        switch (option) {
            case 1 -> {VehiclesMenu.run();}
            case 2 -> {StoresMenu.run();}
            case 3 -> {BranchesMenu.run();}
        }
    }
}