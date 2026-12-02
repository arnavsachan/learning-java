package DSA_oriented;
import java.util.*;
public class double_hashing {
        static final int SIZE = 13;
        static final int PRIME = 7;

        static int[] hashTable = new int[SIZE];

        static int hash1(int x) {
            return x % SIZE;
        }

        static int hash2(int x) {
            return PRIME - (x % PRIME);
        }

        static void insertEle(int x) {
            int i =1;
            int index = hash1(x);
            int start = index;
            while(hashTable[index]!=-1){
                index = (start +i*hash2(x))%SIZE;
                i++;
                if(index == start){
                    System.out.println("full");
                    return;
                }

            }
            hashTable[index] =x;
            System.out.println("Succesfully");

        }

        static void deleteEle(int x) {
            int i =1;
            int index = hash1(x);
            int start = index;
            while(hashTable[index] != x){
                index= (index+i*hash2(x))%SIZE;
                i++;
                if(start == index){
                    System.out.println("not found");
                    return;
                }
            }

            hashTable[index] =-1;
            System.out.println("deleted");
        }

        static void searchEle(int x) {
            int i =1;
            int index = hash1(x);
            int start = index;
            while(hashTable[index]!=x){
                index = (index + i*hash2(x))%SIZE;
                i++;
                if(index == start){
                    System.out.println("not found");
                    return;
                }
            }
            System.out.println("found");


        }static void print() {
            for(int i =0;i<SIZE;i++) {
                if (hashTable[i] != -1) {
                    System.out.println("[" + i + "]=>" + hashTable[i]);
                }
            }


        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Initialize hash table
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

