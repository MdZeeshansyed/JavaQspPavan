package com.qspider_Has_A_Relationship;

class Account
{
	void withdraw()
	{
		System.out.println("Withdraw from Account");
	}
	void deposit()
	{
		System.out.println("Deposit to Account");
	}
}

class Customer
{
	Account acc = new Account(); //Customer Has-A Account : Composition
	
}

class Bank
{
	Customer cu;
	Bank(Customer cu)  //Bank Has-A Customer : Aggregation
	{
		this.cu = cu;
	}
}
public class MainClassBank {

	public static void main(String[] args) {
		Bank b = new Bank(new Customer());
		b.cu.acc.withdraw();
		b.cu.acc.deposit();
	}

}
