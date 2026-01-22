package Questions_DSA;

import java.util.Scanner;

public class PrintAllArmstrong {
	

	
	
	public static Boolean  checkArmstrong(int n ) 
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
		
		if ( sum == tem) {
			return true;
		}else {
			return false;
		}
	}
	
	public static void main(String[] args) {
		
		Scanner snc = new Scanner( System.in);
		System.out.println("This is a Armstrong Checker in a given range  : ....");
		
		System.out.print("Enter a Number : ");
		int number = snc.nextInt();
		
		for ( int i = 100 ; i<= number ; i++) {
			
			if( checkArmstrong(i)) {
				System.out.println(i);
			}
		}
		
		

	}

}
