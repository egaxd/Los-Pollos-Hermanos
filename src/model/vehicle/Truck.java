package model.vehicle;

import model.vehicle.Interfaces.TransportVehicle;

public class Truck extends Vehicle implements TransportVehicle {
    private int maxLoad;
    private boolean canCrossToMexico;
    private static int vehiclesCreated;

    public Truck(String modelo, boolean canCrossToMexico, int maxLoad) {
        super(modelo);
        this.canCrossToMexico=canCrossToMexico;
        this.maxLoad = maxLoad;
        calculateCostOfMaintenance();
    }

    @Override 
    public void showDetailedVehicle(){
        super.showDetailedVehicle();
        System.out.print("\t\tPuede cargar un total de "+getMaxLoad()+" [kg]\n");

        if(canCrossToMexico) {
            System.out.print("\t\tTiene permiso para cruzar la frontera con México\n\n");
        }
    }

    @Override
    public String generateID() {
        String aux;
        vehiclesCreated++;
        aux = String.format("%06d", vehiclesCreated); 
        return "TRK-"+aux;
    }

    @Override
    public void calculateCostOfMaintenance() {
        int cost = (int)(getMaxLoad() * 0.01) ;

        if (getCanCrossToMexico()) {
            cost += 1000;
        }

        setYearlyCostOfMaintenance(cost);
    }

    @Override
    public boolean canCarryLoad(int weightKg) { return weightKg <= getMaxLoad(); }

    public int getMaxLoad() { return maxLoad; }
    public void setMaxLoad(int maxLoad) { this.maxLoad = maxLoad; }

    public boolean getCanCrossToMexico() { return canCrossToMexico; }
    public void setCanCrossToMexico(boolean canCrossToMexico) { this.canCrossToMexico = canCrossToMexico; }

    public static int getVehiclesCreated() { return vehiclesCreated; }

    public static void restoreVehiclesCreated(int count) {
        vehiclesCreated = Math.max(vehiclesCreated, count);
    }
}
