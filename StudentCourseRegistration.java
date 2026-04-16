import java.util.Scanner;
import java.util.ArrayList;

public class StudentCourseRegistration {

	public static void main(String[] args) {
	 Scanner input = new Scanner(System.in);
		
	 ArrayList<Course> courses = new ArrayList<>();
	
	 courses.add(new Course("Computer Science 101"));
	 courses.add(new Course("Data Structures"));

	 
	System.out.println("Option 1: Register for a course.");
	System.out.println("Option 2: Drop a course.");
	System.out.println("Option 3: View course details.");
	System.out.println("Option 4: Exit the program.");
	}
}