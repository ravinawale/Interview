package code;

import java.util.stream.IntStream;

public class CheckIfArrayIsSorted {

	public static void main(String[] args) {
		int arr[] = {1,3,4}; 
		int arr1[]= {4,1,3};
		int arr2[]= {3,6,1,45,9}; 
		int arr3[]= {6,9,12,56,89}; 
		
		System.out.println(isSorted(arr));
		System.out.println(isSorted(arr1));
		System.out.println(isSorted(arr2));
		System.out.println(isSorted(arr3));
	}
	
	public static boolean isSortedUsingStream(int arr[]){
		return IntStream.range(0, arr.length-1)
		         .noneMatch(i -> arr[i] > arr[i+1]);
    }
	
    public static boolean isSorted(int arr[]) {
    	return isSorted(arr,true) || isSorted(arr,false);
    }
    
    public static boolean isSorted(int arr[],boolean flag) {
		  for(int index=0; index < arr.length-1 ; index++) {
			  if(flag) {
				  if(arr[index] > arr[index+1]) {
					  return false;
				  }
			  }else {
				  if(arr[index] < arr[index+1]) {
					  return false;
				  }
			  }
		  }
		  return true;
	 }
}
