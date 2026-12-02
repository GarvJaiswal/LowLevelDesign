package Module_2_Design_Patterns.Class_6_Adapter_Facade.Adapter_Facade_Logging;
/** Target interface: what our log service wants every destination to look like. */
public interface LogSink {
    String name();

    void write(LogLevel level, String message);
}