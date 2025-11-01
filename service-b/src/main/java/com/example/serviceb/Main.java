package src.main.java.com.example.serviceb;

import java.time.Duration;
import java.time.Instant;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("[Service B] Starting...");
        Instant t0 = Instant.now();

        // Delay ~5–9 seconds before deciding to fail or run, to trigger a state change
        int delaySec = (int) (Math.random() * 5) + 5;
        for (int i = 1; i <= delaySec; i++) {
            Thread.sleep(1000);
            System.out.printf("[Service B] Initializing... %d/%d sec\n", i, delaySec);
        }

        boolean shouldFail = Boolean.parseBoolean(System.getenv().getOrDefault("SERVICEB_FAIL", "true"));
        if (shouldFail) {
            System.out.println("[Service B] Simulating startup failure (exit code 1).");
            // Non‑zero exit causes a FAILED state in the Services tool window
            System.exit(1);
            return;
        }

        System.out.println("[Service B] Started successfully. Running.");
        int heartbeat = 0;
        while (true) {
            System.out.printf("[Service B] Heartbeat %d (uptime %ds)\n", ++heartbeat,
                    Duration.between(t0, Instant.now()).toSeconds());
            Thread.sleep(2000);
        }
    }
}
