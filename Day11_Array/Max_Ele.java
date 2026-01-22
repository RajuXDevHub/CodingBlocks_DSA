package Day11_Array;

public class Max_Ele {
	
	public static int secondMax(int []arr) {
		int max = Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;
		
		for ( int i = 0 ; i< arr.length ; i++ ) {
			if ( arr[i] > max) {
				secMax = max;
				max = arr[i];
			}else if ( arr[i] > secMax && arr[i]!= max ){
				secMax = arr[i];
			}
		}
		
		return secMax ;
		
	}
	
	public static int maxEle(int[]arr) {
		
		int max = Integer.MIN_VALUE;
		
		for ( int i = 0 ; i< arr.length ; i++ ) {
			if ( arr[i] > max) {
				max = arr[i];
			}
		}
		
		return max ;
	}

	public static void main(String[] args) {
		System.out.println("This is Max Element finding Programme ");
		
		int []arr = { 1,2,3,4,5,6,8,4};
		
		System.out.print("Given array is : ");
		for ( int i : arr) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("The max element is : "+ maxEle(arr));
		System.out.println("And also the second Max one is : "+ secondMax(arr));

	}

}
