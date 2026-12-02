package basic_oops_intro;

import java.util.*;

public class oops_intro {
    public static void main(String[] args) {
        int[] numbers = new int[5];

        // store 5 names
        String[] names = new String[5];

        // data of 5 students: {roll no, name, marks}
        int[] rno = new int[5];
        String[] name = new String[5];
        float[] marks = new float[5];
        Student[] students = new Student[5];

        // create student objects
        Student kunal = new Student(15, "arnav", 85.4f);
        Student rahul = new Student(18, "Rahul Rana", 90.3f);

        // update kunal's roll number
        kunal.rno = 13;
        // kunal.name = "Kunal Kushwaha";
        // kunal.marks = 88.5f;

        // kunal.changeName("Shoe lover");
        // kunal.greeting();

        System.out.println(kunal.rno);
        System.out.println(kunal.name);
        System.out.println(kunal.marks);

        // copy constructor
        Student random = new Student(kunal);
        System.out.println(random.name);

        // default constructor
        Student random2 = new Student();
        System.out.println(random2.name);

        // reference assignment
        Student one = new Student();
        Student two = one;

        one.name = "Something something";
        System.out.println(two.name);
    }
}

class Student {
    int rno;
    String name;
    float marks = 90;

    void greeting() {
        System.out.println("Hello! My name is " + name);
    }

    void changeName(String name) {
        this.name = name;
    }

    // copy constructor
    Student(Student other) {
        this.name = other.name;
        this.rno = other.rno;
        this.marks = other.marks;
    }

    // default constructor
    Student() {
        this(13, "default person", 100.0f);
    }

    // parameterized constructor
    Student(int rno, String name, float marks) {
        this.rno = rno;
        this.name = name;
        this.marks = marks;
    }
}
