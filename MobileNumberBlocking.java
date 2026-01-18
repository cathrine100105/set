package set;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class MobileNumberBlocking {
    static Set<Long> mobie=new LinkedHashSet<>();
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        mobie.add(1234567890L);
        mobie.add(9087654321L);
        mobie.add(1243658709L);
        mobie.add(1357908642L);
        mobie.add(1029384756L);
        mobie.add(9087654328L);
        System.out.println("Total Mobile No is : "+mobie.size());
        System.out.print("Enter the Number: ");
        long blockedNo = scanner.nextLong();
        if (mobie.contains(blockedNo)){
            System.out.println("Number is Already Blocked!");
        }
        else {
            mobie.add(blockedNo);
            System.out.println("Number Blocked Successfully!");
        }

        System.out.print("Enter the No: ");
        long no = scanner.nextLong();
        if (mobie.contains(no)){
            mobie.remove(no);
            System.out.println("Removed Successfully!");
        }
        else {
            System.out.print("Enter to add the New no: ");
            long newNo= scanner.nextLong();
            mobie.add(newNo);
            System.out.println("Number Added Successfully!");
        }



    }
}
