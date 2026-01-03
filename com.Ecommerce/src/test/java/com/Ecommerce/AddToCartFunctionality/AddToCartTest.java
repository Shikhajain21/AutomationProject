package com.Ecommerce.AddToCartFunctionality;

import org.testng.annotations.Test;
import com.Ecommerce.GenericLib.BaseTest;

import ObjectRepository.LandingPage;

public class AddToCartTest extends BaseTest{

	@Test
	
	public void addToCart() throws InterruptedException {
		LandingPage lp = new LandingPage(driver);
		lp.getProduct().click();
		Thread.sleep(10000);
	}
}
