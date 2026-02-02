package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;

import utils.Log;

public class DriverFactory {
	private static final Logger log = Log.getLogger(DriverFactory.class);
	
	public static WebDriver initDriver(String browserType){
		WebDriver driver;
		if(browserType.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else {
			log.error("UnSupported browser type: "+browserType,new IllegalArgumentException("UnSupported browser type: "+browserType));
			throw new IllegalArgumentException("UnSupported browser type: "+browserType);
		}
		log.info("Initialized driver: "+driver.getClass().getName());
		return driver;
	}

}
