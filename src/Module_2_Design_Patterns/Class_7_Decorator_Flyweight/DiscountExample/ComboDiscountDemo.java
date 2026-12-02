package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.DiscountExample;


/**
 * AI Corner: "if the order has both Mocha and Whip, apply a 10% discount on the total".
 * Compares a type-based check (walk the decorator chain) with a description-based one.
 */
public class ComboDiscountDemo {

    /** What an AI often suggests: look for words in the description. */
    static boolean comboByDescription(Beverage beverage) {
        String d = beverage.description();
        return d.contains("Mocha") && d.contains("Whip");
    }

    static void show(String label, Beverage beverage) {
        Beverage priced = new Drinks.ComboDiscount(beverage);
        System.out.println("  " + label);
        System.out.println("    " + priced.description() + " -> Rs." + priced.cost());
        System.out.println("    combo by type: " + (beverage.contains(Drinks.Mocha.class) && beverage.contains(Drinks.Whip.class))
                + ", combo by description: " + comboByDescription(beverage));
    }

    public static void main(String[] args) {
        System.out.println("=== Combo discount wrapped outermost ===");
        show("Espresso + Mocha + Whip", new Drinks.Whip(new Drinks.Mocha(new Drinks.Espresso())));
        show("Espresso + Whip + Mocha (order doesn't matter)", new Drinks.Mocha(new Drinks.Whip(new Drinks.Espresso())));
        show("Espresso + Mocha only", new Drinks.Mocha(new Drinks.Espresso()));

        System.out.println("\n=== Where checking the description goes wrong ===");
        show("Mochaccino + Whip (no Mocha add-on!)", new Drinks.Whip(new Drinks.Mochaccino()));
        System.out.println("  -> the description check gives a discount it shouldn't; the type check doesn't");
    }
}