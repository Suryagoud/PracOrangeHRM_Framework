package pages;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverManager;

public class BasePage {
	private WebDriver driver;
	private WebDriverWait wait;
	
	BasePage() {
		this.driver = DriverManager.getDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	protected void click(By locator) throws ElementClickInterceptedException {
		driver.findElement(locator).click();
	}

	protected void click(By locator, long timeout) throws ElementClickInterceptedException {
		//WaitUtils.waitForClickable(locator, timeout);
		driver.findElement(locator).click();
	}

	protected void click(WebElement element) throws ElementClickInterceptedException {
		element.click();
	}
	
	protected void click(WebElement element, long timeout) throws ElementClickInterceptedException {
		//WaitUtils.waitForClickable(element, timeout);
		element.click();
	}

	protected void type(WebElement element, String value) throws ElementNotInteractableException {
		element.sendKeys(value);
	}

	protected void type(WebElement element, long timeout, String value) throws ElementNotInteractableException {
		//WaitUtils.waitForvisibility(element, timeout);
		element.sendKeys(value);
	}

	protected void type(By locator, String value) throws ElementNotInteractableException {
		driver.findElement(locator).sendKeys(value);
	}

	protected void type(By locator, long timeout, String value) throws ElementNotInteractableException {
		//WaitUtils.waitForVisibility(locator, timeout);
		driver.findElement(locator).sendKeys(value);
	}

	protected boolean isElementDisplayed(By locator) throws NoSuchElementException {
		return driver.findElement(locator).isDisplayed();
	}

	protected boolean isElementDisplayed(By locator, long timeout) throws NoSuchElementException {
		//WaitUtils.waitForVisibility(locator, timeout);
		return driver.findElement(locator).isDisplayed();
	}

	protected boolean isElementDisplayed(WebElement element) throws NoSuchElementException {
		wait.until(ExpectedConditions.visibilityOf(element));
		return element.isDisplayed();
	}

	protected boolean isElementDisplayed(WebElement element, long timeout) throws NoSuchElementException {
		//WaitUtils.waitForvisibility(element, timeout);
		return element.isDisplayed();
	}

	protected boolean isEditable(WebElement element) throws NoSuchElementException {
		return element.isEnabled();
	}
	
	protected boolean isEditable(WebElement element, long timeout) throws NoSuchElementException {
		//WaitUtils.waitForvisibility(element, timeout);
		return element.isEnabled();
	}
}
