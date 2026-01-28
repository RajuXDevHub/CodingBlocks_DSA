package Day17_Searching_Algo;

public class Find_maxOf_X {
	public static int binarySearch( int K , int N )
	{
		int s =  0 ;
		int l = N;
		int ans = -1 ;
		
		while (s<=l)
		{
			int mid = (s+l)/2;
			
			if( Math.pow(mid,K)<= N )
			{
				ans = mid;
				s= mid+ 1 ;
			}
			else {
				l = mid - 1 ;
			}
		}
		
		return ans ;
	}

	public static void main(String[] args) {
		
		System.out.println(binarySearch(3,87));

	}

}
