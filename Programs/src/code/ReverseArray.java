package code;

import java.util.stream.Stream;

public class ReverseArray {
	public static void main(String args[]) throws InterruptedException {
		String str[] = {"R","A","V","I"};
		//Stream.of(str).forEach(ele -> System.out.print(ele));
		reverse(str,0,str.length-1);
		Stream.of(str).forEach(ele -> System.out.print(ele));
	}
	
	public static void reverse(String arr[],int start,int end) {
		if(start>=end) {
			return;
		}
		String temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
		reverse(arr,start+1,end-1);
	}
}
