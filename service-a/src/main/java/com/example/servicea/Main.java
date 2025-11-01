package src.main.java.com.example.servicea;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("[Service A] Starting...");
        Instant t0 = Instant.now();

        // Simulate variable startup time between 8–12 seconds
        int delaySec = ThreadLocalRandom.current().nextInt(8, 13);
        for (int i = 1; i <= delaySec; i++) {
            Thread.sleep(1000);
            System.out.printf("[Service A] Initializing... %d/%d sec\n", i, delaySec);
        }

        System.out.println("[Service A] Started successfully. Running.");

        // Keep running so that we have a long‑lived service in the Services tool window
        // Press the Stop button in the IDE to terminate.
        int heartbeat = 0;
        while (true) {
            System.out.printf("[Service A] Heartbeat %d (uptime %ds)\n", ++heartbeat,
                    Duration.between(t0, Instant.now()).toSeconds());
            Thread.sleep(2000);
        }
    }
}
