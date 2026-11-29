package model.vehicle;

import model.vehicle.Interfaces.EmployedVehicle;

public class Sprinter extends Vehicle implements EmployedVehicle{
    private int amoutOfSeats;
    private int peopleCanTravelStandUp;
    private int costOfTheVehicle;
    private static int vehiclesCreated;
    
    public Sprinter(String model, int peopleCanTravelStandUp, int costOfTheVehicle, int amoutOfSeats){
        this.costOfTheVehicle= costOfTheVehicle;
        this.peopleCanTravelStandUp = peopleCanTravelStandUp;
        this.amoutOfSeats = amoutOfSeats;
        super(model);
    }

    @Override 
    public void showDetailedVehicle(){
        super.showDetailedVehicle();
        System.out.println("\tCuenta con "+getAmoutOfSeats()+" asientos");
        System.out.println("\t"+getPeopleCanTravelStandUp()+" personas pueden viajar de pie");
        System.out.println("\tEl costo del vehículo es: "+getCostOfTheVehicle());
    }


    @Override
    public String generateID(){
        String aux;
        vehiclesCreated++;
        aux = String.format("%06d", vehiclesCreated); 
        return "SPR-"+aux;
    }
    @Override
    public void calculateCostOfMaintenance(){
        int cost = 250 + (10*getAmoutOfSeats())+(2*getPeopleCanTravelStandUp())+(int)(getCostOfTheVehicle()*0.05);
        setYearlyCostOfMaintenace(cost);
    }
    @Override
    public int obtainMonthyCleaningCost(){
        return 5*getAmoutOfSeats()+(int)((100+2*getPeopleCanTravelStandUp())/10);
    }

    public int getAmoutOfSeats() {
        return amoutOfSeats;
    }
    public void setAmoutOfSeats(int amoutOfSeats) {
        this.amoutOfSeats = amoutOfSeats;
    }
    public int getPeopleCanTravelStandUp() {
        return peopleCanTravelStandUp;
    }
    public void setPeopleCanTravelStandUp(int peopleCanTravelStandUp) {
        this.peopleCanTravelStandUp = peopleCanTravelStandUp;
    }
    public int getCostOfTheVehicle() {
        return costOfTheVehicle;
    }
    public void setCostOfTheVehicle(int costOfTheVehicle) {
        this.costOfTheVehicle = costOfTheVehicle;
    }

    public int getVehiclesCreated() {
        return vehiclesCreated;
    }

    
    
    
}
