package Module_2_Design_Patterns.Class_9_UML_Diagrams.ClassDiagram;

/**
 * UML:
 *   ┌────────────────────────────────┐
 *   │         <<interface>>          │
 *   │            Payable             │
 *   ├────────────────────────────────┤
 *   │ + pay(amount: double): boolean │
 *   └────────────────────────────────┘
 */
public interface Payable {
    boolean pay(double amount);
}