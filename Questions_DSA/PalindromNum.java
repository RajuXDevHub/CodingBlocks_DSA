package Questions_DSA;

import java.util.Scanner;

public class PalindromNum {
	
	public static  Boolean checkPalindrom( int num) {
		int n = num;
		
		int dup = 0 ;
		while ( num != 0 ) {
			int digit = num%10 ;
			dup= ( dup*10)+digit;
			num/=10 ;
		}
		
		if ( dup == n ) {
			return true ;
		}else {
			return false;
		}
	}	

	public static void main(String[] args) {
		
		Scanner snc = new Scanner(System.in);
		
		System.out.println(" This Programme for checking Palindrom Number : ");
		
		System.out.print("Enter the number to check : ");
		int n = snc.nextInt();
		
		if ( checkPalindrom(n)) {
			System.out.println(" The Given number is a Palindrom Number . ");
		}else {
			System.out.println(" This is not a palindrom Number .");
		}
		

	}

}
