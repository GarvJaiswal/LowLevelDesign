package Module_2_Design_Patterns.Class_6_Adapter_Facade.Adapter_Facade_Logging;


import java.util.List;

/**
 * Adapter + Facade together: a single centralized log service writing to Splunk,
 * Databricks and a file. Adapters make the three vendors look the same;
 * the facade gives the app one simple call.
 */
public class LoggingDemo {
    public static void main(String[] args) {
        ThirdPartyLogClients.SplunkClient splunk = new ThirdPartyLogClients.SplunkClient();
        ThirdPartyLogClients.FileAppender file = new ThirdPartyLogClients.FileAppender();
        LogFacade log = new LogFacade(List.of(
                new LogAdapters.SplunkLogAdapter(splunk),
                new LogAdapters.DatabricksLogAdapter(new ThirdPartyLogClients.DatabricksClient()),
                new LogAdapters.FileLogAdapter(file)));

        System.out.println("=== 1. One call, three destinations ===");
        log.info("User rehber logged in");

        System.out.println("\n=== 2. Sensitive data is masked once, in the facade ===");
        log.warn("Payment retry for card 4111111111111111");

        System.out.println("\n=== 3. Splunk goes down -- the others still get the log ===");
        splunk.setDown(true);
        log.error("Order ORD-1001 failed to ship");

        System.out.println("\n  lines written to file: " + file.lineCount());
    }
}