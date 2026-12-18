package Module_3_Machine_Coding.Project_2_ParkingLot.FeeCalculationStrategy;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.Token;

import java.time.LocalDateTime;

/** How much a stay costs, in whole rupees. Swappable while the lot runs (normal days, event days, ...). */
public interface FeeCalculationStrategy {
    int calculateFee(Token token, LocalDateTime exitTime);
}