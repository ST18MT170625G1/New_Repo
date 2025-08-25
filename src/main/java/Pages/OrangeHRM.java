package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHRM {
    WebDriver driver;

    By First_name = By.name("username");
    By Password = By.name("password");
    By Login = By.xpath("//button[normalize-space()='Login']");

    public OrangeHRM(WebDriver idriver){
        driver = idriver;
    }

    public void orangeHRMLogin() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(First_name).sendKeys("Admin");
        Thread.sleep(5000);
        driver.findElement(Password).sendKeys("admin123");
        Thread.sleep(5000);
        driver.findElement(Login).click();
    }
}
