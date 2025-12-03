package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.apache.logging.log4j.Logger;

public class HomePage {

    WebDriver driver;
    Logger log;

    By searchBox = By.xpath("//input[@placeholder='Search on Nykaa']");

    public HomePage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
    }

    public void openURL(String url) {
        driver.get(url);
        log.info("Navigated to: " + url);
    }

    public void searchProduct(String productName) {
        WebElement search = driver.findElement(searchBox);
        search.sendKeys(productName + Keys.ENTER);
        log.info("Searching for product: " + productName);
    }
}
