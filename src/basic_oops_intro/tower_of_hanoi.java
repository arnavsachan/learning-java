package basic_oops_intro;

import java.util.*;
public class tower_of_hanoi {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        hanoi(n,'A','B','C');

    }
    static void hanoi(int n,char A,char B,char C) {
        if(n==0) return;
        hanoi(n-1,A,C,B);
        System.out.println(A+"->"+C);

        hanoi(n-1,B,A,C);
    }
}
