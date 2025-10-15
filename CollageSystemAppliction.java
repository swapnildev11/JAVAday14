package oct13;
//Multilevel Inheritance
//Requirements:
//Create three classes: Person, Student, and GraduateStudent.
//
//The Person class should contain:
//Instance variables: name, age
//A method displayPersonDetails() to print the details.
//
//The Student class should:
//Inherit from Person
//Contain: studentId, course
//A method displayStudentDetails() to print all student details along with personal details
//by calling displayPersonDetails().
//
//The GraduateStudent class should:
//Inherit from Student
//Contain: degreeType, yearOfPassing
//A method displayGraduateDetails() to print all graduate student details, including inherited
//details.
//
//In the Main class:
//Create an object of GraduateStudent.
//Call displayGraduateDetails().
//
//Test Case (Hardcoded):
//Name: "Adya"  
//Age: 23  
//Student ID: "C13001"  
//Course: "Artificial Intelligence"  
//Degree Type: "M.Tech"  
//Year of Passing: 2024  
//
//Expected Output:
//Degree Type: M.Tech  
//Year of Passing: 2024  
//Student ID: C13001
//Course: Artificial Intelligence
//Name: Adya  
//Age: 23  
import java.util.Scanner;
class Person{
	int age;
	String name;
	
	Person(int age,String name){
		this.name=name;
		this.age=age;
	}
	
	public void displayPersonDetails() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
class Student extends Person{
	String studentId;
	String course;
	
	Student(String studentId,String name,int age,String course){
		super(age,name);
		this.studentId=studentId;
		this.course=course;
	}
	public void displayStudentDetails() {
		System.out.println("Student Id : "+studentId);
		System.out.println("Course : "+course);
		displayPersonDetails();
	}
}

class GraduateStudent extends Student{
	String degreeType;
	int yearOfPassing;
	GraduateStudent(String studentId,String name,int age,String course,String degreeType,int yearOfPassing){
		super(studentId,name,age,course);
		this.degreeType=degreeType;
		this.yearOfPassing=yearOfPassing;
	}
	public void displayGraduateDetails() {
		System.out.println("Degree Type : "+degreeType);
		System.out.println("Year of Passing : "+yearOfPassing);
		displayStudentDetails();
	}
}

public class CollageSystemAppliction {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name : ");
		String name=sc.nextLine();
		System.out.println("Enter Age : ");
		int age=sc.nextInt();
		
		System.out.println("Enter Id : ");
		String id=sc.next();
		sc.nextLine();
		
		System.out.println("Enter Course Name : ");
		String courseName=sc.nextLine();
		
		System.out.println("Enter Degree Type : ");
		String degreeName=sc.nextLine();
		
		System.out.println("Enter Passing Year : ");
		int passOfYear=sc.nextInt();
		
		GraduateStudent s1=new GraduateStudent(id,name,age,courseName,degreeName,passOfYear);
			s1.displayGraduateDetails();
	}

}
