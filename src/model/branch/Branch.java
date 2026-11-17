package model.branch;

import model.location.Address;

public class Branch {
    private final int id;
    private Address address;
    private String schedule;

    private static int countBranch = 0;

    public Branch(Address address, String schedule) {
        countBranch++;
        this.id = countBranch;
        this.address = address;
        this.schedule = schedule;
    }

    public int getId() {return id;}

    public Address getAddress() {return address;}
    public void setAddress(Address address) {this.address = address;}

    public String getSchedule() {return schedule;}
    public void setSchedule(String schedule) {this.schedule = schedule;}

    public void showBranch() {
        System.out.printf("\tId: %02d\n", id);
        address.showAddress();
        System.out.printf("\tHorario: %s\n", schedule);
    }
}
