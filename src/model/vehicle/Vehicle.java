package model.vehicle;
public abstract class Vehicle{
    private String ID;
    private String modelo;
    private boolean aviableInStorage;
    private int yearlyCostOfMaintenace;

    public Vehicle(String modelo){
        this.ID = generateID();
        this.modelo = modelo;
        this.aviableInStorage = true;
        calculateCostOfMaintenace();
    }

    protected abstract String generateID();
    protected abstract void calculateCostOfMaintenace();

    public void showVehicle(){
        System.out.println("ID: "+getID()+"  |  "+getModelo());
    }

    public void showDetailedVehicle(){
        showVehicle();
        if(aviableInStorage){
            System.out.println("\tSe encuentra disponible en el almacen");
        }else{
            System.out.println("\tNo se encuentra disponible en el almacen");
        }
        System.out.println("\tEl costo anual de mantenimiento es: "+getYearlyCostOfMaintenace());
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
        return aviableInStorage;
    }
    public void setAviable(boolean aviableInStorage) {
        this.aviableInStorage = aviableInStorage;
    }

    public boolean isAviableInStorage() {
        return aviableInStorage;
    }

    public void setAviableInStorage(boolean aviableInStorage) {
        this.aviableInStorage = aviableInStorage;
    }

    public int getYearlyCostOfMaintenace() {
        return yearlyCostOfMaintenace;
    }

    public void setYearlyCostOfMaintenace(int yearlyCostOfMaintenace) {
        this.yearlyCostOfMaintenace = yearlyCostOfMaintenace;
    }
    
    
}