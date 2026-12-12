package com.jdbc;

import com.jdbc.AtmModel.ATM;

public class ATMController {

	public static void main(String[] args) {
		ATMDao ad = new ATMDao();
		ATM a = new ATM();
//		a.setAccountNo(877453);
		a.setAccountHolder("Varun");
		a.setPin(5775);
		a.setBalance(55000.00);
//		 ad.CreateAccount(a);

	//ad.GetByAccountNo(877453);
  ad.UpdateByAccountNo(877453, a);
	//ad.DeleteByAccountNo(123456);
		ad.GetAllAccounts();
	}

}
