package Constructor_overriding;

public class MainclassAcc {

	public static void main(String[] args) {
		Account a1 = Bank.createAccount();
		Bank.displayAccountDetails(a1); 
	}
}
