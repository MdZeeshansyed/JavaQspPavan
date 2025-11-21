package Array;

public class WAP_2_P_even_no {

	public static void main(String[] args) {
		System.out.println("program started");
		int[] ar1 = {1,2,3,4,5,6,7,8,9,10};
		for(int i=0; i<=ar1.length-1; i++) {
			if(ar1[i]%2==0) {
				System.out.println(ar1[i]);
			}
			
		}
		System.out.println("program ended");
	}

}
