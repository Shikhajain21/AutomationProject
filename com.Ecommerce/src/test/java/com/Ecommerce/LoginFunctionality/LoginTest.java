
package com.Ecommerce.LoginFunctionality;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLib.BaseTest;
import ObjectRepository.LandingPage;
import ObjectRepository.LoginPage;

public class LoginTest extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException {
		return e.readAllData(EXCELPATH, LOGINSHEET);
	}

	@Test(dataProvider = "loginData")
	public void loginFunctionality(String username, String password) {
		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		LoginPage ll = new LoginPage(driver);
		ll.loginFunctionality(username, password);
	}

}
