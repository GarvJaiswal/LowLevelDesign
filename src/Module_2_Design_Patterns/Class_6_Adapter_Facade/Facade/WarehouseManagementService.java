package Module_2_Design_Patterns.Class_6_Adapter_Facade.Facade;


/** Subsystem: inventory. */
public class WarehouseManagementService {
    public void updateInventory(String itemId) {
        System.out.println("  [Warehouse] Updating inventory for item " + itemId);
    }
}