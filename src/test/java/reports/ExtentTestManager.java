package reports;



	import java.util.HashMap;
	import java.util.Map;

	import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

	public class ExtentTestManager {

	    static Map<Integer, ExtentTest> extentTestMap = new HashMap<>();
	    static ExtentReports extent = ExtentManager.getInstance();

	    public static ExtentTest getTest() {
	        return extentTestMap.get((int) (Thread.currentThread().getId()));
	    }

	    public static ExtentTest startTest(String testName) {
	        ExtentTest test = extent.createTest(testName);
	        extentTestMap.put((int) (Thread.currentThread().getId()), test);
	        return test;
	    }
	}
