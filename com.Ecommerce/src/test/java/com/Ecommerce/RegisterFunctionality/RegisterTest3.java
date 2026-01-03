
package com.Ecommerce.RegisterFunctionality;

import org.testng.annotations.Test;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLib.BaseTest;
import ObjectRepository.LandingPage;
import ObjectRepository.RegisterPage;

public class RegisterTest3 extends BaseTest {

	@DataProvider(name = "RegisterData")
	public Object[][] registerData() throws EncryptedDocumentException, IOException {

		return e.readAllData(EXCELPATH, MULTIPLEDATA);
	}

	@Test(dataProvider = "RegisterData")
	public void register(String firstName, String lastName, String email, String password)
			throws InterruptedException, EncryptedDocumentException, IOException {

		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, password);
		lp.getLogoutLink().click();

	}

}
