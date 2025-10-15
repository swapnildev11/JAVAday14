package oct13;

//Single Level Inheritance:
//Requirements:
//Create two classes: Vehicle and Car.
//
//The Vehicle class should contain:
//Instance variables: brand, speed
//A non-static method displayVehicleDetails() to print those details.
//
//The Car class should :
//Inherit from Vehicle
//Contain instance variables: model, fuelType
//
//Have a non-static method displayCarDetails() that:
//Accesses and prints its own variables
//Accesses and prints inherited variables
//Calls the inherited method displayVehicleDetails()
//
//In the Main class:
//
//Create an object of the Car class
//Call the displayCarDetails() method to print all information
//
//Test Case
//Input (hardcoded in variables):
//Vehicle brand: "Honda"
//Vehicle speed: 80
//Car model: "City"
//Fuel type: "Petrol"
//
//Expected Output:
//Car Model: City
//Fuel Type: Petrol
//Inherited Brand: Honda
//Inherited Speed: 80
//Vehicle Brand: Honda
//Top Speed: 80 km/h
//Note:
//You are not required to take input from the user. Just focus on demonstrating single-level
//inheritance and how subclass can access superclass properties and methods.
class Vehicle{//super Class
	String brand;
	int speed;
	
	Vehicle(String brand,int speed){
		this.brand=brand;
		this.speed=speed;
	}
	
	public void displayDetails() {
		System.out.println("Brand Name : "+brand);
		System.out.println("Speed : "+speed);
	}
	
}

class Car extends Vehicle{// sup class
	String model;
	String fuelType;
	
	Car(String brand,int speed,String model,String fuelType){
		super(brand, speed);
		this.model=model;
		this.fuelType=fuelType;
	}
	public void displayCarDetails() {
		displayDetails();
		System.out.println("Model Name : "+model);
		System.out.println("Fule Type : "+fuelType);
	}	
}

public class UserCarApplication {
	public static void main(String[] args) {
	Car c1=new Car("TATA",90,"00ja","Deseal");
	c1.displayCarDetails();
	}
}

