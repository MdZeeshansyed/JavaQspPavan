package Array;

public class Demo2 {

	public static void main(String[] args) {
		
		int ar[] = {26,23,42,53,45,29};
		int n=23;
		boolean isLoopBreaked = true;
		for(int i=0; i<ar.length;i++) {
			if(n==ar[i]) {
			
				isLoopBreaked = true; //indicate the loop ended usingg break
				break;
			}
			if(isLoopBreaked == true) {
				System.out.println("number is found");
			}
			else {
				System.out.println("number not found");
			}
		}
	}
}
