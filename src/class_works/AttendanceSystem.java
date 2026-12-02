package class_works;

import java.util.LinkedHashSet;
import java.util.Set;

public class AttendanceSystem {
    static void main(String[] args) {
        Set<Integer> attendance = new LinkedHashSet<>();
        markAttendance(attendance, 105);
        markAttendance(attendance, 102);
        markAttendance(attendance, 108);
        markAttendance(attendance, 105);
        markAttendance(attendance, 101);

        displayAttendance(attendance);

        System.out.println("Student 108 present: "
                + isPresent(attendance, 108));

        System.out.println("Total Present: " + getAttendanceCount(attendance));
    }
    public static  void markAttendance(Set<Integer> attendance,int StudentId){
        attendance.add(StudentId);
    }
    public static boolean isPresent(Set<Integer> attendance,int id){
        if(attendance.contains(id)){
            return true;
        }
        return false;
    }
    public static int getAttendanceCount(Set<Integer> set){
        return(set.size());
    }
    public static void displayAttendance(Set<Integer> attendance) {
        System.out.println(attendance);
    }
}
