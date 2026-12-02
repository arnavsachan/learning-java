package class_works;

import java.util.LinkedList;
import java.util.*;

class BoardingQueue{
    Queue<String> queue = new LinkedList<>();
    void addpassenger(String name){
        queue.offer(name);

    }
    void boardPassenger(){
        System.out.println("passenger removed = "+queue.peek());
        queue.poll();
    }
    void displayQueue(){
        System.out.println("Passenger waiting:" +queue);
    }

}
public class AirportTest {
    public static void main(String[] args) {
        BoardingQueue queue = new BoardingQueue();
        queue.addpassenger("Rahul");
        queue.addpassenger("Aman");
        queue.addpassenger("Priya");

        queue.displayQueue();

        queue.boardPassenger();

        queue.displayQueue();


    }


}
