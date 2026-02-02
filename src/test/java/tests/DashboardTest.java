package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class DashboardTest extends BaseTest {
	private LoginPage loginPage;
	private DashboardPage dashboardPage;
	
	@BeforeMethod
	private void dashboardSetup() {
		loginPage = new LoginPage();
		dashboardPage = new DashboardPage();
	}
	
	@Test(description = "Verify Menu items in dashboard page")
	public void verifyMenuItem() {
		loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		if(dashboardPage.isDashboardDisplayed()) {
			Assert.assertTrue(dashboardPage.isMenuItemDisplayed("Leave"), "Menu item not displayed");
		}
	}

	@Test(description = "Verify Menu items in dashboard page")
	public void verifyMenuItems() {
		loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		String[] menuItems = {
								"Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard",
								"Directory", "Maintenance", "Claim", "Buzz"
							 };
		if(dashboardPage.isDashboardDisplayed()) {
			Assert.assertTrue(dashboardPage.isMenuItemsDisplayed(menuItems, Long.parseLong(ConfigReader.get("timeout"))), "Menu item not displayed");
		}
	}

}
