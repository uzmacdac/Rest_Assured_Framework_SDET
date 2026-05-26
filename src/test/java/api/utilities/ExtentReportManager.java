package api.utilities;

import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager implements ITestListener {
	// public ExtentSparkReporter reporter;
	// public ExtentReports extent;
	// public ExtentTest test;

	public static ExtentReports getReportObject() {

		// ExtentReports , ExtentSparksReport



		String path = System.getProperty("user.dir") + "\\reports\\index.html";

		ExtentSparkReporter reporter = new ExtentSparkReporter(path);

		// Report Name
		reporter.config().setReportName("Rest Assured Result");

		//
		reporter.config().setDocumentTitle("Test Result");

		//
		ExtentReports extent = new ExtentReports();

		extent.attachReporter(reporter);

		extent.setSystemInfo("Tester", "Riya");

		return extent;
	}

}
