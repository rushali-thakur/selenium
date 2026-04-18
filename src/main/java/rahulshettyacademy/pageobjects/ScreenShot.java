package rahulshettyacademy.pageobjects;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShot {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        WebElement element = driver.findElement(By.id("APjFqb"));
        //take screenshot of element
       File src =  element.getScreenshotAs(OutputType.FILE);
       //saving ss of element
        File destination = new File("C:/Users/Rushali Thakur/eclipse-workspace/screenshot.png");
        FileUtils.copyFile(src,destination);
        System.out.println("ss taken");
        driver.quit();



    }
}
