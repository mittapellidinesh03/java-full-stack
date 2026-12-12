package com.jdbc;

import com.jdbc.AtmModel.ATM;

public interface ATMInterface {
public String CreateAccount(ATM a);
public void GetAllAccounts();
public String GetByAccountNo(int AccountNo);
public String UpdateByAccountNo(int AccountNo,ATM a);
public String DeleteByAccountNo(int AccountNo);
}
