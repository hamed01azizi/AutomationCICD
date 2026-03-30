package hamedaziziacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import hamedaziziacademy.TestComponents.BaseTest;
import hamedaziziacademy.TestComponents.Retry;
import hamedaziziacademy.pageobjects.CartPage;
import hamedaziziacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

		@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
		public void LoginErrorValidation() throws IOException {
			
	    landingPage.loginApplication("hamed.azizi1980@gmail.com", "semron9");
		
		//assert here
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		}
		
		
		@Test
		public void productErrorValidation() throws IOException {
			
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("hamed.azizi1980@gmail.com", "Semron@09");
			
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage =productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		}	
}
