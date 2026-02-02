package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import driver.DriverFactory;
import driver.DriverManager;
import utils.ConfigReader;
import utils.ExtentLogger;
import utils.Log;

public class BaseTest {
	private static final Logger log = Log.getLogger(BaseTest.class);
	
	@BeforeMethod
	@Parameters("browser")
	public static void setUp(@Optional String browser){
		//log.info("Launch browser: "+browser);
		String browserName = (browser != null)?browser:ConfigReader.getBrowser();
		WebDriver driver = DriverFactory.initDriver(browserName);
		DriverManager.setDriver(driver);
		DriverManager.getDriver().manage().window().maximize();
		log.info("Maximized the browser");
		DriverManager.getDriver().get(ConfigReader.getBaseUrl());
		//ExtentLogger.info("Browser Launched: "+browserName);
		DriverManager.getDriver().manage().timeouts()
						.implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.get("implicitWait"))));
	}
	
	@AfterMethod
	public static void tearDown(){
		if(DriverManager.getDriver() != null) {
			log.info("Closed the browser");
			//ExtentLogger.info("Closed the browser");
			DriverManager.getDriver().quit();
			DriverManager.unload();
		}
	}

}
