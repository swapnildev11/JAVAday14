package oct13;

public class AmstrongNumber {
	public static void main(String[] args) {
		int no = 153;
		int temp = no;
		int count=0;
		while (temp != 0) {
			temp/=10;
			count++;
		}
		temp=no;
		int sum=0;
		while(temp!=0) {
			int digits=temp%10;
			int pow=1;
			for(int i=1;i<=count;i++) {
				pow*=digits;
			}
			temp/=10;
		sum+=pow;	
		}
		if(sum==no) {
			System.out.println("THis is Amstrong number");
		}
		else {
			System.out.println("This is not Amstrong number");
		}
	}
}
