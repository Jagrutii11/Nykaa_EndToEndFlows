package PageObjects;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class ProductDetailPage {

    WebDriver driver;
    Logger log;
    WebDriverWait wait;
    By addToBagBtn = By.xpath("(//button//span[contains(text(),'Add to Bag')])[1]");
    By cartIcon = By.xpath("//button[@id='header-bag-icon']");

    public ProductDetailPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void switchToProductWindow(String parent) {

        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                log.info("Switched to product detail window");
                break;
            }
        }
    }

    public void clickAddToBag() {
        WebElement btn = driver.findElement(addToBagBtn);
        Assert.assertTrue(btn.isDisplayed(), "Add to Bag button not displayed!");
        
        wait.until(ExpectedConditions.elementToBeClickable(btn));
        btn.click();
        log.info("Clicked Add to Bag button");
    }

    public void openCart() {
        WebElement icon = driver.findElement(cartIcon);
        icon.click();
        log.info("Opened Cart page");
    }
}