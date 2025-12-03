package TestBase;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	public static WebDriver driver;
	public Logger log;
	WebDriver wait;
	@BeforeMethod
	public void setup(){
		
		log=LogManager.getLogger(this.getClass());
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.nykaa.com/");
	}
	
	
	
	
	/*@AfterMethod
	public void teardown() {
		driver.quit();
	}*/
}
