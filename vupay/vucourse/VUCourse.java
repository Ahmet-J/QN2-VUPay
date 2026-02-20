package vupay.vucourse;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class VUCourse {

   
    private static class CourseInfo {
        private final String name;
        private final double tuition;

        CourseInfo(String name, double tuition) {
            this.name = name;
            this.tuition = tuition;
        }
    }


    private static final Map<String, CourseInfo> COURSE_TABLE = new HashMap<>();

    static {
      
        COURSE_TABLE.put("BSF", new CourseInfo("BSc. Software Engineering", 900_000));
        COURSE_TABLE.put("BIT", new CourseInfo("BSc. Information Technology", 750_000));
        COURSE_TABLE.put("BCS", new CourseInfo("BSc. Computer Science", 800_000));
        COURSE_TABLE.put("BCE", new CourseInfo("BSc. Computer Engineering", 950_000));
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter Module Code: ");
        String input = keyboard.nextLine().trim().toUpperCase(); 

        CourseInfo info = COURSE_TABLE.get(input);

        if (info != null) {
            System.out.println("Module      : " + info.name);
            System.out.println("Tuition (UGX): " + String.format("%,.0f", info.tuition));
        } else {
            System.out.println("Wrong Module Code details");
        }

       
        keyboard.close();
    }
}