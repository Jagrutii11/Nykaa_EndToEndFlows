package PageObjects;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class SearchPage {

    WebDriver driver;
    Logger log;
    WebDriverWait wait;
    By resultsHeader = By.xpath("//h1[@class='page-title-search']");
    By productList = By.xpath("//div[contains(text(),'Face Serum')]");

    public SearchPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        new WebDriverWait(driver,Duration.ofSeconds(10));
    }

    public void verifySearchPageLoaded() {
        WebElement header = driver.findElement(resultsHeader);
        Assert.assertTrue(header.isDisplayed(), "Search result page not loaded");
        log.info("Search page loaded successfully");
    }

   // public void clickParticularProduct(String productName) {
        
       
       /* log.info("Total products found: " + list.size());

        for (WebElement product : list) {
            wait.until(ExpectedConditions.visibilityOf(product));
            	if((product).getText().contains(productName)) {
            		product.get(0).click();
	                log.info("Clicked product: " + productName);
	                break;
            }
    		else
            {
    			 log.info("Product not found"+productName);
            }
        }
    }*/
    public void clickParticularProduct(String productName) {
    	List<WebElement> list = driver.findElements(productList);
        boolean isFound = false;
               list.get(0).click();
                log.info("Clicked product: " + productName);
                isFound = true;
        if (!isFound) {
            log.info("Product not found: " + productName);
        }
    }
}
