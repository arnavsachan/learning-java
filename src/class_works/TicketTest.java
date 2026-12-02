package class_works;
import java.util.*;
class ticketCounter implements Runnable{
        int availableticket =3;
        public synchronized void bookticket(){
            if(availableticket>0){
                System.out.println(Thread.currentThread().getName()+" sold ticket number "+availableticket);
                availableticket--;
            }
            else{
                System.out.println(Thread.currentThread().getName()+"no ticket availabel");


            }

        }
        @Override
    public void run(){
            while (true) {
                bookticket();

                if (availableticket <= 0) {
                    break;
                }
            }
    }
}
public class TicketTest {
    public static void main(String[] args) {
        ticketCounter counter = new ticketCounter();
        Thread t1  = new Thread(counter,"counter1");
        Thread t2 = new Thread(counter,"counter 2");
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
    }

}
