package listeneres;

import org.slf4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ConfigReader;
import utils.ExtentLogger;
import utils.ExtentManager;
import utils.Log;
import utils.ScreenshotUtil;


public class ExtentListener implements ITestListener {
	private static final Logger log = Log.getLogger(ConfigReader.class);
	private static ExtentReports extent = ExtentManager.getExtent();
	//private static  ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	//private static ExtentTest test = ExtentLogger.getTest();
	private long suiteStartTime;
	
	@Override
	public void onStart(ITestContext context) {
		log.info("Execution started.."+context.getName());
		suiteStartTime = System.currentTimeMillis();
		
		// Optional: add suite-level info
	    extent.setSystemInfo("Suite Name", context.getSuite().getName());
	    extent.setSystemInfo("Environment", "QA");
	    extent.setSystemInfo("Tester", "Jai Surya Gudla");
	    extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("OS", "Windows");
        extent.setSystemInfo("User", ConfigReader.get("username"));
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		log.info("Test started: "+result.getMethod().getMethodName());
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
		ExtentLogger.setTest(extentTest);
		ExtentTest test = ExtentLogger.getTest();
		test.info("Browser is Launched: "+ConfigReader.getBrowser());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("Test passed: "+result.getMethod().getMethodName());
		long duration = result.getEndMillis() - result.getStartMillis();
		ExtentTest test = ExtentLogger.getTest();
		test.info("Browser is closed: "+ConfigReader.getBrowser());
		test.info("Execution Time: " + duration + " ms");
		test.pass("Test passed");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		//log.error("Failed test: "+result.getMethod().getMethodName(), result.getThrowable());
		long duration = result.getEndMillis() - result.getStartMillis();
		ExtentTest test = ExtentLogger.getTest();
		test.fail(result.getThrowable());
		String screenshotPath = ScreenshotUtil.takeScrenshot(result.getMethod().getMethodName());
		test.addScreenCaptureFromPath(screenshotPath);
		test.info("Browser is closed: "+ConfigReader.getBrowser());
		test.info("Execution Time: " + duration + " ms");
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		//log.info("skipped test: "+result.getMethod().getMethodName());
		ExtentTest test = ExtentLogger.getTest();
		test.info("skipped test: "+result.getMethod().getMethodName());
		test.skip("Skipped Test");
	}
	
	@Override
	public void onFinish(ITestContext context) {
		long suiteEndTime = System.currentTimeMillis();
		long totalTime = suiteEndTime - suiteStartTime;
		extent.setSystemInfo("Total Execution Time", totalTime / 1000 + " seconds");
		extent.flush();
		log.info("Execution finished.."+context.getName());
	}
}
