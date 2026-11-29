package model.vehicle;
public abstract class Vehicle{
    private String ID;
    private String modelo;
    private boolean availableInStorage;
    private int yearlyCostOfMaintenance;

    public Vehicle(String modelo){
        this.ID = generateID();
        this.modelo = modelo;
        this.availableInStorage = true;
        calculateCostOfMaintenance();
    }

    protected abstract String generateID();
    protected abstract void calculateCostOfMaintenance();

    public void showVehicle(){
        System.out.println("ID: "+getID()+"  |  "+getModelo());
    }

    public void showDetailedVehicle(){
        showVehicle();
        if(availableInStorage){
            System.out.println("\tSe encuentra disponible en el almacén");
        }else{
            System.out.println("\tNo se encuentra disponible en el almacén");
        }
        System.out.print("\tEl costo anual de mantenimiento es: "+getYearlyCostOfMaintenace());
    }

    public String getID() {
        return ID;
    }
    public void setID(String iD) {
        ID = iD;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public boolean isAviable() {
        return availableInStorage;
    }
    public void setAviable(boolean aviableInStorage) {
        this.availableInStorage = aviableInStorage;
    }

    public boolean isAviableInStorage() {
        return availableInStorage;
    }

    public void setAviableInStorage(boolean aviableInStorage) {
        this.availableInStorage = aviableInStorage;
    }

    public int getYearlyCostOfMaintenace() {
        return yearlyCostOfMaintenance;
    }

    public void setYearlyCostOfMaintenace(int yearlyCostOfMaintenace) {
        this.yearlyCostOfMaintenance = yearlyCostOfMaintenace;
    }
    
    
}