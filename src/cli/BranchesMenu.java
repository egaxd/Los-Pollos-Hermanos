package cli;

import java.util.List;

import util.*;
import model.branch.Branch;
import cli.managers.BranchesManager;

public class BranchesMenu {
    public static Reader scan = new Reader();

    public static void run(List<Branch> branches) {
        int option;

        while (true) {
            Print.branchesMenu();
            option = scan.readInt();

            while (option < 1 || 7 < option) {
                System.out.print("\tPor favor, seleccione una opción válida: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {BranchesManager.add(branches);}
                case 2 -> {BranchesManager.modify(branches);}
                case 3 -> {BranchesManager.delete(branches);}
                case 4 -> {BranchesManager.showOne(branches);}
                case 5 -> {BranchesManager.showAll(branches);}
                case 6 -> {BranchesManager.showIncomeTotal(branches);}
                case 7 -> {return;}
            }
        }
    }
}
