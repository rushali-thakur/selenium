package rahulshettyacademy.pageobjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertsPractice {
    public static void main(String[] args){
        WebDriver driver =  new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();

        driver.findElement(By.id("confirmbtn")).click();
        Alert alert = driver.switchTo().alert();
        //alert.accept();
        String str = alert.getText();
        System.out.println(str);
        alert.accept();

    }
}
