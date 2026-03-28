package code;

//Done
public class Armstrong {
	//Armstrong number is the number which is the sum of the cubes of all its unit, 
	//tens and hundred digits for three-digit numbers
	public static void main(String[] args)  {  
		System.out.println("Is Armstrong number : "+isArmstrong(153));  
		System.out.println("Is Armstrong number : "+isArmstrongNumberByStream(153)); 
	}
	
	public static boolean isArmstrong(int number) {
		int digit,original,total=0;  
		original=number;  
		while(number>0) {  
			digit=number%10;  //get Number
			number=number/10;  //get place
			total=total+(digit*digit*digit);  
		}  
		return (total==original);
	}
	
	public static boolean isArmstrongNumberByStream(int number){
		  int sum = String.valueOf(number)
                .chars()
                .map(c -> c - '0')
				  .map(e -> (e*e*e)).sum();
		  return number == sum;
	  }
}
