package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {
	
	WebDriver driver;
	public ConfirmationPage(WebDriver driver) {
		super(driver);//assign driver to abstractClass which is parent class
		this.driver=driver;//driver assiginig to current class
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//h1[@class='hero-primary']")
	WebElement confirmMsg;
	
	public String getConfirmationMessage() {
		return confirmMsg.getText();
	}
	
		
}
