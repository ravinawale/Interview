package code;

public class IndexOfFirstAndLastOccurence {

	public static void main(String args[]) throws InterruptedException {
		String str = "ravindra";
		getIndexes(str,'r');
	}

	public static void getIndexes(String str,char item) {
		int first=-1;
		int last=-1;
		char arr[] = str.toCharArray();
		
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==item) {
			   if(first==-1) first=i;
			   last=i;
			}
		}
		System.out.println("First ==> "+first);
		System.out.println("Last ==> "+last);
	}
}
