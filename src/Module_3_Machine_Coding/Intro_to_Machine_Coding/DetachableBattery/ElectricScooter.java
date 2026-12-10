package Module_3_Machine_Coding.Intro_to_Machine_Coding.DetachableBattery;

import Module_3_Machine_Coding.Intro_to_Machine_Coding.*;

/**
 * A detachable battery: it's created outside the scooter, passed in, and can be swapped out and put
 * into another scooter. The battery exists independently of any one scooter -> aggregation:
 *
 *   ElectricScooter ◇──── Battery
 */
public class ElectricScooter extends Vehicle implements Chargeable {
    private Battery battery;

    public ElectricScooter(String name, String brand, long cost, Battery battery) {
        super(name, brand, cost, VehicleType.BIKE, TransmissionType.AUTOMATIC);
        this.battery = battery;
    }

    /** Hands the old battery back (it lives on) and takes a fresh one. */
    public Battery swapBattery(Battery fresh) {
        Battery old = battery;
        battery = fresh;
        System.out.println("  " + getName() + ": swapped out " + old.getId() + ", now running on " + fresh);
        return old;
    }

    public void ride(double kwh) {
        battery.use(kwh);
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
