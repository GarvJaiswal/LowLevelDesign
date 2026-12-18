package Module_3_Machine_Coding.Project_2_ParkingLot.services;


import Module_3_Machine_Coding.Project_2_ParkingLot.models.Bill;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.Payment;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.PaymentMode;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.PaymentStatus;
import Module_3_Machine_Coding.Project_2_ParkingLot.payment.PaymentGateway;

/**
 * Settles bills, possibly in several parts. CASH succeeds at the gate; UPI goes through the
 * PaymentGateway (an adapter over the third-party provider). Every attempt is recorded on the bill.
 */
public class PaymentService {
    private final PaymentGateway onlineGateway;
    private int nextPayment = 1;

    public PaymentService(PaymentGateway onlineGateway) {
        this.onlineGateway = onlineGateway;
    }

    public Payment pay(Bill bill, int amount, PaymentMode mode, String paidBy) {
        if (amount <= 0) {
            throw new IllegalArgumentException("a payment must be more than Rs 0");
        }
        if (amount > bill.getAmountDue()) {
            throw new IllegalArgumentException("Rs " + amount + " is more than the Rs " + bill.getAmountDue()
                    + " due on " + bill.getBillNumber());
        }
        PaymentStatus status = switch (mode) {
            case CASH -> PaymentStatus.SUCCESS;
            case UPI -> onlineGateway.pay(bill.getBillNumber(), amount, paidBy);
            case CREDIT_CARD -> null;
            case DEBIT_CARD -> null;
        };
        Payment payment = new Payment(String.format("P-%03d", nextPayment++), status, amount, mode, paidBy);
        bill.addPayment(payment);
        return payment;
    }
}