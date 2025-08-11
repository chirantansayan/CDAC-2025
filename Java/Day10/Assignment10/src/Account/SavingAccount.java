package Account;

public class SavingAccount extends Account {

	public SavingAccount() {
		
	}
	
	public double applyInterest() {
	    double bal = this.getBalance();	 
		double interest = bal*0.03;
		return interest;
	}

	
}
