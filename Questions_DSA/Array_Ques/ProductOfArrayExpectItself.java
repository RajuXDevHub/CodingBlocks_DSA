package Questions_DSA.Array_Ques;

public class ProductOfArrayExpectItself {

	public static void main(String[] args) {
		
		int []arr = { 1,2,3,4 } ;
		int n = arr.length;;
		
		int []left = new int[n];
		
		left[0]=1 ;
		
		for ( int i = 1 ; i<n ;i++)
		{
			left[i] = arr[i-1]*left[i-1];
		}
		
		for ( int i : left)
		{
			System.out.print(i+" ");
		}
		System.out.println();
		
		int []right = new int[n];
		right[n-1]= 1 ;
		for ( int i = n-2 ; i>=0 ; i--)
		{
			right[i]= arr[i+1]*right[i+1];
		}
		

		for ( int i : right)
		{
			System.out.print(i+" ");
		}
		
		
				
		int [] productArr = new int [n];
		
		for ( int i = 0; i<n ; i++)
		{
			productArr[i]=left[i]*right[i];
		}
		

		for ( int i : productArr)
		{
			System.out.print(i+" ");
		}
		
	}

}
