package practiseForInterview;

public class ArmStringNumber {

	public static void main(String[] args) {
		int i = 153;
		int sum =0;
		int temp = i;
		while(temp>0) {
			int r = temp%10;
			sum = sum +r*r*r;
			//Here update temp variable not new variable
			temp = temp/10;
		}
		if(sum==i) {
			System.out.println("is arm strong number");
		}else {
			System.out.println("not arm strong ");
		}
		

	}

}
