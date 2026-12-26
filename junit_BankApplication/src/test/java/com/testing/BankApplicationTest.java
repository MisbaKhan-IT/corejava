package com.testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.project.BankApplication;

public class BankApplicationTest {

	//TestBefore 
	//@test	
	//@TestAFter

	BankApplication  account;

	@BeforeEach
	void setUp() {
		System.out.println("test case started----");
		account = new BankApplication(5000);
	}

	//		@Test
	//		void testDeposit() {
	//			account.depositAmount(2000);
	//
	//			assertEquals(7000, account.checkBalance());
	//		}

	@Test
	void testWithdraw() {
		account.withdrawAmount(1000);

		assertEquals(4000, account.checkBalance());
	}

	@AfterEach
	void setUp2() {
		System.out.println("test case completed---");
	}

}