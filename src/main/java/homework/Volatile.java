package homework;

public class Volatile {
    private static volatile boolean stop = false;

    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            long counter = 0;
            while (!stop) {
                counter++;
            }
            System.out.println("Thread stopped. Results: " + counter);
        });
        worker.start();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
        stop = true;
        System.out.println("Flag = true");
        try {
            worker.join();
        } catch (InterruptedException e1) {
            System.out.println("Thread interrupted");
        }
        System.out.println("Main thread has finished");
    }
}

