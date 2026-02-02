package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	private static ExtentReports extent;
	
	public static ExtentReports getExtent(){
		String timeStamp  = new SimpleDateFormat("yyyy_MM_dd HH_mm_ss").format(new Date());
		
		String reportPath = System.getProperty("user.dir")
		        						+ "/extentReports/OrangeHRMReport_" + timeStamp + ".html";
		if(extent == null) {
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
			sparkReporter.config().setReportName("OrangeHRM Test Execution Report");
			sparkReporter.config().setDocumentTitle("Automation Test Report");
			sparkReporter.config().setTheme(Theme.DARK);
			extent = new ExtentReports();
			extent.attachReporter(sparkReporter);
			// 🔹 SYSTEM INFO
            extent.setSystemInfo("Project", "OrangeHRM Automation");
		}
		return extent;
	}

}
