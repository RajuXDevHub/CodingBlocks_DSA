package Day14_Sorting;



public class BubbleAlgo {
	
	public static void bubbleSortAlgo(int[]arr) {
		int n = arr.length;
		
		
		for( int j = 1 ; j < n ; j++) {
			for ( int i = 0 ; i< n-j ; i++) {
				if (arr[i] > arr[i+1] ) {
				
					int tem = arr[i];
					arr[i] = arr[i+1];
					arr[i+1]= tem ;
				}
			}
		}

		
	}

	public static void main(String[] args) {
		
		int []arr = {1,6,5,4,3};
		System.out.println("This is Bubble sort Algo ");
		bubbleSortAlgo(arr);
		
		for ( int i : arr) {
			System.out.print(i+" ");
		}
	}

}
