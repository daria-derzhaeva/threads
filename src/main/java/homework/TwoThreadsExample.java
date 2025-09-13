package homework;

public class TwoThreadsExample {
    public static void main(String[] args) {
        Runnable taskA = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("A");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted");
                }
            }
        };

        Runnable taskB = () -> {
            for (int a = 0; a < 5; a++) {
                System.out.println("B");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException c) {
                    System.out.println("Thread interrupted");
                }
            }
        };
        Thread threadOne = new Thread(taskA);
        threadOne.start();
        Thread threadTwo = new Thread(taskB);
        threadTwo.start();
    }

}
