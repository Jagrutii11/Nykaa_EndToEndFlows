package utils;


	import java.io.File;
	import java.io.IOException;
	import java.nio.file.Files;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;

	public class ScreenshotUtils {

	    public static String captureScreenshot(WebDriver driver, String testName) {

	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	        String path = System.getProperty("user.dir") + 
	                "/screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";

	        File dest = new File(path);

	        try {
	            Files.copy(src.toPath(), dest.toPath());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return path;
	    }
	}