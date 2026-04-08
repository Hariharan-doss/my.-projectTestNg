package testng;

import org.testng.ITestListener;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class report implements ITestListener {
	
	ExtentSparkReporter ext = new ExtentSparkReporter("C:\\Users\\HARI HARAN\\"
			+ "eclipse-workspace\\testng\\target\\report.html");
	
	

}
