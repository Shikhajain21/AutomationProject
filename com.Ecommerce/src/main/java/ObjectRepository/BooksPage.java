
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BooksPage extends BaseClass {

	public BooksPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(id = "products-orderby")
	private WebElement sortBy;

	public WebElement getSortBy() {
		return sortBy;
	}
	
	

}
