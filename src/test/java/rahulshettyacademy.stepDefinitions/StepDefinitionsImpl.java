package rahulshettyacademy.stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import rahulshettyacademy.Test.BaseTest;
import rahulshettyacademy.pageobjects.*;

import java.io.IOException;
import java.util.List;


public class StepDefinitionsImpl extends BaseTest {
    public LandingPage landingPage;
    public ProductCatalogue prductcatalogue;
    public ConfirmationPage confirmationpage;
    public String confirmMsg;


    @Given("I landed on Ecommerce page")

    public void I_landed_on_Ecommerce_page() throws IOException {
        landingPage = launchApplication();
    }

   @Given("^Logged in with username (.+) and password (.+)$")
    public void logged_in_with_username_and_password(String username, String password) {
        prductcatalogue = landingPage.ApplicationLogin(username, password);

    }


    @When("^I add product (.+) to cart$")
    public void I_add_product_to_cart(String productName) {
        List<WebElement> products = prductcatalogue.getProductList();
        prductcatalogue.addProductToCart(productName);

    }

    @When("^Checkout (.+) and submit the order$")
    public void Checkout_and_submit_the_order(String productName) {
        CartPage cartPage = prductcatalogue.gotoCartPage();
        Boolean match = cartPage.verifyProductDisplay(productName);
        Assert.assertTrue(match);
        CheckOut checkout = cartPage.gotoCheckOut();
        checkout.selectCountry("india");
        confirmationpage = checkout.submitOrder();

    }

    @Then("{string} message is displayed on ConfirmationPage")
    public void message_displayed_confirmations(String string) {
        confirmMsg = confirmationpage.getConfirmationMessage();
        Assert.assertTrue(confirmMsg.equalsIgnoreCase(string));
        driver.close();
    }
 @Then("{string} message is displayed")
    public void message_is_displayed(String string){
     Assert.assertEquals(string, landingPage.gerErrorMsg());
     driver.close();
 }

}
