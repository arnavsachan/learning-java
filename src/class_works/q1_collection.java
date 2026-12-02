package class_works;
import java.util.*;
class Student{
    String name;
    int marks;
    Student(String name,int marks){
        this.name = name;
        this.marks = marks;
    }
}

public class q1_collection {
    static void main() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> obj = new ArrayList<Student>();
        for(int i =0;i<6;i++){
            obj.add(new Student(sc.next(),sc.nextInt()));
        }
        System.out.println("details");
        for(Student s:obj){
            System.out.println(s.name+" "+s.marks);
        }
        Student  highest= obj.get(0);
        for(Student s :obj){
            if(s.marks >highest.marks){
                highest=s;
            }
        }
        HashMap<Integer,Integer> map = new HashMap<>();

        System.out.println(highest.name+" "+highest.marks);
        for(int i = obj.size()-1;i>=0;i--){
            if(obj.get(i).marks < 40){
                obj.remove(i);
            }
        }

    }
}
