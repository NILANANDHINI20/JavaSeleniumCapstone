package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	public static ExtentReports extent;

	public static ExtentReports getReport() {
		if (extent == null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");

			reporter.config().setReportName("BSTACK DEMO Automation Report");
			reporter.config().setDocumentTitle("Automation Test Results");

			extent = new ExtentReports();
			extent.attachReporter(reporter);
		}
		return extent;
	}
}
