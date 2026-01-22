package Day11_Array;

public class Swapping_Ele {
	
	public static void swappArray(int [] arr) {
		int n = arr.length;
		int s = 0 ;
		int l = n-1;
		while ( s <= l) {
			int tem = arr[s];
			arr[s]= arr[l];
			arr[l]= tem;
			s++;
			l--;
		}
	}

	public static void main(String[] args) {
		
		System.out.println("This is the Swapping Programme .");
		int []arr= { 1,2,3,4,5 } ;
		System.out.print("Our Orginal Array is : ");
		for ( int i =0 ; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.print("Reversed Array is : ");
		swappArray(arr);
		for ( int i =0 ; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
		

	}

}
