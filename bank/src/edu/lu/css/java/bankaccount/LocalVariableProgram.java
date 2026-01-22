package edu.lu.css.java.bankaccount;

public class LocalVariableProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount myAccount = new BankAccount ();
		myAccount.amount = 100.00;
		myAccount.rate = 5;
		double newAmount = 800.00;
		myAccount.showNewBalance ();
		System.out.println ("I wish my new amount were $"   
		+ newAmount);
		
	}

}

