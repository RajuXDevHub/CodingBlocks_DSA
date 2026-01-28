package Questions_DSA.Array_Ques;

import java.util.Scanner;

public class TwoSum {
	
	public static int[] twoSum(int []arr , int t)
	{
		int n = arr.length;
		
		int []ans = new int[2];
		
		for ( int i = 0 ;i<n - 1 ; i++) {
			for ( int j =i+1 ; j<n; j++)
			{
				if ( arr[i]+arr[j]== t)
				{
					ans[0]=i+1;
					ans[1]=j+1;
					return ans;
				}
			}
			
		}
		return null;
	}

	public static void main(String[] args) {
		
		Scanner snc = new Scanner(System.in);
		
		int []arr  = {2,7,11,15};
		
		int t = 17 ;
		
		int []ans = twoSum(arr, t);
		if ( ans!= null)
		{
			System.out.println(ans[0]+" "+ans[1]);
		}else
		{
			System.out.println("May be Numbers are Not in Ordered Way .");
		}

	}

}
