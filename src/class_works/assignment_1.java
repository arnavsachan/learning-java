package class_works;

import java.util.*;
public class assignment_1 {
    static void main(String[] args) {
        Question_1();
        Question_2();
        Question_3();
        Question_4();

    }
    private static void Question_1() {
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter number a");
        int a = sc.nextInt();
        System.out.println("Enter number b");
        int b = sc.nextInt();
        System.out.println("Enter number c");
        int c = sc.nextInt();
        int max =Integer.MIN_VALUE;
        if(a>b && a>c){
            max =a;
        }
        else if(b>a && b>c){
            max =b;
        }

        else {
            max= c;
        }
        System.out.println(max);

    }
    private static void Question_2() {
        int sum =0;
        int count =1;
        for(int i =1;i<=100;i+=2){
            sum+=i;
            count++;
        }
        System.out.println(sum);
        System.out.println(count);
    }
    private static void Question_3() {
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            max = Math.max(max,arr[i]);
            min1 = Math.min(min1,arr[i]);
        }
        System.out.println(max);
        System.out.println(min1);
    }
    private static void Question_4() {

        Scanner sc = new Scanner(System.in);
        String str =  sc.nextLine();
        String[] words = str.trim().split("\\s+");

        int n = words.length;
        System.out.println("no of words" + n);

        StringBuilder sb = new StringBuilder(str);
        String reversed = sb.reverse().toString();
        if(str.equals(reversed)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }

    }

}
