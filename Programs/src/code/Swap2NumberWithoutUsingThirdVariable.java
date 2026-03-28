package code;

public class Swap2NumberWithoutUsingThirdVariable {
	   public static void main(String args[])
	   {
	      int first=10, second=20;
	      first = first + second; //30
	      second = first - second; //10
	      first = first - second; //30 - 10 = 20
	      System.out.println("Swapping first = "+first+" second = "+second);
	   }
}
