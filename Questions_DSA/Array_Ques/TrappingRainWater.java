package Questions_DSA.Array_Ques;

public class TrappingRainWater {

	public static void main(String[] args) {
		
		System.out.println("This is Trapping RainWater Question : ");

		
		
		int []hights = {0,1,0,2,1,0,1,3,2,1,2,1};
		
		int n = hights.length;
		
		// first Have to Calculate Left Bound 
		int []leftBound = new int[n];
		leftBound[0]= hights[0];
		for ( int i =  1; i<n ; i++ )
		{
			leftBound[i] = Math.max(hights[i], leftBound[i-1]);
		}
		
		for( int i : leftBound)
		{
			System.out.print(i+" ");
		}
		
		System.out.println();
		//Calculating right Bound 
		int []rightBound = new int[n];
		
		rightBound[n-1]=hights[n-1];
		for ( int i = n-2 ; i >= 0; i--)
		{
			rightBound[i]=Math.max(hights[i], rightBound[i+1]);
			
		}
		
		for( int i : rightBound)
		{
			System.out.print(i+" ");
		}
		
		int trappedWater = 0 ;
		
		for ( int i = 0 ; i<n ; i++)
		{
			int waterLevel = Math.min(leftBound[i], rightBound[i]);
			
			trappedWater+=waterLevel-hights[i];
		}
		System.out.println();
		System.out.println("Total Trapped Water is : "+ trappedWater);
		
		
	}

}
