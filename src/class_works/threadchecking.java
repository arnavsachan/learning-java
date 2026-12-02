package class_works;

class mythread2 extends Thread {
    @Override
    public void run() {
        int i = 0;

        while (i < 10) {
            System.out.println("sad");

            try {
                Thread.sleep(1000);
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }

            i++;
        }
    }
}

class mythread extends Thread {
    @Override
    public void run() {
        int i = 0;

        while (i < 10) {
            System.out.println("Happy");

            try {
                Thread.sleep(1000);
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }

            i++;
        }
    }
}

public class threadchecking {
    public static void main(String[] args) {

        Thread t1 = new mythread();
        Thread t2 = new mythread2();

        t1.start();
        t2.start();
    }
}