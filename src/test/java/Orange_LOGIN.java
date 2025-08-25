import Pages.OrangeHRM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Orange_LOGIN {

    WebDriver driver;

    @BeforeMethod
    public void setBroswer(){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64 (5)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @Test
    public void orange() throws InterruptedException {
        OrangeHRM pg = new OrangeHRM(driver);
        pg.orangeHRMLogin();
    }

    @AfterTest
    public void teardown(){
        if(driver!=null){
            driver.quit();
        }
    }
}
