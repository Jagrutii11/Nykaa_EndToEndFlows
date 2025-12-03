package TestCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.CartPage;
import PageObjects.HomePage;
import PageObjects.ProductDetailPage;
import PageObjects.SearchPage;
import TestBase.BaseClass;



public class NykaaTest extends BaseClass {

    @Test
    public void verifyNykaaFlow() {
    	log.info("******** Starting TC01_AccountRegistrationTest *********");
    	
        HomePage home = new HomePage(driver, log);
        SearchPage search = new SearchPage(driver, log);
        ProductDetailPage details = new ProductDetailPage(driver, log);
        CartPage cart = new CartPage(driver, log);

        home.openURL("https://www.nykaa.com/");
        home.searchProduct("vitamin c serum for face");
        log.info("Searching the product into serach Bar");
        search.verifySearchPageLoaded();
        search.clickParticularProduct("Dot & Key 10% Vitamin C");

        String parent = driver.getWindowHandle();
        details.switchToProductWindow(parent);
        log.info("Switched to product window");
        details.clickAddToBag();
        details.openCart();
        log.info("Clicked on cart option");
        cart.deleteItem();
        log.info("clicked on delete button");
        cart.clickStartShopping();
        cart.verifyRedirectedToHome();

        
    }
}

