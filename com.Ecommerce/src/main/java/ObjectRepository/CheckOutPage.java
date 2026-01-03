
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutPage extends BaseClass {

	public CheckOutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@onclick='Billing.save()']")
	private WebElement billingContinueButton;

	@FindBy(xpath = "//input[@onclick='Shipping.save()']")
	private WebElement shippingContinueButton;

	@FindBy(xpath = "//input[@onclick='ShippingMethod.save()']")
	private WebElement shippingMethodContinue;

	@FindBy(xpath = "//input[@onclick='PaymentMethod.save()']")
	private WebElement paymentMethodContinue;

	@FindBy(xpath = "//input[@onclick='PaymentInfo.save()']")
	private WebElement paymentInfoContinue;

	@FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")
	private WebElement confirmOrderButton;

	@FindBy(linkText = "Click here for order details.")
	private WebElement orderDetailsLink;

	public void checkOutFlow() {
		billingContinueButton.click();
		shippingContinueButton.click();
		shippingMethodContinue.click();
		paymentMethodContinue.click();
		paymentInfoContinue.click();
		confirmOrderButton.click();
		orderDetailsLink.click();
	}

}
