package utils;

import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import config.ConfigLoader;

public class ExtentManager {
	private static ExtentReports extent;

	public static ExtentReports getInstance() {
		if (extent == null) {
			String reportPath = ConfigLoader.get("reportsDir") + "/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			//spark.loadXMLConfig(ExtentManager.class.getClassLoader().getResource("extent-config.xml"));
			try {
				spark.loadXMLConfig(new File("src/test/resources/extent-config.xml"));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			extent = new ExtentReports();
			extent.attachReporter(spark);
		}
		return extent;
	}
}