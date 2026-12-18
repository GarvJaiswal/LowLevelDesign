package Module_3_Machine_Coding.Project_2_ParkingLot.payment;

import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.PaymentStatus;

/** What our system expects from any online payment provider. Providers are plugged in through adapters. */
public interface PaymentGateway {
    PaymentStatus pay(String billNumber, int amount, String paidBy);
}
