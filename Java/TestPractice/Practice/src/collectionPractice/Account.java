package collectionPractice;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Account implements Serializable {


	private static final long serialVersionUID = 5574233195298640535L;
	Integer accNo;
	String accName;
	AccType accType;
	LocalDate dateOfOpening; 
	Double accBalance;
	static Integer count = 100;
	
	public Account() {
		super();
	}


	public Account(String accName, AccType accType, LocalDate dateOfOpening, Double accBalance) {
		super();
		this.accNo =  ++count;
		this.accName = accName;
		this.accType = accType;
		this.dateOfOpening = dateOfOpening;
		this.accBalance = accBalance;
	}


	public Integer getAccNo() {
		return accNo;
	}


	public void setAccNo(Integer accNo) {
		this.accNo = accNo;
	}


	
	public Double getAccBalance() {
		return accBalance;
	}


	public void setAccBalance(Double accBalance) {
		this.accBalance = accBalance;
	}


	@Override
	public int hashCode() {
		return Objects.hash(accBalance, accName, accNo, accType, dateOfOpening);
	}


	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return Objects.equals(accBalance, other.accBalance) && Objects.equals(accName, other.accName)
				&& Objects.equals(accNo, other.accNo) && accType == other.accType
				&& Objects.equals(dateOfOpening, other.dateOfOpening);
	}


	@Override
	public String toString() {
		return "Account [accNo=" + accNo + ", accName=" + accName + ", accType=" + accType + ", dateOfOpening="
				+ dateOfOpening + ", accBalance=" + accBalance + "]";
	}

	
}
