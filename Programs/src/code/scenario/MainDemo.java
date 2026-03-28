package code.scenario;

public class MainDemo {
	
	public static void main(String args[]) {
		
		A a = new A();
		a.main(args);
		a.main(args, 0);
		
		B b = new B();
		b.main(args);
		b.main(args, 1);
		
		
		B bb = new B();
		bb.main(args);
		bb.main(args, 2);
	}
}

class A {
	public static void main(String args[]) {
		System.out.println("inside A main ....");
	}
	
	public static void main(String args[],int second) {
		System.out.println("inside A overloaded main ....");
	}
}

class B extends A{
	
	public B() {
		//String args[]=null;
		//super.main(args);
	}
	
	public static void main(String args[]) {
		System.out.println("inside B main ....");
	}
	
	public static void main(String args[],int second) {
		System.out.println("inside B overloaded main ....");
	}
}
