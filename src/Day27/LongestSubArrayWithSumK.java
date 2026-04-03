package Day27;

public class LongestSubArrayWithSumK {

	public static void main(String[] args) {
		int[] arr = {1,2,1,3,0,0,1,2};
		System.out.println("max subarray lrngth");
		
		//for finding the length: j-i+1
		int k =3;   //target
		int max=0; //max length of longest subaaraay
		
		for(int i=0; i<arr.length; i++) {
			int sum =0;
			for(int j=i; j<arr.length; j++) {
				sum = sum+arr[j];
				if(sum ==k) {
					max = Math.max(max, j-i+1);
				}
			}
		}
		System.out.println(max);
//		System.out.println(-1);
	}
}
