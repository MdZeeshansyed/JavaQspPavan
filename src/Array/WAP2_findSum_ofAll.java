package Array;

public class WAP2_findSum_ofAll {

	public static void main(String[] args) {
		//WAP2_findSum_ofAll&avg_ofALL
		
		int[] ar1 = {21,31,43,41,53};
		int sum=0;
		int avg=0;
		for(int i=0;i<=ar1.length;i++) {
			sum += ar1[i];
			
		}
		avg = sum/ar1.length;
		System.out.println("sum is = "+ sum);
		System.out.println("ave is = "+ avg);
	}
}