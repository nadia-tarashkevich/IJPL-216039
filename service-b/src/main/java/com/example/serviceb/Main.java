package src.main.java.com.example.serviceb;

import java.time.Duration;
import java.time.Instant;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("[Service B] Starting...");
        Instant t0 = Instant.now();

        // Normal runtime: no intentional failures here. Build failure is handled at compile-time now.
        System.out.println("[Service B] Started successfully. Running.");
        int heartbeat = 0;
        while (true) {
            System.out.printf("[Service B] Heartbeat %d (uptime %ds)\n", ++heartbeat,
                    Duration.between(t0, Instant.now()).toSeconds());
            Thread.sleep(2000);
        }
    }
}
