package hamedaziziacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import hamedaziziacademy.TestComponents.BaseTest;
import hamedaziziacademy.pageobjects.CartPage;
import hamedaziziacademy.pageobjects.CheckoutPage;
import hamedaziziacademy.pageobjects.ConfirmationPage;
import hamedaziziacademy.pageobjects.LandingPage;
import hamedaziziacademy.pageobjects.OrderPage;
import hamedaziziacademy.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";

		@Test(dataProvider="getData",groups= {"Purchase"})
		public void submitOrder(HashMap<String, String> input) throws IOException {
			
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
			
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage =productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectIndiaByXPath();
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
		
		//To verify ZARA COAT 3 IS Displayed in orders page
		@Test(dependsOnMethods="submitOrder")
		public void OrderHistoryTest() 
		{
			ProductCatalogue productCatalogue = landingPage.loginApplication("hamed.azizi1980@gmail.com", "Semron@09");
			OrderPage orderPage = productCatalogue.goToOrdersPage();
			Assert.assertTrue(orderPage.VerifyProductDisplay(productName));
			
		}
			
		//Extend Reports
		
		
		@DataProvider
		public Object[][] getData() throws IOException {
			

//	 reading data from json this time , before it was from the array Object as below
			List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//hamedaziziacademy//data//PurchaseOrder.json"); 
			return new Object[][] {{data.get(0)}, {data.get(1)}};
		}
		
//		@DataProvider
//		public Object[][] getData() 
//		{
//		return new Object[][] {{"hamed.azizi1980@gmail.com", "Semron@09", "ZARA COAT 3"}, {"anshika@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
//		}
		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "hamed.azizi1980@gmail.com");
//		map.put("password", "Semron@09");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "anshika@gmail.com");
//		map1.put("password", "Yousuf@12");
//		map1.put("product", "ADIDAS ORIGINAL");
}



