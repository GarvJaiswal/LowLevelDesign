package Module_3_Machine_Coding.Intro_to_Machine_Coding;

/** ElectricVehicle ──▷ Vehicle, ElectricVehicle ┄┄▷ Chargeable, ElectricVehicle ◆── Battery (built in). */
public class ElectricVehicle extends Vehicle implements Chargeable {
    private final Battery battery;

    public ElectricVehicle(String name, String brand, long cost, VehicleType type, double batteryKwh) {
        super(name, brand, cost, type, TransmissionType.AUTOMATIC);
        this.battery = new Battery(name + "-pack", batteryKwh);
    }

    @Override
    public void recharge() {
        battery.chargeFully();
        System.out.println("  " + getName() + " recharged: " + battery);
    }

    @Override
    protected boolean hasEnergy() {
        return !battery.isEmpty();
    }

    @Override
    protected String energyStatus() {
        return battery.toString();
    }
}
