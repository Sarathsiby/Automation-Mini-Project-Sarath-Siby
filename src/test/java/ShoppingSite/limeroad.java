package ShoppingSite;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class limeroad {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    @Parameters("browser")
    public void browserSetup(String browser) {
        if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.get("https://www.limeroad.com/");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 0)
    public void openMenSection() {
        driver.findElement(By.xpath("//p[text()='Men']")).click();
    }

    @Test(priority = 1)
    public void selectCategory() {
        WebElement a = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//img[@id='691c663c107665fdcfadf452']")));
        a.click();
    }

    @Test(priority = 2)
    public void selectProduct() {
        WebElement b = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//img[contains(@src,'product')])[1]")));
        b.click();
    }

    @Test(priority = 3)
    public void chooseSize() {
        WebElement c = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@id='size_39302494']")));
        c.click();
    }

    @Test(priority = 4)
    public void addToCartAndBuy() throws InterruptedException {
        WebElement d = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='ADD TO CART']")));
        d.click();

        WebElement e = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='BUY NOW']")));
        e.click();

        Thread.sleep(3000);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}