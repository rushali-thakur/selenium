package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
    WebDriver driver;

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }
    //productCatalogue

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement spinner;


    By productsBy = By.cssSelector(".mb-3");
    By addToCart = By.xpath("/button[contains(text(),'Cart')]");
    By toastMsg = By.id("toast-container");

    public List<WebElement> getProductList() {
        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String productName) {

        WebElement prod = products.stream()
                .filter(product -> product.findElement(By.cssSelector("b")).
                        getText().equals(productName)).findFirst()
                .orElse(null);
        return prod;
    }

    public void addProductToCart(String productName) {
        WebElement prod = driver.findElement(By.xpath("//b[contains(text(),'" + productName + "')]"
                + "/parent::h5/following-sibling::button[contains(text(),'Cart')]"));
        //WebElement prod = getProductByName(productName);
        prod.click();
        waitForElementToAppear(toastMsg);
        waitForElementToDisappear(spinner);
    }
}

