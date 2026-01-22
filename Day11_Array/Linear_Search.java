package Day11_Array;

import java.util.Scanner;

public class Linear_Search {
	
	public static int linearSearch(int[]arr , int target ) {
		int l = arr.length;
		for ( int i =0 ; i< l ; i++) {
			if ( arr[i]== target ) {
				return i;
			}
				
		}
		return -1 ;
		
	}

	public static void main(String[] args) {
		
		Scanner snc = new Scanner( System.in);
		
		
		System.out.println("This is Linear Search Programme :");
		
		
		int [] arr = { 1,2,3,4,5,6 } ;
		
		System.out.print(" Enter which element's position you want to see....");
		int t = snc.nextInt();
		
		System.out.println(" Location of "+t+ " is "+ linearSearch(arr, t));
		
		
		

	}

}
