package code;

//Done
public class FibonacciSeries {

	public static void main(String[] args) {
		printFibonacciSeries(10);
    }
	
	public static void printFibonacciSeries(int limit) {
		System.out.println("Fibonacci Series of the number is:");
		int first = 0, second =0 ,third = 1;
        for (int i=1; i<limit; i++) {
        	first = second;
        	second = third;
        	third = first+second;
            System.out.println(first + "");    
        }  
	}
}