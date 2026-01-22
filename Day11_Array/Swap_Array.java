package Day11_Array;

public class Swap_Array {

	public static void main(String[] args) {
		
		System.out.println("This is the Swapping Algo Code ...");
		
		int []arr1 = {1,2,3,4,5,6};
		int []arr2 = {10 , 20 , 30 , 40 , 50 , 60 };
		System.out.println(" Before Swapping "+ arr1[0]+ " and "+ arr2[0]);
		SwapArray(arr1, arr2);
		System.out.println("After Swapping "+ arr1[0]+ " and "+ arr2[0]);
		
		
		

	}
	
	public static void SwapArray(int []arr1 , int []arr2) {
		
		int []tem = arr1;
		arr1 = arr2 ;
		arr2 = tem ;
	}

}
