package src.multithreading;

/**
 * ============================================
 *  LESSON 1: Multithreading
 * ============================================
 * 
 * Java has built-in threading (unlike JS which is single-threaded).
 * Similar to C++ std::thread but more integrated.
 * 
 * Two ways to create threads:
 * 1. Extend Thread class
 * 2. Implement Runnable interface (preferred)
 */
public class Multithreading {

    // ──────────────────────────────────────
    // WAY 1: Extend Thread class
    // ──────────────────────────────────────
    static class MyThread extends Thread {
        private String name;

        public MyThread(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                System.out.println("  " + name + " - count: " + i);
                try {
                    Thread.sleep(100);  // Sleep 100ms
                } catch (InterruptedException e) {
                    System.out.println(name + " interrupted!");
                }
            }
        }
    }

    // ──────────────────────────────────────
    // WAY 2: Implement Runnable (preferred!)
    // ──────────────────────────────────────
    static class MyRunnable implements Runnable {
        private String name;

        public MyRunnable(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                System.out.println("  " + name + " - count: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println(name + " interrupted!");
                }
            }
        }
    }

    // ──────────────────────────────────────
    // SHARED RESOURCE (for synchronization demo)
    // ──────────────────────────────────────
    static class Counter {
        private int count = 0;

        // Without synchronized: race condition!
        // With synchronized: only one thread at a time
        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    // ──────────────────────────────────────
    // MAIN
    // ──────────────────────────────────────
    public static void main(String[] args) throws InterruptedException {

        // --- Way 1: Extend Thread ---
        System.out.println("=== Extending Thread ===");
        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");
        t1.start();  // start() creates new thread and calls run()
        t2.start();  // ⚠️ Don't call run() directly — that runs on main thread!
        t1.join();   // Wait for t1 to finish
        t2.join();   // Wait for t2 to finish
        System.out.println("Both threads finished!\n");

        // --- Way 2: Implement Runnable ---
        System.out.println("=== Implementing Runnable ===");
        Thread t3 = new Thread(new MyRunnable("Runnable-A"));
        Thread t4 = new Thread(new MyRunnable("Runnable-B"));
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println("Both runnables finished!\n");

        // --- Way 3: Lambda (shortest!) ---
        System.out.println("=== Lambda Thread ===");
        Thread t5 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println("  Lambda thread: " + i);
            }
        });
        t5.start();
        t5.join();

        // ──────────────────────────────────────
        // THREAD INFO
        // ──────────────────────────────────────
        System.out.println("\n=== Thread Info ===");
        Thread main = Thread.currentThread();
        System.out.println("Current thread: " + main.getName());
        System.out.println("Thread ID: " + main.getId());
        System.out.println("Priority: " + main.getPriority());
        System.out.println("Is alive: " + main.isAlive());

        // ──────────────────────────────────────
        // SYNCHRONIZATION (preventing race conditions)
        // ──────────────────────────────────────
        System.out.println("\n=== Synchronization ===");
        Counter counter = new Counter();

        // Create 100 threads, each incrementing 1000 times
        Thread[] threads = new Thread[100];
        for (int i = 0; i < 100; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
            threads[i].start();
        }

        // Wait for all threads
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Expected: 100000");
        System.out.println("Actual:   " + counter.getCount());
        // With 'synchronized': always 100000
        // Without 'synchronized': random smaller number (race condition!)

        /*
         * ══════════════════════════════════════
         * KEY CONCEPTS:
         * ══════════════════════════════════════
         * start()        → creates new thread and calls run()
         * run()          → the code the thread executes
         * join()         → wait for thread to finish
         * sleep(ms)      → pause thread
         * synchronized   → lock (one thread at a time)
         * volatile       → variable visible to all threads
         * 
         * THREAD STATES:
         * NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED
         * 
         * For production code, use:
         * - ExecutorService (thread pools)
         * - CompletableFuture (async operations)
         * - java.util.concurrent package
         */
    }
}
