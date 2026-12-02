package DSA_oriented;
import java.util.*;
public class Linear_Probing {
    static final int SIZE = 13;
    static int[] hashTable = new int[SIZE];
    static int hashFunction(int x) {
        return x % SIZE;
    }
    static void insertEle(int x) {
        int index = hashFunction(x);
        int start = index;
        while(hashTable[index]!=-1){
            index = (index +1)%SIZE;
            if(index == start){
                System.out.println("Hash table is full");
                return;
            }
        }
        hashTable[index] =x;
        System.out.println("Successfully inserted");
    }
    static void deleteEle(int x) {
        int index =  hashFunction(x);
        int start = index;
        while(hashTable[index]!=x){
            index = (index+1)%SIZE;
            if(index == start){
                System.out.println("Element not found");
                return;
            }
        }
        hashTable[index] =-1;
        System.out.println("Succesfully deleted");

        // write logic here
    }
    static void searchEle(int x) {
        int index = hashFunction(x);
        int start = index;
        while(hashTable[index]!=x){
            index = (index+1)%SIZE;
            if(start == index){
                System.out.println("not  found");
                return;
            }
        }
        System.out.println("Eleemnt found");
        // write logic here
    }
    static void print() {
        for(int i =0;i<SIZE;i++){
            System.out.println("["+i+"]=>"+hashTable[i]);
        }
        // write logic here
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize hash table with -1
        for (int i = 0; i < SIZE; i++) {
            hashTable[i] = -1;
        }

        while (true) {

            System.out.println("1.Insert 2.Delete 3.Search 4.Print 5.Exit");
            System.out.print("Enter your option : ");

            int op = sc.nextInt();

            switch (op) {

                case 1:
                    System.out.print("Enter an element to be inserted : ");
                    int x1 = sc.nextInt();
                    insertEle(x1);
                    break;

                case 2:
                    System.out.print("Enter an element to be deleted : ");
                    int x2 = sc.nextInt();
                    deleteEle(x2);
                    break;

                case 3:
                    System.out.print("Enter an element to be searched : ");
                    int x3 = sc.nextInt();
                    searchEle(x3);
                    break;

                case 4:
                    print();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}