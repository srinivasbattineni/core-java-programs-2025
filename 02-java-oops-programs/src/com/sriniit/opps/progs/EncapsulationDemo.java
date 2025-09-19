package com.sriniit.opps.progs;

class Account
{
	private long accountNo;
	private String accountName;
	
	public long getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}	
	
}

public class EncapsulationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Account demo=new Account();
		
		demo.setAccountNo(101);
		demo.setAccountName("Srini");
		
		System.out.println(demo.getAccountNo()+"  "+demo.getAccountName());
		

	}

}
