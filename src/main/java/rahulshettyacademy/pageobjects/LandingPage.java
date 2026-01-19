package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		//pageFactory
		
		@FindBy(id="userEmail")
		WebElement userEmailID;
		
		@FindBy(id="userPassword")
		WebElement usersPassword;
		
		@FindBy(id="login")
		WebElement submit;
		
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMassage;
		
		public ProductCatalogue ApplicationLogin(String email, String passsword) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("document.body.style.zoom='70%'");
			userEmailID.sendKeys(email);
			usersPassword.sendKeys(passsword);
			submit.click(); 
	
			ProductCatalogue prductcatalogue = new ProductCatalogue(driver);
			return prductcatalogue;
		}
		public String gerErrorMsg() {
			waitForWebElementToAppear(errorMassage);
			return errorMassage.getText();
		}
		public void goTo() {
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		}
		
		
}

