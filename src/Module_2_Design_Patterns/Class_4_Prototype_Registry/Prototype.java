package Module_2_Design_Patterns.Class_4_Prototype_Registry;

/**
 * Anything that can be copied implements this. The client calls clone() without knowing
 * the concrete class -- each class copies its own fields.
 */
public interface Prototype<T> {
    T clone();
}