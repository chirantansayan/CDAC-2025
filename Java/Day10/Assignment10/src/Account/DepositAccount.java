package Account;

public class DepositAccount extends Account{

	public DepositAccount() {
		// TODO Auto-generated constructor stub
	}
	public double applyInterest() {
	    double bal = this.getBalance();	 
		double interest = bal*0.08;
		return interest;
	}

}
