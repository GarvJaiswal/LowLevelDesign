package Module_2_Design_Patterns.Class_6_Adapter_Facade.Adapter;
/**
 * Target interface: the contract PhonePe wants to work with.
 * Every bank's own API is adapted to this through an Adapter.
 */
public interface BankAPI {
    void send(String accountNumber, double amount);
    double checkBalance(String accountNumber);
}