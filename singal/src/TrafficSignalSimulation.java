import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TrafficSignalSimulation {

    static final int GREEN_DURATION_MS = 4000;   // green light duration
    static final int YELLOW_DURATION_MS = 2000;  // yellow light duration
    static final int CYCLES = 3;                 // full cycles per direction
    static final String[] DIRECTIONS = {"NORTH", "SOUTH", "EAST", "WEST"};

    // ANSI colors for nicer console output
    static final String RED = "\u001B[91m";
    static final String YELLOW = "\u001B[93m";
    static final String GREEN = "\u001B[92m";
    static final String RESET = "\u001B[0m";

    // Shared synchronization primitives
    static final Lock intersectionLock = new ReentrantLock(); // fair-ish mutual exclusion
    static final Object printLock = new Object();              // keeps console output tidy
    static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    /** Thread-safe, timestamped, colorized console logging. */
    static void log(String direction, String state, String extra) {
        String color;
        switch (state) {
            case "GREEN":  color = GREEN;  break;
            case "YELLOW": color = YELLOW; break;
            default:       color = RED;    break;
        }
        String ts = LocalTime.now().format(TIME_FMT);
        synchronized (printLock) {
            System.out.printf("[%s] %-6s -> %s%-6s%s %s%n",
                    ts, direction, color, state, RESET, extra);
        }
    }

    /** One traffic signal (thread) for a single direction of the intersection. */
    static class TrafficSignal extends Thread {
        private final String direction;
        private final int cycles;

        TrafficSignal(String direction, int cycles) {
            super(direction);
            this.direction = direction;
            this.cycles = cycles;
        }

        @Override
        public void run() {
            try {
                for (int cycle = 1; cycle <= cycles; cycle++) {
                    // Wait for the intersection to be free
                    log(direction, "RED🍎", "(waiting for green, cycle " + cycle + "/" + cycles + ")");

                    intersectionLock.lock();
                    try {
                        // We now own the intersection: GREEN, then YELLOW.
                        log(direction, "GREEN🤢", "(cars moving)");
                        Thread.sleep(GREEN_DURATION_MS);

                        log(direction, "YELLOW🚕", "(prepare to stop)");
                        Thread.sleep(YELLOW_DURATION_MS);
                    } finally {
                        intersectionLock.unlock();
                    }

                    // Lock released: back to RED while others take their turn.
                    // Small random gap so threads don't line up in lockstep.
                    long gap = 500 + (long) (Math.random() * 1000);
                    Thread.sleep(gap);
                }
                log(direction, "RED", "(finished all cycles, signal offline)");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log(direction, "RED", "(interrupted, shutting down)");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=".repeat(60));
        System.out.println(" Traffic Signal Simulation - 4-Way Intersection (Threaded)");
        System.out.println("=".repeat(60));
        System.out.println("Directions: " + String.join(", ", DIRECTIONS));
        System.out.println("Each signal: GREEN " + (GREEN_DURATION_MS / 1000) + "s -> YELLOW "
                + (YELLOW_DURATION_MS / 1000) + "s, " + CYCLES + " cycles\n");

        TrafficSignal[] signals = new TrafficSignal[DIRECTIONS.length];
        for (int i = 0; i < DIRECTIONS.length; i++) {
            signals[i] = new TrafficSignal(DIRECTIONS[i], CYCLES);
        }

        long start = System.currentTimeMillis();
        for (TrafficSignal s : signals) {
            s.start();
        }
        for (TrafficSignal s : signals) {
            s.join();
        }
        double elapsed = (System.currentTimeMillis() - start) / 1000.0;

        System.out.println("\n" + "=".repeat(60));
        System.out.printf("Simulation complete in %.1f seconds.%n", elapsed);
        System.out.println("=".repeat(60));
    }
}
