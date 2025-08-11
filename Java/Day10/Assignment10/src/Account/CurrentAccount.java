package Account;

public class CurrentAccount extends Account {

	public CurrentAccount() {
	
	}
	public double applyInterest() {
	    double bal = this.getBalance();	 
		double interest = bal*0.01;
		return interest;
	}
}
