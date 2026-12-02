package class_works;

import java.util.LinkedHashSet;

class StudentRegistration{
    LinkedHashSet <String> s = new LinkedHashSet<>();
    void registerStudent(String name){
        s.add(name);
    }
    void displayStudent(){
        System.out.println(s);
    }
    void removeStudent(String name){
        s.remove(name);
    }
}
public class CollegeTest {
    static void main(String[] args) {
        StudentRegistration registration = new StudentRegistration();
        registration.registerStudent("Rahul");
        registration.registerStudent("Priya");
        registration.registerStudent("Aman");
        registration.registerStudent("Rahul");
        registration.displayStudent();
        registration.removeStudent("Priya");
        registration.displayStudent();

    }
}
