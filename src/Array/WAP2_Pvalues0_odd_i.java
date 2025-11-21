package Array;

public class WAP2_Pvalues0_odd_i {

	public static void main(String[] args) {
		System.out.println("program started");
		int[] ar1 = {50,83,93,39,03,33,21,34};
		for(int i=0; i<ar1.length-1; i++) {
			
			if(i%2!=0 ) {
				
				System.out.println(ar1[i]);
			}
		}
		System.out.println("program ended");
	}

}
