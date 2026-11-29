package cli.managers;

import java.util.List;
import java.util.Locale;

import model.branch.Branch;
import model.location.Address;
import util.Reader;

public class BranchesManager {
    private static final Reader scan = new Reader();

    private static void header(String title) {
        System.out.print("\n\t" + title + "\n");
        System.out.print("------------------------------------------\n\n");
    }

    private static Address readAddress() {
        System.out.print("\tCalle: ");
        String street = scan.readString();

        System.out.print("\tNúmero: ");
        int number = scan.readInt(0, Integer.MAX_VALUE);

        System.out.print("\tColonia: ");
        String suburb = scan.readString();

        System.out.print("\tCódigo postal: ");
        String zipCode = scan.readString();

        System.out.print("\tZona / ciudad: ");
        String city = scan.readString();

        System.out.print("\tTeléfono: ");
        String phone = scan.readString();

        return new Address(street, number, suburb, zipCode, city, phone);
    }

    private static Branch findById(List<Branch> branches, int id) {
        for (Branch branch : branches) {
            if (branch.getId() == id) return branch;
        }
        return null;
    }

    public static void add(List<Branch> branches) {
        header("ADD BRANCH");

        Address address = readAddress();

        System.out.print("\tNúmero de empleados: ");
        int employees = scan.readInt(0, Integer.MAX_VALUE);

        System.out.print("\tSuperficie (m²): ");
        double surface = scan.readDouble(true);

        System.out.print("\tIngresos del mes anterior: ");
        double income = scan.readDouble();

        branches.add(new Branch(address, employees, surface, income));

        System.out.print("\tSucursal registrada correctamente.\n");
    }

    public static void modify(List<Branch> branches) {
        header("MODIFY BRANCH");

        if (branches.isEmpty()) {
            System.out.print("\tNo hay sucursales registradas.\n");
            return;
        }

        showAll(branches);
        System.out.print("\tId de la sucursal a modificar: ");
        int id = scan.readInt(1, Integer.MAX_VALUE);
        Branch branch = findById(branches, id);

        if (branch == null) {
            System.out.print("\tNo existe una sucursal con ese id.\n");
            return;
        }

        Address address = readAddress();

        System.out.print("\tNúmero de empleados: ");
        int employees = scan.readInt(0, Integer.MAX_VALUE);

        System.out.print("\tSuperficie (m²): ");
        double surface = scan.readDouble(true);

        System.out.print("\tIngresos del mes anterior: ");
        double income = scan.readDouble();

        System.out.print("\t¿La sucursal estará activa? (y/n): ");
        boolean active = scan.confirmationReader();

        branch.setAddress(address);
        branch.setEmployeeCount(employees);
        branch.setSurface(surface);
        branch.setPreviousMonthIncome(income);
        branch.setActive(active);

        System.out.print("\tSucursal modificada correctamente.\n");
    }

    public static void delete(List<Branch> branches) {
        header("DELETE BRANCH");

        if (branches.isEmpty()) {
            System.out.print("\tNo hay sucursales registradas.\n");
            return;
        }

        showAll(branches);
        System.out.print("\tId de la sucursal a eliminar: ");
        int id = scan.readInt(1, Integer.MAX_VALUE);
        Branch branch = findById(branches, id);

        if (branch == null) {
            System.out.print("\tNo existe una sucursal con ese id.\n");
            return;
        }

        if (!branch.isActive()) {
            System.out.print("\tLa sucursal ya está inactiva.\n");
            return;
        }

        branch.setActive(false);
        System.out.print("\tSucursal desactivada correctamente.\n");
    }

    public static void showOne(List<Branch> branches) {
        header("SHOW BRANCH");

        if (branches.isEmpty()) {
            System.out.print("\tNo hay sucursales registradas.\n");
            return;
        }

        System.out.print("\tId de la sucursal: ");
        int id = scan.readInt(1, Integer.MAX_VALUE);
        Branch branch = findById(branches, id);

        if (branch == null) {
            System.out.print("\tNo existe una sucursal con ese id.\n");
            return;
        }

        branch.showBranch();
    }

    public static void showAll(List<Branch> branches) {
        header("SHOW ALL BRANCHES");

        boolean foundActiveBranch = false;

        for (Branch branch : branches) {
            if (branch.isActive()) {
                branch.showBranch();
                foundActiveBranch = true;
            }
        }

        if (!foundActiveBranch) {
            System.out.print("\tNo hay sucursales activas registradas.\n");
        }
    }

    public static void showIncomeTotal(List<Branch> branches) {
        header("TOTAL PREVIOUS MONTH INCOME");

        double total = 0;

        for (Branch branch : branches) {
            if (branch.isActive()) {
                total += branch.getPreviousMonthIncome();
            }
        }

        System.out.printf(Locale.ROOT, "\tIngresos totales del mes anterior: %.2f\n", total);
    }
}
