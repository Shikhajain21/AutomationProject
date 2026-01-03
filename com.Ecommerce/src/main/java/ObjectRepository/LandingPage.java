
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends BaseClass {

	public LandingPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(linkText = "Register")
	private WebElement registerLink;

	@FindBy(linkText = "Log in")
	private WebElement loginLink;
	
	@FindBy(linkText = "Log out")
	private WebElement logoutLink;
	
	@FindBy(xpath = "//div[@class='header-menu']//a[@href='/books']")
	private  WebElement booksLink;

	public WebElement getBooksLink() {
		return booksLink;
	}

	@FindBy(xpath = "//a[text()='14.1-inch Laptop']/ancestor::div[@class='product-item']/descendant::input[@value='Add to cart']")
	private WebElement product;

	@FindBy(linkText = "Shopping cart")
	private WebElement shoppingCartLink;
	
	
	public WebElement getShoppingCart() {
		return shoppingCartLink;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getRegisterLink() {
		return registerLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}
	
	

}
