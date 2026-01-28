package Day14_Sorting;

public class InsertionSort {

	public static void InsertionSortAlgo(int[]arr)
	{
		int n = arr.length;
		for ( int i = 0 ; i< n  ; i++) {
			
		
			int min = i;
			for  ( int j = i+1 ; j< n ; j++) {
				if ( arr[j]< arr[min])
				{
					min = j;
				}
				
			}
			int tem = arr[i];
			arr[i]= arr[min];
			arr[min]= tem;
		}
	}
	public static void main(String[] args) {
		
		

	}

}
