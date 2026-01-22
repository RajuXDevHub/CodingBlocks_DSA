package Day11_Array;

import java.util.Scanner;

public class Array_Demo {

	public static void main(String[] args) {
		
		Scanner snc = new Scanner(System.in);
		System.out.println("Enter length of the array : ");
		int n = snc.nextInt();
		
		
		int [] arr = new int[n];
		
		System.out.println("Now Enter element's : ");
		for ( int i = 0 ; i<n ; i++) {
			arr[i]= snc.nextInt();
		}
		
		System.out.println("This is our final Array : ");
		for( int i = 0 ; i<n ; i++) {
			System.out.print(arr[i]+" ");
		}
			

	}

}
