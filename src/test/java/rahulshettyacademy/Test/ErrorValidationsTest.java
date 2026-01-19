package rahulshettyacademy.Test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{
	
	
	@Test(groups = {"ErrorHandling"},retryAnalyzer =Retry.class)
	public void errorValidation() throws IOException {
		landingPage.ApplicationLogin("rushalithakur0522@gmail.com", "1234567889");
		System.out.println(landingPage.gerErrorMsg());
		Assert.assertEquals("Incorrect email or password.", landingPage.gerErrorMsg());
		
	}
		@Test
		public void productErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		LandingPage landingPage = launchApplication();
		ProductCatalogue prductcatalogue = landingPage.ApplicationLogin("rushalithakur0522@gmail.com", "123456789");
		List<WebElement> products = prductcatalogue.getProductList();
		prductcatalogue.addProductToCart(productName);
		CartPage cartPage = prductcatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);;
	
		
		}
}
