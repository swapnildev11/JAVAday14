package oct13;
//MultiLevel Inheritance
//
//Requirements:
//Create classes: BankAccount, SavingsAccount, FixedDepositAccount
//
//Class: BankAccount
//Variables: accountHolder, accountNumber
//Method: displayBankAccountInfo()
//
//Class: SavingsAccount (extends BankAccount)
//Variables: balance, interestRate
//Method: displaySavingsInfo() + call base method
//
//Class: FixedDepositAccount (extends SavingsAccount)
//Variables: depositAmount, lockPeriodInMonths
//
//Method: displayFDInfo() to:
//Display all info (own + inherited)
//Call displaySavingsInfo() and displayBankAccountInfo()
//
//Main class:
//Create an object of FixedDepositAccount
//Call displayFDInfo()
//
//Test Case (Hardcoded):
//Account Holder: "Emma"  
//Account Number: "ACC9987"  
//Balance: 100000  
//Interest Rate: 6.5%  
//Deposit Amount: 50000  
//Lock Period: 12 months  
//
//Expected Output:
//Deposit Amount: 50000  
//Lock Period: 12 months  
//Balance: 100000  
//Interest Rate: 6.5%  
//Account Holder: Emma  
//Account Number: ACC9987  

import java.util.Scanner;
class BankAccount{
	String accountHolder;
	String accountNumber;
	BankAccount(String accountHolder,String accountNumber){
		this.accountHolder=accountHolder;
		this.accountNumber=accountNumber;
	}
	
	public void displayBankAccountDetails() {
		System.out.println("Account Holder : "+accountHolder);
		System.out.println("Account Number : "+accountNumber);
	}
}

class SavingsAccount extends BankAccount{
	double balance;
	double interestRate;
	
	SavingsAccount(String accountHolder,String accountNumber,double balance,double interestRate){
		super(accountHolder,accountNumber);
		this.balance=balance;
		this.interestRate=interestRate;
	}
	
	public void displaySavingsAccountDetails() {
		displayBankAccountDetails();
		System.out.println("Balance : "+balance);
		System.out.println("Interest Rate : "+interestRate);
	}
}

class FixedDepositAccount extends SavingsAccount{
	double depositAmount;
	double lockPeriodInMonths;
	
	FixedDepositAccount(String accountHolder,String accountNumber,
	double balance,double interestRate,double depositAmount,double lockPeriodInMonths){
		super(accountHolder,accountNumber,balance,interestRate);
		this.depositAmount=depositAmount;
		this.lockPeriodInMonths=lockPeriodInMonths;
	}

	public void displayFDInfo() {
		displaySavingsAccountDetails();
		System.out.println("Deposit Amount : "+depositAmount);
		System.out.println("Lokc Period IN Months : "+lockPeriodInMonths);
	}
    
}

public class BankApplicationSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Holder Name : ");
		String accountHolder=sc.nextLine();
		
		System.out.println("Enter Account Number : ");
		String accountNumber=sc.nextLine();
		
		System.out.println("Enter Balance : ");
		double balance=sc.nextDouble();
		
		System.out.println("Enter Interest Rate : ");
		double interestRate=sc.nextDouble();
		
		
		System.out.println("Enter Deposit Amount : ");
		double depositAmount=sc.nextDouble();
		
		System.out.println("Enter lock Period In Months : ");
		double lockPeriodInMonths=sc.nextDouble();
	
		FixedDepositAccount f1= new FixedDepositAccount(accountHolder,accountNumber,
				balance,interestRate,depositAmount,lockPeriodInMonths);
		
		f1.displayFDInfo();

	}

}
