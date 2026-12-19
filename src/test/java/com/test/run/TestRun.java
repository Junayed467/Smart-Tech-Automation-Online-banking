package com.test.run;

import java.io.IOException;

import com.application.modules.Account;


public class TestRun {
	
	public static void main(String[] args) throws IOException {
		Account ac = new Account();
		ac.getAccount();//login+ go inside AC
		//ac.accountTable();//AC table
		//ac.getAccountDetailsStatements();
		//ac.getAccountMonthlyStatements();
		ac.getAccountYearlyStatements();
	}

}