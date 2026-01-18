package set;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class StudentAttendance {
    static Set<Integer> rollNo = new LinkedHashSet<>();
    public static void main(String[] args) {
        rollNo.add(101);
        rollNo.add(102);
        rollNo.add(103);
        rollNo.add(104);
        rollNo.add(101);
        rollNo.add(105);
        rollNo.add(106);

        System.out.println("Total Attendance: "+rollNo.size());
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Roll Number: ");
        int no = scanner.nextInt();

        if(rollNo.contains(no)){
            System.out.println("Attendance Already Marked");
        }
        else {
            System.out.print("Enter the New Roll Number: ");
            int newRollNo = scanner.nextInt();
            rollNo.add(newRollNo);
            System.out.println("Attendance Marked Succesfully!");
        }
    }
}
