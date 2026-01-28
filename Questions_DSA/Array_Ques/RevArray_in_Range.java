package Questions_DSA.Array_Ques;

import java.util.Scanner;

public class RevArray_in_Range {
	
	 
	
	public static void revInRange( int []arr , int i , int j) {
		
		if (i < 0 || j >= arr.length || i > j) {
            System.out.println("Invalid range!");
            return;
        }
		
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
	
	public static void revArray(int []arr) {
		int s  = 0 ;
		int l = arr.length-1;
		
		while ( s<= l ) {
			int tem = arr[s];
			arr[s]=arr[l];
			arr[l]=tem ;
			s++;
			l--;
			
		}
		
		
	}
	
	
	public static void main( String []args) {
		
		Scanner snc = new Scanner(System.in);
		
		System.out.println("This is Rev Array Programme with in a range...");
		
		int []arr = {1,2,3,4,5,6,7,8};
		
		System.out.print(" This is Original Array : ");
		for ( int  i: arr) {
			System.out.print(i+" ");
		}
		
		System.out.println();
		
		System.out.print("This is Rev of the Main Array : ");
		revArray(arr);
		for ( int  i: arr) {
			System.out.print(i+" ");
		}
		
		System.out.println();
		
		System.out.println("This is the rev under a range : ");
		
		System.out.print("Give first range : ");
		int i = snc.nextInt();
		System.out.println(" Give next range : ");
		int j = snc.nextInt();
		revInRange(arr, i, j);
		
		for ( int  a : arr) {
			System.out.print(a +" ");
		}
		
		
		
		
		
		
	}

}
