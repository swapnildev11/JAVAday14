package oct13;
/*Hierarchical Inheritance Example 2: Content Types in Social Media
Scenario:
In a social media platform, users can create different types of content like photos and videos.
Each content type shares common metadata but adds unique features. Use hierarchical inheritance
to demonstrate this.

Requirements:
Base class: Content
Subclasses: Photo, Video
Class: Content
Instance variables: title, uploadedBy

Method: displayContentInfo()
Class: Photo (extends Content)
Instance variables: resolution, filterUsed
Method: displayPhotoInfo()
Prints own + inherited info
Calls displayContentInfo()

Class: Video (extends Content)
Instance variables: durationInSeconds, quality
Method: displayVideoInfo()
Prints own + inherited info
Calls displayContentInfo()

Main class:
Create objects of Photo and Video
Call their display methods

Test Case (Hardcoded):
Photo:  
  Title: "Sunset Bliss"  
  Uploaded By: "Emma"  
  Resolution: "1080x720"  
  Filter: "Vintage"

Video:  
  Title: "My Vlog"  
  Uploaded By: "Liam"  
  Duration: 300  
  Quality: "HD"
Expected Output:
Photo Content:
Title: Sunset Bliss  
Uploaded By: Emma  
Resolution: 1080x720  
Filter Used: Vintage

Video Content:
Title: My Vlog  
Uploaded By: Liam  
Duration: 300 seconds  
Quality: HD  
*/

import java.util.Scanner;
class Content{
   String title;
   String uploadedBy;
   Content(String title,String uploadedBy){
	   this.title=title;
	   this.uploadedBy=uploadedBy;
   }
  public void displayContentInfo() {
	  System.out.println("Title : "+title);
	  System.out.println("Uploaded By : "+uploadedBy);
  }
}
class Photo extends Content{
	String resolution;
	String filterUsed;
	Photo(String title,String uploadedBy,String resolution,String filterUsed){
		super(title,uploadedBy);
		this.resolution=resolution;
		this.filterUsed=filterUsed;
	}
	public void displayPhotoInfo() {
		displayContentInfo();
		System.out.println("Resolution : "+resolution);
		System.out.println("Filter Used : "+filterUsed);
	}
}

class Video extends Content{
	String durationInSeconds;
	String quality;
	Video(String title,String uploadedBy,String durationInSeconds,String quality){
		super(title,uploadedBy);
		this.durationInSeconds=durationInSeconds;
		this.quality=quality;
	}
	public void displayVideoInfo() {
		displayContentInfo();
		System.out.println("Duration In Seconds : "+durationInSeconds);
		System.out.println("Quality : "+quality);
	}
}
public class ContentTypesInSocialMediaApplication {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Information for Video");
	System.out.println("Enter Title :");
	String titleV=sc.nextLine();
	
	System.out.println("Enter uploaded By : ");
	String uploadedByV=sc.nextLine();
	 
	System.out.println("Enter Duration in seconds : ");
	String durationInSecondsV=sc.nextLine();
	
	System.out.println("Enter Quality Of Video :");
	String qualityV=sc.nextLine();
	
	Video v1=new Video(titleV,uploadedByV,durationInSecondsV,qualityV);
	
	System.out.println("Enter Information for Photo");
	System.out.println("Enter Title :");
	String titleP=sc.nextLine();
	
	System.out.println("Enter uploaded By : ");
	String uploadedByP=sc.nextLine();
	 
	System.out.println("Enter Duration in seconds : ");
	String durationInSecondsP=sc.nextLine();
	
	System.out.println("Enter Quality Of Video :");
	String qualityP=sc.nextLine();
	Photo p1=new Photo(titleP,uploadedByP,durationInSecondsP,qualityP);
	
	
	v1.displayVideoInfo();
	p1.displayPhotoInfo();
	
	
	
	
			

	}

}
