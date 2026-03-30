package hamedaziziacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hamedaziziacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;
	WebDriverWait wait;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		PageFactory.initElements(driver, this);

	}
	// initialize elemets here

	@FindBy(css = ".action__submit")
	WebElement submit;

	@FindBy(css = "input[placeholder='Select Country']")
	private WebElement countryInput;

	@FindBy(xpath = "//button[@class='ta-item list-group-item ng-star-inserted']")
	private List<WebElement> countryOptions;

	// Specific locators for each country
	@FindBy(xpath = "//button[contains(@class, 'ta-item')]//span[normalize-space()='India']")
	private WebElement indiaOption;

	@FindBy(xpath = "//button[contains(@class, 'ta-item')]//span[contains(text(), 'British Indian Ocean Territory')]")
	private WebElement britishIndianOption;

	@FindBy(xpath = "//button[contains(@class, 'ta-item')]//span[normalize-space()='Indonesia']")
	private WebElement indonesiaOption;

	// create action methds for the above elements

	public void selectIndiaByXPath() {
		// Type to trigger dropdown
		typeInCountryField("india");

		// Use XPath to click India specifically
		WebElement india = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]")));
		india.click();
	}

	/**
	 * Helper method to type in country field
	 */
	private void typeInCountryField(String text) {
		wait.until(ExpectedConditions.visibilityOf(countryInput));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Click to focus
		js.executeScript("arguments[0].click();", countryInput);

		// Clear and type
		// countryInput.clear();
		countryInput.sendKeys(text);

		// Trigger Angular events
		js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
				+ "arguments[0].dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));", countryInput

		);
	}

	public ConfirmationPage submitOrder() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", submit);
		// submit.click();
		return new ConfirmationPage(driver);
	}
}
