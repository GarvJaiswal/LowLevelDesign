package Module_3_Machine_Coding.Project_2_ParkingLot.controllers;


import Module_3_Machine_Coding.Project_2_ParkingLot.models.*;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.PaymentMode;
import Module_3_Machine_Coding.Project_2_ParkingLot.services.BillService;
import Module_3_Machine_Coding.Project_2_ParkingLot.services.PaymentService;
import Module_3_Machine_Coding.Project_2_ParkingLot.services.TokenService;

/** The client (here, a hard-coded main) talks only to the controller; the services do the work. */
public class ParkingLotController {
    private final ParkingLot parkingLot;
    private final TokenService tokenService;
    private final BillService billService;
    private final PaymentService paymentService;

    public ParkingLotController(ParkingLot parkingLot, TokenService tokenService, BillService billService,
                                PaymentService paymentService) {
        this.parkingLot = parkingLot;
        this.tokenService = tokenService;
        this.billService = billService;
        this.paymentService = paymentService;
    }

    public Token enter(Vehicle vehicle, Gate entryGate) {
        return tokenService.issueToken(parkingLot, vehicle, entryGate);
    }

    public Bill exit(String tokenNumber, Gate exitGate) {
        return billService.generateBill(parkingLot, tokenNumber, exitGate);
    }

    public Payment pay(String billNumber, int amount, PaymentMode mode, String paidBy) {
        return paymentService.pay(billService.getBill(billNumber), amount, mode, paidBy);
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }
}