package oct13;

//Hierarchical Inheritance

//Requirements:
//Create one base class: Staff, and two subclasses: Doctor, Nurse.
//The Staff class should contain:
//Instance variables: staffId, name
//Method: displayStaffDetails()
//
//The Doctor class should:
//Inherit from Staff
//Contain: specialization
//Method: displayDoctorDetails() – should print all details including inherited.

//The Nurse class should:
//Inherit from Staff
//Contain: department
//Method: displayNurseDetails() – should print all details including inherited.

//In the Main class:
//Create objects of Doctor and Nurse.
//Call their respective display methods.

//Test Case (Hardcoded):
//Doctor:  
//  ID: "D001", Name: "Dr. Smith", Specialization: "Cardiology"  
//Nurse:  
//  ID: "N001", Name: "Nina", Department: "ICU"

//Expected Output:
//Doctor Specialization: Cardiology  
//Doctor Name: Dr. Smith  
//Doctor ID: D001  
//Nurse Department: ICU  
//Nurse Name: Nina  
//Nurse ID: N001  

class Staff{
	String staffId;
	String name;
	
	Staff(String staffId,String name){
		this.staffId=staffId;
		this.name=name;
	}

	public void displayStaffDetails() {
		System.out.println("Staff ID : "+staffId);
		System.out.println("Name : "+name);
	}
	
}


class Doctor extends Staff{
	String department;
	Doctor(String staffId,String name,String department){
		super(staffId,name);	
		this.department=department;
	}
	
	public void displayDoctorDetails() {
		System.out.println("Department : "+department);
		displayStaffDetails();
	}
	
}

class Nurse extends Staff{
	
	String specialization;
	
	Nurse(String staffId,String name,String specialization){
		super(staffId,name);
		this.specialization=specialization;
	}
	
	public void displayNurseDetails() {
		System.out.println("Doctor Specialization : "+specialization);
		displayStaffDetails();
	}
}


public class HospitalApplicationSystem {

	public static void main(String[] args) {
		Nurse n1=new Nurse("N001","Dr. Smith","ICU");
		n1.displayNurseDetails();
		
		System.out.println();
		
		Doctor d1=new Doctor("D001","Nina","Cardiology");
		d1.displayDoctorDetails();
		
	}
}

