
package code.scenario;

public class Pattern {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6};
		print(arr,2,5);
	}
	
	public static void print(int arr[], int col, int row) {
		int count = 0;
		for (int i = 0; i < (col * row); i++) {
			System.out.print(arr[count++]);
			if (count == arr.length)
				count = 0;
			if (i != 0 && i % col == 0)
				System.out.println("");
		}
	}
	
	
	/*
	 * public static void print(int arr[],int col,int row) { int count=0; for (int i
	 * = 0; i < (col*row) ; i++) { System.out.print(arr[count++]);
	 * if(count==arr.length) count=0; if(i!=0 && i%col==0)System.out.println(""); }
	 * }
	 */
}
