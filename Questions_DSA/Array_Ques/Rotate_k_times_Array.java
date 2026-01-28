package Questions_DSA.Array_Ques;

import java.util.Scanner;

public class Rotate_k_times_Array {
	public static void revInRange( int []arr , int i , int j) {
		
		int s  = i ;
		int l = j;
		
		while ( s < l ) {
			int tem = arr[s];
			arr[s]=arr[l];
			arr[l]=tem ;
			s++;
			l--;
			
		}
		
	}
	
	public static void rotateArray( int []arr , int k ) {
		int n = arr.length;
		k = k%n;
		
		revInRange(arr, 0, n-k-1);
		revInRange(arr, n-k, n-1);
		revInRange(arr, 0, n-1);
		
		
		
	}

	public static void main(String[] args) {
		
		
		Scanner snc = new Scanner(System.in);
		
		int []arr = {1,2,3,4,5,6,7};
		
		System.out.print("Enter rotating times : ");
		int k = snc.nextInt();
		
		rotateArray(arr, k);
		for ( int i : arr) {
			System.out.print(i+" ");
		}
		

	}

}
