package code.design.pattern;

public class Singleton {
	 // 1. Private static instance
    private static Singleton instance;

    // 2. Private constructor (prevents object creation)
    private Singleton() {}

    // 3. Public method to provide access
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

enum SingletonEnum {
    INSTANCE;
    public void showMessage() {
        System.out.println("Singleton using Enum");
    }
}
