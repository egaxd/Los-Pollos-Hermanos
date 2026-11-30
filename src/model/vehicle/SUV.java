package model.vehicle;

import model.vehicle.Interfaces.PersonalVehicle;

public class SUV extends Vehicle implements PersonalVehicle{
    private int amountOfSeats;
    private int costOfTheVehicle;
    private int maxSpeed;
    private static int vehiclesCreated;

    public SUV (String modelo, int amountOfSeats, int maxSpeed, int costOfTheVehicle){
        this.amountOfSeats = amountOfSeats;
        this.maxSpeed=maxSpeed;
        this.costOfTheVehicle = costOfTheVehicle;
        super(modelo);
    }

    @Override 
    public void showDetailedVehicle() {
        super.showDetailedVehicle();
        System.out.print("\t\tCuenta con "+ getAmountOfSeats()+" asientos\n");
        System.out.print("\t\tLa velocidad máxima es: "+getMaxSpeed()+" [km/h]\n");
        System.out.print("\t\tEl costo del vehículo es: "+getCostOfTheVehicle()+"\n\n");
    }

    @Override
    public void calculateCostOfMaintenance() {
        int cost =  +(int)(getCostOfTheVehicle()*0.02 + Math.pow(1.1,maxSpeed/220.0 ));
        setYearlyCostOfMaintenance(cost);
    }

    @Override
    public String generateID() {
            String aux;
            vehiclesCreated++;
            aux = String.format("%06d", vehiclesCreated); 
            return "SUV-"+aux;
    }

    @Override
    public double calculatePersonalInsuranceCost() {
        double baseRate = this.costOfTheVehicle * 0.035;
        double speedSurcharge = (this.maxSpeed > 180) ? baseRate * 0.15 : 0.0;
        double passengerCoverage = this.amountOfSeats * 45.0;

        return baseRate + speedSurcharge + passengerCoverage;
    }

    public int getAmountOfSeats() { return amountOfSeats; }
    public void setAmountOfSeats(int amountOfSeats) { this.amountOfSeats = amountOfSeats; }

    public int getCostOfTheVehicle() { return costOfTheVehicle; }
    public void setCostOfTheVehicle(int costOfTheVehicle) { this.costOfTheVehicle = costOfTheVehicle; }

    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) { this.maxSpeed = maxSpeed; }

    public static int getVehiclesCreated() { return vehiclesCreated; }

    public static void restoreVehiclesCreated(int count) {
        vehiclesCreated = Math.max(vehiclesCreated, count);
    }
}
