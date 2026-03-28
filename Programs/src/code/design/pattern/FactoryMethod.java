package code.design.pattern;

/*The Factory Method Pattern is a creational design pattern that defines an interface for 
creating an object, but lets subclasses decide which class to instantiate */

public class FactoryMethod {
    private BankAccountFactory bankAccountFactory;

    public FactoryMethod(BankAccountFactory bankAccountFactory){
        this.bankAccountFactory = bankAccountFactory;
    }

    public BankAccount openAccount(String type) {
        BankAccount bankAccount = bankAccountFactory.createAccount(type);
        return bankAccount;
    }
}

class BankAccountFactory {
	public BankAccount createAccount(String type){
        BankAccount bankAccount = null;
        if (type.equals("S")){
            bankAccount = new SavingAccount();
        } else if (type.equals("C")){
            bankAccount = new CurrentAccount();
        }else {
            System.out.println("Invalid type");
        }
        return bankAccount;
    }
}

abstract class BankAccount {
	public abstract void registerAccount();
}

class SavingAccount extends BankAccount {
	@Override
	public void registerAccount() {
		System.out.println("Registor Saving Account");
	}
}

class CurrentAccount extends BankAccount {
	@Override
	public void registerAccount() {
		System.out.println("Registor Current Account");
	}
}