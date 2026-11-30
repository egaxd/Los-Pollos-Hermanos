package model.vehicle;

import model.vehicle.Interfaces.EmployedVehicle;

public class Sprinter extends Vehicle implements EmployedVehicle{
    private int amountOfSeats;
    private int peopleCanTravelStandUp;
    private int costOfTheVehicle;
    private static int vehiclesCreated;
    
    public Sprinter(String model, int peopleCanTravelStandUp, int costOfTheVehicle, int amountOfSeats) {
        super(model);
        this.costOfTheVehicle= costOfTheVehicle;
        this.peopleCanTravelStandUp = peopleCanTravelStandUp;
        this.amountOfSeats = amountOfSeats;
        calculateCostOfMaintenance();
    }

    @Override 
    public void showDetailedVehicle() {
        super.showDetailedVehicle();
        System.out.print("\t\tCuenta con "+ getAmountOfSeats()+" asientos\n");
        System.out.print("\t\t"+getPeopleCanTravelStandUp()+" personas pueden viajar de pie\n");
        System.out.print("\t\tEl costo del vehículo es: "+getCostOfTheVehicle()+"\n\n");
    }

    @Override
    public String generateID() {
        String aux;
        vehiclesCreated++;
        aux = String.format("%06d", vehiclesCreated); 
        return "SPR-"+aux;
    }

    @Override
    public void calculateCostOfMaintenance() {
        int cost = 250 + (10* getAmountOfSeats())+(2*getPeopleCanTravelStandUp())+(int)(getCostOfTheVehicle()*0.05);
        setYearlyCostOfMaintenance(cost);
    }
    @Override
    public int obtainMonthlyCleaningCost() {
        return 5* getAmountOfSeats()+(int)((100+2*getPeopleCanTravelStandUp())/10);
    }

    public int getAmountOfSeats() { return amountOfSeats; }
    public void setAmountOfSeats(int amountOfSeats) { this.amountOfSeats = amountOfSeats; }

    public int getPeopleCanTravelStandUp() { return peopleCanTravelStandUp; }
    public void setPeopleCanTravelStandUp(int peopleCanTravelStandUp) { this.peopleCanTravelStandUp = peopleCanTravelStandUp;}

    public int getCostOfTheVehicle() { return costOfTheVehicle; }
    public void setCostOfTheVehicle(int costOfTheVehicle) { this.costOfTheVehicle = costOfTheVehicle; }

    public static int getVehiclesCreated() { return vehiclesCreated; }

    public static void restoreVehiclesCreated(int count) {
        vehiclesCreated = Math.max(vehiclesCreated, count);
    }
}
