package vinay;

//Create a BankAccount class
//private fields: accountNumber, balance
//methods: deposit(), withdraw(), getBalance()
//prevent withdrawing more than balance

import java.util.*;
 class operations{
	 bankAccount ba = new bankAccount();
	 void deposit(int a) {
		 if(a<=0) {
			 System.out.println("Invalid ammount");
			 return;
		 }
		 
		 ba.balance = ba.balance + a;
		 System.out.println("Available balance:"+ba.balance);		 
	 }
	 void withdraw(int a) {
		 if(a<=0) {
			 System.out.println("Invalid ammount");
			 return;
		 }
		 else if(ba.balance<a) {
			 System.out.println("Insufficient Funds");
			 return;
		 }
		 ba.balance = ba.balance - a;
		 System.out.println("Available balance:"+ba.balance);
	 }
	 void getbalance() {
		 System.out.println("Available balance:"+ba.balance);
	 }
	
}
public class bankAccount {
	

	public static void main(String[] args) {
		int accno;
		int balance=0;
		operations op = new operations();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter acc no:");
		accno = sc.nextInt();
		int choice=1;
		int a;
		while(choice!=4) {
		System.out.println("1.Deposit");
		System.out.println("2.Withdraw");
		System.out.println("3.GetBalance");
		System.out.println("4.Exit");
		System.out.println("Enter your choice");
		choice=sc.nextInt();
		if(choice==1) {
			System.out.println("Enter ammount to deposit");
			a=sc.nextInt();
			op.deposit(a);
		}
			
		else if(choice==2) {
			System.out.println("Enter ammount to withdraw");
			a=sc.nextInt();
			op.withdraw(a);
		}
			
		else if (choice==3)
			op.getbalance();
			
		else if (choice==4)
			return;
		else 
			System.out.println("Invalid try again");
		}
		
	}
}
	
	


