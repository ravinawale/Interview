package code.design.principle;

public class LiskovSubstitutionPrinciple {
 /* Objects of a superclass should be replaceable with objects of its subclasses 
	without breaking the correctness of the program.
    Should be able to replace a parent class with one of its subclasses without breaking your code. */

	public static void main(String args[]) {
		Sparrow sparrow = new Sparrow();
		Penguin penguin = new Penguin();

		letBirdEat(sparrow);
		letBirdEat(penguin);
		letBirdFly(sparrow);   // OK
        //letBirdFly(penguin);   // Runtime exception
	}
	
	/*public static void letBirdFly(Bird bird) {
        bird.fly();
    }*/
	
	public static void letBirdFly(Flyable bird) {
        bird.fly();
    }
	
	public static void letBirdEat(Bird bird) {
        bird.eat();
    }
}

interface Flyable {
    void fly();
}

class Bird {
    public void eat() {
        System.out.println("Eating...");
    }
    /*public void fly() {
		 System.out.println("Sparrow flying...");
	}*/
}

class Sparrow extends Bird implements Flyable{
	@Override
	public void fly() {
		 System.out.println("Sparrow flying...");
	}
}

class Penguin extends Bird {
}

