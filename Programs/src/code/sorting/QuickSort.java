
package code.sorting;

public class QuickSort {
	/*
	 * QuickSort is a sorting algorithm based on the Divide and Conquer that picks
	 * an element as a pivot and partitions the given array around the picked pivot
	 * by placing the pivot in its correct position in the sorted array. .
	 * 
	 * There are mainly three steps in the algorithm:
	 * 
	 * Choose a Pivot: Select an element from the array as the pivot. The choice of
	 * pivot can vary (e.g., first element, last element, random element, or
	 * median). 
	 * 
	 * Partition the Array: Re arrange the array around the pivot. After
	 * partitioning, all elements smaller than the pivot will be on its left, and
	 * all elements greater than the pivot will be on its right. The pivot is then
	 * in its correct position, and we obtain the index of the pivot.
	 * 
	 * Recursively Call: Recursively apply the same process to the two partitioned sub-arrays
	 * (left and right of the pivot). Base Case: The recursion stops when there is
	 * only one element left in the sub-array, as a single element is already
	 * sorted.
	 */

	public static void main(String[] args) {
		int arr[] = {5,2,4,1,6,8,9,10};
		int n = arr.length;
        quickSort(arr, 0, n - 1);
        
        for (int i : arr) {
			System.out.print(i+" ");
		}
	}
	
	static void quickSort(int arr[],int low , int high) {
		if(low < high) {
			int pi = partition(arr,low,high);
			//Left and Right of Pivot
			quickSort(arr,low,pi-1);
			quickSort(arr,pi+1,high);
		}
	}
	
	static int partition(int arr[],int low, int high) {
		
		int pivot= arr[high];
		int i = low-1;
		
		for (int j = low; j < high; j++) {
			if(arr[j]<pivot) {
				i++;
				swap(arr,i,j);
			}
		}
		swap(arr,i+1,high);
		
		return i+1;
	}
	
	static void swap(int arr[], int i,int j) {
		int temp = arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}

}
