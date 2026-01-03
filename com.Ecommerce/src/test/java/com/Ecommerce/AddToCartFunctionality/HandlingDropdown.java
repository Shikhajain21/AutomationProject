
package com.Ecommerce.AddToCartFunctionality;

import org.testng.annotations.Test;

import com.Ecommerce.GenericLib.BaseTest;
import ObjectRepository.BooksPage;
import ObjectRepository.LandingPage;

public class HandlingDropdown extends BaseTest {
	
	@Test
	public void dropdown() throws InterruptedException
	{
		LandingPage lp =new LandingPage(driver);
		lp.getBooksLink().click();
		Thread.sleep(5000);
		BooksPage bp = new BooksPage(driver);
		w.selectByValue(bp.getSortBy(),"https://demowebshop.tricentis.com/books?orderby=6");
	}

}
