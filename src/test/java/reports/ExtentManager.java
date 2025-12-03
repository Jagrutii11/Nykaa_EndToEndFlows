package reports;



	import java.text.SimpleDateFormat;
	import java.util.Date;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentManager {

	    public static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {
	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	            String reportPath = System.getProperty("user.dir") + "/reports/NykaaReport_" + timestamp + ".html";

	            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

	            spark.config().setReportName("Nykaa Automation Report");
	            spark.config().setDocumentTitle("Nykaa Test Execution");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);

	            extent.setSystemInfo("Tester", "Jagruti Rupnawar");
	            extent.setSystemInfo("Browser", "Chrome");
	        }
	        return extent;
	    }
	}