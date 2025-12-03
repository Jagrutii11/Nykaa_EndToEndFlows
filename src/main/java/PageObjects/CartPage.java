package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class CartPage {

    WebDriver driver;
    Logger log;
    WebDriverWait wait;
    By deleteIcon = By.xpath("//button[@data-test-id='product-remove']");
    By removePopup = By.xpath("//div[contains(text(),'Remove Item from Bag')]");
    By yesBtn = By.xpath("//button[text()='Yes']");
    By startShoppingBtn = By.xpath("//button[text()='Start Shopping']");

    public CartPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void deleteItem() {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(deleteIcon));
        driver.findElement(deleteIcon).click();
        log.info("Clicked delete icon");

        WebElement popup = driver.findElement(removePopup);
        Assert.assertTrue(popup.isDisplayed(), "Remove warning popup not displayed");

        driver.findElement(yesBtn).click();
        log.info("Confirmed delete action");
    }

    public void clickStartShopping() {
    	//wait.until(ExpectedConditions.elementToBeClickable(startShoppingBtn)).click();
      //  log.info("Clicked Start Shopping button");
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(startShoppingBtn));

        // Scroll to make sure it is in center of view
       // ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

        // Small wait for animation
        wait.until(ExpectedConditions.elementToBeClickable(btn));

        // Click using JS because normal click does NOT work on side drawer
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

    }

    public void verifyRedirectedToHome() {
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, "https://www.nykaa.com/");
        log.info("Successfully redirected to homepage");
    }
}
