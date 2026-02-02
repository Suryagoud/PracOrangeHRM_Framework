package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class ScreenshotUtil {
	
	public static String takeScrenshot(String testName){
		WebDriver driver = DriverManager.getDriver();
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM_dd HH_mm_ss"));
		
		String destPath = System.getProperty("user.dir")+"/Screenshots/"+testName+"_"+timeStamp+".jpg";
		
		try {
			Files.createDirectories(Paths.get(System.getProperty("user.dir")+"/Screenshots"));
			Files.copy(src.toPath(), Paths.get(destPath));
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return destPath;
	}

}
