
package com.Ecommerce.TestScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenericLib.BaseTest;
import ObjectRepository.CheckOutPage;
import ObjectRepository.LandingPage;
import ObjectRepository.LoginPage;
import ObjectRepository.ShoppingCartPage;

public class EndToEndFlowTest extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException {
		return e.readAllData(EXCELPATH, LOGINSHEET);
	}

	@Test(dataProvider = "loginData")
	public void endTOEndFlow(String username, String password) {
		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		LoginPage ll = new LoginPage(driver);
		ll.loginFunctionality(username, password);
		lp.getProduct().click();
		lp.getShoppingCart().click();
		ShoppingCartPage scp = new ShoppingCartPage(driver);
		scp.getTermsAndServiceCheckBox().click();
		scp.getCheckOutButton().click();
		CheckOutPage cop = new CheckOutPage(driver);
		cop.checkOutFlow();
		lp.getLogoutLink().click();
	}

}
