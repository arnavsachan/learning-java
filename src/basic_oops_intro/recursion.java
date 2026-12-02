package basic_oops_intro;

public class recursion {
    static void main(String[] args) {
        pi(2);

    }
    static void pi(int n) {
        if (n == 0) return;
        System.out.println(n+ " ");
        pi(n - 1);
        System.out.println("line 2" +n+ " ");
        pi(n - 1);
        System.out.println(n +" ");

    }
}
