import java.util.ArrayList;

public class Course {

	String courseName;
	int maxSeats;
	ArrayList<String> registeredStudents;
	
	public Course(String name, int seats) {
		this.courseName = name;
		this.maxSeats = seats;
		this.registeredStudents = new ArrayList<>();
	}
	
	public void registerStudent(String studentName) {
		if (registeredStudents.size() < maxSeats) {
			System.out.println(studentName + " is now enrolled in class.");
		}
		else {
			System.out.println("Class is full.");
		}
	}
	
	public void dropStudent(String studentName) {
		if (registeredStudents.contains(studentName)) {
			registeredStudents.remove(studentName);
			System.out.println(studentName + " has been removed");
	}
		else {
		System.out.println("You are not enrolled in this class.");
		}
	}
	public void displayCourseDetails() {
		System.out.println("Course Name: " + courseName);
        System.out.println("Max Seats: " + maxSeats);
        System.out.println("Registered Students: " + registeredStudents);
	}
	
}
