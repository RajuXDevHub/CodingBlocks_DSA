package Questions_DSA;

import java.util.Scanner;

public class Armstrong_Number {
	
	
	// This is the length count fun
	
	public static int lengthCount( int n ) {
		int count = 0 ;
		
		while (  n!= 0  ) {
			
			int digit = n %10 ;
			n/=10 ;
			count ++;
			
			
		}
		return count ;
	}
	
	public static void checkArmstrong(int n ) 
	{
		int tem = n ;
		int length = 0;
		
//		int length = lengthCount(n);
		
		// Digit count 
		int t = n ;
		while ( t != 0 ) {
			length++;
			t/=10;
			
		}
		
		int sum = 0 ;
		while ( n != 0 ) {
			
			int digit  = n % 10 ;
			
			sum += Math.pow(digit, length);

			n/=10 ;
			
		}
		
		if ( tem == sum ) {
			System.out.println(" This is a Armstrong Number ...");
		}else {
			System.out.println(" This is not a Armstrong Number....");
		}
		
	}
	
	public static void main(String[] args) {
		
		Scanner snc = new Scanner( System.in);
		System.out.println("This is a Armstrong Checker : ....");
		
		System.out.print("Enter a Number : ");
		int number = snc.nextInt();
		
		checkArmstrong(number);

	}

}
