package model.branch;

import model.location.Address;

public class Branch {
    private final int id;
    private Address address;
    private int employeeCount;
    private double surface;
    private double previousMonthIncome;
    private boolean active;
    private static int countBranch = 0;

    public Branch(Address address, int employeeCount, double surface, double previousMonthIncome) {
        this.id = ++countBranch;
        this.address = address;
        this.employeeCount = employeeCount;
        this.surface = surface;
        this.previousMonthIncome = previousMonthIncome;
        this.active = true;
    }

    public int getId() { return id; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public int getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(int employeeCount) { this.employeeCount = employeeCount; }

    public double getSurface() { return surface; }
    public void setSurface(double surface) { this.surface = surface; }

    public double getPreviousMonthIncome() { return previousMonthIncome; }
    public void setPreviousMonthIncome(double income) { this.previousMonthIncome = income; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void showBranch() {
        System.out.printf("\tId: %02d%n", id);
        address.showAddress();
        System.out.printf("\tEmpleados: %d\n", employeeCount);
        System.out.printf("\tSuperficie: %.2f m²\n", surface);
        System.out.printf("\tIngresos del mes anterior: %.2f\n", previousMonthIncome);
        System.out.printf("\t\tActiva: %s\n\n", active ? "Sí" : "No");
    }
}
