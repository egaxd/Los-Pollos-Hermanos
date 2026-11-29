package model.vehicle;

import model.vehicle.Interfaces.PersonalVehicle;

public class SUV extends Vehicle implements PersonalVehicle{
    private int amoutOfSeats;
    private int costOfTheVehicle;
    private int maxSpeed;
    private static int vehiclesCreated;

    public SUV (String modelo, int amoutOfSeats, int maxSpeed, int costOfTheVehicle){
        this.amoutOfSeats=amoutOfSeats;
        this.maxSpeed=maxSpeed;
        this.costOfTheVehicle = costOfTheVehicle;
        super(modelo);
    }
    @Override 
    public void showDetailedVehicle(){
        super.showDetailedVehicle();
        System.out.println("\tCuenta con "+getAmoutOfSeats()+" asientos");
        System.out.println("\tLa velocidad máxima es: "+getMaxSpeed()+" [km/h]");
        System.out.println("\tEl costo del vehículo es: "+getCostOfTheVehicle());
    }

    @Override
    public void calculateCostOfMaintenance(){
        int cost =  +(int)(getCostOfTheVehicle()*0.02 + Math.pow(1.1,maxSpeed/220.0 ));
        setYearlyCostOfMaintenace(cost);
    }
    @Override
    public String generateID(){
            String aux;
            vehiclesCreated++;
            aux = String.format("%06d", vehiclesCreated); 
            return "SUV-"+aux;
        }
    @Override
    public double calculatePersonalInsuranceCost() {
    
    double baseRate = this.costOfTheVehicle * 0.035;
    double speedSurcharge = (this.maxSpeed > 180) ? baseRate * 0.15 : 0.0;
    double passengerCoverage = this.amoutOfSeats * 45.0;
    return baseRate + speedSurcharge + passengerCoverage;
    }
    public int getAmoutOfSeats() {
        return amoutOfSeats;
    }
    public void setAmoutOfSeats(int amoutOfSeats) {
        this.amoutOfSeats = amoutOfSeats;
    }
    public int getCostOfTheVehicle() {
        return costOfTheVehicle;
    }
    public void setCostOfTheVehicle(int costOfTheVehicle) {
        this.costOfTheVehicle = costOfTheVehicle;
    }
    public int getMaxSpeed() {
        return maxSpeed;
    }
    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }
    public static int getVehiclesCreated() {
        return vehiclesCreated;
    }

    
    
}