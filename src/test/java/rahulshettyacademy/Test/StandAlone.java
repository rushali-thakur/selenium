package rahulshettyacademy.Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class StandAlone {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String productName = "ZARA COAT 3";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		LandingPage landingPage = new LandingPage (driver);
		driver.findElement(By.id("userEmail")).sendKeys("rushalithakur0522@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("123456789");
		driver.findElement(By.id("login")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		System.out.println(prod);
		prod.findElement(By.xpath("(//div[@class='card-body']/button[contains(@class,'w-10')])[1]")).click();

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

		driver.findElement(By.xpath("(//button[contains(@class,'btn-custom')])[3]")).click();
		List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cartSection']//h3"));
		Boolean match = cartItems.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		/*wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".totalRow button")));
		driver.findElement(By.cssSelector(".totalRow button")).click();*/
		WebElement checkoutBtn = driver.findElement(By.cssSelector(".totalRow button"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",checkoutBtn);
		
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.
				xpath("(//section[contains(@class,'ta-results')]//button)[2]")));
		
		driver.findElement(By.xpath("(//section[contains(@class,'ta-results')]//button)[2]")).click();
		
		driver.findElement(By.xpath("(//input[contains(@class,'input')])[2]")).sendKeys("123");
		driver.findElement(By.xpath("(//input[contains(@class,'input')])[3]" )).sendKeys("rushali");
		driver.findElement(By.xpath("(//input[contains(@class,'input')])[4]")).sendKeys("rush123");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".action__submit")));
		driver.findElement(By.cssSelector(".action__submit")).click();
		String confirmMsg = driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
		
		
		
		
		
		
		
	}
}