package model.location;

public class Address {
    private String street;
    private int number;
    private String suburb;
    private String zipCode;
    private String city;
    private String phoneNumber;
    private boolean active;

    public Address(String street, int number, String suburb, String zipCode, String city, String phoneNumber) {
        this.street = street;
        this.number = number;
        this.suburb = suburb;
        this.zipCode = zipCode;
        this.city = city;
        this.phoneNumber = phoneNumber;
        this.active = true;
    }

    public String getStreet() {return street;}
    public void setStreet(String street) {this.street = street;}

    public int getNumber() {return number;}
    public void setNumber(int number) {this.number = number;}

    public String getSuburb() {return suburb;}
    public void setSuburb(String suburb) {this.suburb = suburb;}

    public String getZipCode() {return zipCode;}
    public void setZipCode(String zipCode) {this.zipCode = zipCode;}

    public String getCity() {return city;}
    public void setCity(String city) {this.city = city;}

    public String getPhoneNumber() {return phoneNumber;}
    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void showAddress() {
        System.out.printf("\tDirección: %s %d, %s, ZipCode: %s, %s\n", street, number, suburb, zipCode, city);
        System.out.printf("\tTeléfono: %s\n", phoneNumber);
    }
}
