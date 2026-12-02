package class_works;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.*;

public class GameTest{
    public static class GameScoreManager{
        TreeSet<Integer> abc = new TreeSet<>(Collections.reverseOrder());
        void addScore(int num){
            abc.add(num);
        }
        void displayScores(){
            Iterator<Integer> it = abc.iterator();
            while(it.hasNext()){
                System.out.println(it.next());
            }
        }
    }
    static void main(String[] args) {
        GameScoreManager manager = new GameScoreManager();

        manager.addScore(850);
        manager.addScore(920);
        manager.addScore(780);
        manager.addScore(950);
        manager.addScore(920);
        manager.addScore(850);
        manager.addScore(990);

        System.out.println("Unique scores in descending order:");

        manager.displayScores();

    }
}
