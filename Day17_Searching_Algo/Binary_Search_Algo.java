package Day17_Searching_Algo;

import java.util.Iterator;
import java.util.Scanner;

public class Binary_Search_Algo {
	
	public static int binarySearch(int []arr, int t )
	{
		int n = arr.length;
		int s =  0 ;
		int l = n - 1;
		
		while (s<l)
		{
			int mid = (s+l)/2;
			if( arr[mid]== t )
			{
				return mid;
			}else if ( t < mid)
			{
				l = mid-1 ;
			}else {
				s = mid + 1 ;
			}
		}
		
		return -1 ;
	}

	public static void main(String[] args) {
		
		int []arr = {1,2,3,4,5,6,7,8,9};
		Scanner snc = new Scanner(System.in);
		
		System.out.println(" This is BinarySearch Algo : ");
		
		System.out.print("Enter searching ele : ");
		int t = snc.nextInt();
		
		System.out.println(" The Searching ele : "+ t + " found in "+binarySearch(arr , t));
		 

	}

}
