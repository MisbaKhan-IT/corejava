package com.project;

public class BankApplication extends Exception {

	private long balance;  //0

	public BankApplication(long balance) {		
		System.out.println("BankAppliation constructor code+++++");
		System.out.println("current balance----::" +balance);
		this.balance = balance;
		//balance = 5000
	}

	//deposit()
	public long depositAmount(long amount) {
		if(amount<=0) {
			System.out.println("Invalid Amount");
		}
		balance = this.balance + amount; //5000+2000
		System.out.println(amount+  "deposited");
		return balance;
	}


	public void withdrawAmount(long amount) {

		if (amount <= 0) {
			throw new IllegalArgumentException(
					"Invalid withdrawal amount");
		}

		//2000--30000
		if (amount > balance) {
			throw new IllegalArgumentException(
					"Insufficient balance");
		}
		System.out.println("withdra amount is ::" +amount);

		balance -= amount;
		//balance = balance-amount;

	}

	//checkBalance()
	public long checkBalance() {
		System.out.println("current balance is :: " +balance);
		return balance;
	}

	public static void main(String[] args) {
		BankApplication bank = new BankApplication(5000);

		//deposit action
		bank.depositAmount(2000);


		//checkBalance action
		bank.checkBalance();
	}


}