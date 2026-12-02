package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer.ExampleFromFacade;

/** Subsystem: inventory. */
public class WarehouseManagementService {
    public void updateInventory(String itemId) {
        System.out.println("  [Warehouse] Updating inventory for item " + itemId);
    }
}