package set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CourseRegistration {
    static Set<String> course=new HashSet<>();
    public static void main(String[] args) {
        course.add("Java");
        course.add("C");
        course.add("C++");
        course.add("Python");
        course.add("FullStack");
        course.add("Marketing");

        System.out.println("Total Course: "+course.size());

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Course to Register: ");
        String name= scanner.nextLine();
        if (course.contains(name)){
            System.out.println("Already Registered");
        }
        else {
            course.add(name);
            System.out.println("Course Registered Successfully!");
        }
        System.out.println("Display of All Courses: ");
        for(String courseDetail : course){
            System.out.println(courseDetail);
        }

    }
}
