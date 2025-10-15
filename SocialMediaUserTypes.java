package oct13;

//Hierarchical Inheritance 
//Requirements:
//Create a base class: User
//
//Create two subclasses: Influencer, RegularUser
//
//Class: User
//Instance variables: username, email
//Method: displayUserInfo() to print basic profile info
//
//Class: Influencer (extends User)
//Instance variables: followerCount, sponsorshipStatus
//Method: displayInfluencerInfo()
//Prints its own info
//Accesses inherited variables
//Calls displayUserInfo()
//
//Class: RegularUser (extends User)
//Instance variables: postCount, friendsCount
//Method: displayRegularUserInfo()
//Prints its own info
//Accesses inherited variables
//Calls displayUserInfo()
//
//Main class:
//Create objects of both Influencer and RegularUser
//Call their respective display methods
//
//Test Case (Hardcoded):
//Influencer:  
//  Username: "angel_priya"  
//  Email: "queen123@social.com"  
//  Follower Count: 50000  
//  Sponsorship Status: "Active"
//
//RegularUser:  
//  Username: "merchant_of_bay"  
//  Email: "mob@example.com"  
//  Post Count: 150  
//  Friends Count: 320  
//Expected Output:
//Influencer Details:
//Username: angel_priya  
//Email: queen123@social.com  
//Followers: 50000  
//Sponsorship: Active
//
//Regular User Details:
//Username: merchant_of_bay  
//Email: mob@example.com  
//Posts: 150  
//Friends: 320  
class User{
	String userName;
	String email;
	User(String userName,String email){
		this.userName=userName;
		this.email=email;
	}
	public void displayUserInfo() {
		System.out.println("User Name : "+userName);
		System.out.println("Email ID : "+email);
	}
}

class Influencer extends User{
	int followerCount;
	String sponsorshipStatus;
	
	Influencer(String userName,String email,int followerCount,String sponsorshipStatus){
		super(userName,email);
		this.followerCount=followerCount;
		this.sponsorshipStatus=sponsorshipStatus;
	}
	
	public void displayInfluencerInfo() {
		displayUserInfo();
		System.out.println("Followers : "+followerCount);
		System.out.println("Sponsorship Status: "+sponsorshipStatus);
	}	
}


class RegularUser extends User{
	int postCount;
	int friendsCount;
	RegularUser(String userName,String email,int postCount,int friendsCount){
		super(userName,email);
		this.postCount=postCount;
		this.friendsCount=friendsCount;
	}
	public void displayRegularUserInfo() {
		displayUserInfo();
		System.out.println("Posts : "+postCount);
		System.out.println("Friends : "+friendsCount);
	}
}
public class SocialMediaUserTypes {

	public static void main(String[] args) {
		
		Influencer i1=new Influencer("angel_priya","queen123@social.com",50000,"Active");
		i1.displayInfluencerInfo();
		
		System.out.println();
		
		RegularUser r1=new RegularUser("merchant_of_bay","mob@example.com ",150,120);
		r1.displayRegularUserInfo();

	}

}
