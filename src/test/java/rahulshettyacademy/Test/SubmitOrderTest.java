package rahulshettyacademy.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOut;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

@SuppressWarnings("unused")
public class SubmitOrderTest extends BaseTest {
    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"purchase"})
    public void submitOrder(HashMap<String, String> input) throws IOException {
        ProductCatalogue prductcatalogue = landingPage.ApplicationLogin(input.get("email"), input.get("password"));
        List<WebElement> products = prductcatalogue.getProductList();
        prductcatalogue.addProductToCart(input.get("product"));
        CartPage cartPage = prductcatalogue.gotoCartPage();
        Boolean match = cartPage.verifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckOut checkout = cartPage.gotoCheckOut();
        checkout.selectCountry("india");
        ConfirmationPage confirmationpage = checkout.submitOrder();
        String confirmMsg = confirmationpage.getConfirmationMessage();
        Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
        //orders
    }
    @Test(dependsOnMethods = {"submitOrder"})
    public void orderHistory() throws IOException {

        ProductCatalogue prductcatalogue = landingPage.ApplicationLogin("rushalithakur0522@gmail.com", "123456789");
        OrderPage orderPage = prductcatalogue.gotoOrderPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
    }
    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
        return new Object[][]{{data.get(0)}, {data.get(1)}};
    }
}