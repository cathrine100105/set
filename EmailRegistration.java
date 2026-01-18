package set;

import java.util.HashSet;
import java.util.Set;

public class EmailRegistration {
    static Set<String > email=new HashSet<>();
    public static void main(String[] args) {
        email.add("Madhu@gmail.com");
        email.add("Mani@gmail.com");
        email.add("Cathy12@gmail.com");
        email.add("Madhu@gmail.com");
        email.add("Kavi@gmail.com");
        email.add("Viji@gmail.com");
        System.out.println("Total Registered Emails are:  "+email.size());
        System.out.println("All Stored Emails: ");
        for (String details: email){
            System.out.println(details);
        }

    }
}
