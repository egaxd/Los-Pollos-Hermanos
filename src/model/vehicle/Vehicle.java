package model.vehicle;
public abstract class Vehicle{
    private String ID;
    private String modelo;
    private boolean availableInStorage;
    private boolean active;
    private int yearlyCostOfMaintenance;

    public Vehicle(String modelo) {
        this.ID = generateID();
        this.modelo = modelo;
        this.availableInStorage = true;
        this.active = true;
        calculateCostOfMaintenance();
    }

    protected abstract String generateID();
    protected abstract void calculateCostOfMaintenance();

    public void showVehicle() {
        System.out.print("\tID: "+getID()+"  |  "+getModelo()+"\n");
    }

    public void showDetailedVehicle() {
        showVehicle();
        if(availableInStorage){
            System.out.println("\t\tSe encuentra disponible en el almacén");
        }else{
            System.out.println("\t\tNo se encuentra disponible en el almacén");
        }
        System.out.print("\t\tEl costo anual de mantenimiento es: "+ getYearlyCostOfMaintenance()+"\n");
    }

    public String getID() { return ID; }
    public void setID(String iD) { ID = iD; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public boolean isAvailable() { return availableInStorage; }
    public void setAvailable(boolean availableInStorage) { this.availableInStorage = availableInStorage; }

    public boolean isAvailableInStorage() { return availableInStorage; }
    public void setAvailableInStorage(boolean availableInStorage) { this.availableInStorage = availableInStorage; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public int getYearlyCostOfMaintenance() { return yearlyCostOfMaintenance; }
    public void setYearlyCostOfMaintenance(int yearlyCostOfMaintenance) { this.yearlyCostOfMaintenance = yearlyCostOfMaintenance; }
}
