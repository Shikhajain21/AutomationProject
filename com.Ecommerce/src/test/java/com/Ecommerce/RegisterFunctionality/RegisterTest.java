
package com.Ecommerce.RegisterFunctionality;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLib.BaseTest;
import ObjectRepository.LandingPage;
import ObjectRepository.RegisterPage;

public class RegisterTest extends BaseTest {

	@Test
	public void register() throws InterruptedException, EncryptedDocumentException, IOException {

		String firstName = e.readExcel(EXCELPATH, REGSHEET, 1, 0);
		String lastName = e.readExcel(EXCELPATH, REGSHEET, 1, 1);
		String email = e.readExcel(EXCELPATH, REGSHEET, 1, 2);
		String password = e.readExcel(EXCELPATH, REGSHEET, 1, 3);
		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, password);

	}

}
