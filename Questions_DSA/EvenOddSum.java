package Questions_DSA;

import java.util.Scanner;

public class EvenOddSum {
	
	public static Boolean digitSum(int a )
	{
		int oddSum = 0 ;
		int evenSum = 0 ;
		
		while (a != 0  )
		{
			int digit = a%10 ;
			if ( digit % 2 ==0 )
			{
				evenSum+=digit ;
			}else
			{
				oddSum+= digit ;
			}
			a/=10 ;
		}
		
		if ( oddSum % 3 == 0 || evenSum % 4 == 0 )
		{
			return true ;
		}else {
			return false ;
		}
		
		
		
		
	}
	
	public static void main(String[] args) {
		
		
		Scanner snc = new Scanner(System.in);
		
		System.out.print("Enter the testCase Number : ");
		int n = snc.nextInt();
		
		while (n>0)
		{
			System.out.print("Enter the Number : ");
			int num = snc.nextInt();
			snc.nextLine();
			if ( digitSum(num))
			{
				System.out.println("Yes");
			}else
			{
				System.out.println("No");
			}
			
			
			n--;
			
		}
		System.out.println("Text Case ended ...... see you later ");
		
	
	}

}
