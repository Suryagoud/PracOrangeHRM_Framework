package utils;

import org.slf4j.Logger;

import com.aventstack.extentreports.ExtentTest;


public class ExtentLogger {

    // Log4j logger
	private static final Logger log = Log.getLogger(ExtentLogger.class);
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

	public static ExtentTest getTest() {
		return test.get();
	}

    public static void info(String message) {
        log.info(message);          // Log4j
        if (test != null)
            test.get().info(message);   // ExtentReports
    }

    public static void pass(String message) {
        log.info("[PASS] " + message);
        if (test != null)
            test.get().pass(message);
    }

    public static void fail(String message) {
        log.error("[FAIL] " + message);
        if (test != null)
            test.get().fail(message);
    }

    public static void error(String message, Throwable t) {
        log.error(message, t);
        if (test != null)
            test.get().fail(message).fail(t);
    }
    
    public static void removeTest() {
        test.remove();
    }
}
