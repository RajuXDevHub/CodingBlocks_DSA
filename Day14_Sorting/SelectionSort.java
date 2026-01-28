package Day14_Sorting;

public class SelectionSort {
	
	public static void selectionSortAlgo(int[]arr)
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
		int []arr = {5,6,3,-2};
		selectionSortAlgo(arr);
		
		for ( int i : arr)
		{
			System.out.print(i+" ");
		}

	}

}
