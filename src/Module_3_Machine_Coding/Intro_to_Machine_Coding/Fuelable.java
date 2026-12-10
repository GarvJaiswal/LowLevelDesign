package Module_3_Machine_Coding.Intro_to_Machine_Coding;

/** Only vehicles that can take fuel implement this, so refuel() can't even be called on the others. */
public interface Fuelable {
    void refuel();
}
