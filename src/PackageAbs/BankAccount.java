package PackageAbs;

public class BankAccount {
	
	private double balance;
	
	public void setDeposit(double amount) {
		balance+=amount;
	}
	
	public void setWithdraw(double amount) {
		if(amount>0 && amount<=balance)
		balance-=amount;
	}
	
	public double getBalance() {
		return balance;
	}
}


