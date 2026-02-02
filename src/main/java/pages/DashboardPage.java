package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import driver.DriverManager;

public class DashboardPage extends BasePage {
	
	public DashboardPage() {
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	private String menuItemXpathTemplate = "//span[text()='%s']";
	
	@FindBy(xpath = "//h6[text()='Dashboard']")
	private WebElement labelDashboard;
	
	public boolean isDashboardDisplayed(){
		return isElementDisplayed(labelDashboard);
	}
	
	private By getMenuItemLocator(String itemName) {
        return By.xpath(String.format(menuItemXpathTemplate, itemName));
    }
	
	public boolean isMenuItemDisplayed(String itemName) {
		By labelMenuItem = getMenuItemLocator(itemName);
		return isElementDisplayed(labelMenuItem);
	}
	
	public boolean isMenuItemsDisplayed(String[] items, long timeout) {
		for(String itemName : items) {
			System.out.println(itemName);
			By labelMenuItem = getMenuItemLocator(itemName);
			if(!isElementDisplayed(labelMenuItem, timeout)) {
				return false;
			}
		}
		return true;
	}

}
