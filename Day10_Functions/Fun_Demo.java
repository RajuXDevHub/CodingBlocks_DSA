package Day10_Functions;

import java.util.Scanner;

public class Fun_Demo {
	
	public static int  additionTwo(int a , int b ) {
		return a + b ;
	}
	public static int  subTwo(int a , int b ) {
		return a - b ;
	}
	public static int  mulTwo(int a , int b ) {
		return a * b ;
	}
	public static int  divTwo(int a , int b ) {
		return a / b ;
	}

	public static void main(String[] args) {
		Scanner snc = new Scanner(System.in);
		System.out.print("Enter two Number's : ");
		int a = snc.nextInt();
		int b = snc.nextInt();
		
		System.out.println("Sum 0f two No. is : "+ additionTwo(a, b));
		System.out.println("Sub 0f two No. is : "+ subTwo(a, b));
		System.out.println("Multi 0f two No. is : "+ mulTwo(a, b));
		System.out.println("Div 0f two No. is : "+ divTwo(a, b));
		

	}

}
