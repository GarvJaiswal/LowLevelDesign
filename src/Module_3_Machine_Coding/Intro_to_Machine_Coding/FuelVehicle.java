package Module_3_Machine_Coding.Intro_to_Machine_Coding;

/** FuelVehicle ──▷ Vehicle, FuelVehicle ┄┄▷ Fuelable, FuelVehicle ◆── FuelTank. */
public class FuelVehicle extends Vehicle implements Fuelable {
    private final FuelTank tank;

    public FuelVehicle(String name, String brand, long cost, VehicleType type, TransmissionType transmission,
                       String fuelType, double tankLitres) {
        super(name, brand, cost, type, transmission);
        this.tank = new FuelTank(fuelType, tankLitres, tankLitres * 0.1);
        //composition no FuelVehicle means no FuelTank
    }

    @Override
    public void refuel() {
        tank.fill();
        System.out.println("  " + getName() + " refuelled: " + tank);
    }

    public void drive(double litres) {
        tank.use(litres);
    }

    @Override
    protected boolean hasEnergy() {
        return !tank.isEmpty();
    }

    @Override
    protected String energyStatus() {
        return tank + (tank.onReserve() ? ", on reserve" : "");
    }
}
