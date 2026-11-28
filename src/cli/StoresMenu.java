package cli;

import java.util.List;

import cli.managers.StoresManager;
import model.store.Warehouse;
import util.*;

public class StoresMenu {
    public static Reader scan = new Reader();

    public static void run(List<Warehouse> almacenes) {
        boolean repeat= true;
        while(repeat) {
            Print.storesMenu();
            int op = scan.readInt();
            while (op < 1 || 6 < op) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                op = scan.readInt();
            } 
            switch (op) {
                case 1 -> {StoresManager.showWarehouses(almacenes);}
                case 2 -> {StoresManager.selectionOfWarehouse(almacenes);}
                case 3 -> {StoresManager.newWarehouse(almacenes);}
                case 4 -> {StoresManager.deleteWarehouse(almacenes);}
                case 5 -> {StoresManager.searchProduct(almacenes);}
                case 6 -> {
                    repeat = false;
                    System.out.println("\tRegresando al menu principal...");
                }
            }
        }
    }
}
