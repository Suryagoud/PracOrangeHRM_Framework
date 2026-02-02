package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseTest;
import dataProviders.LoginPageDataProvider;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExtentLogger;

//@Listeners(ExtentListener.class)
public class LoginTest extends BaseTest {
	private LoginPage loginPage;
	private DashboardPage dashboardPage;
	
	@BeforeMethod
	public void loginPageSetUp() {
		loginPage = new LoginPage();
		dashboardPage = new DashboardPage();
	}
	
	@Test(description = "Verify login page title")
	public void VerifyPageTitle() {
		String expectedPageTitle = "OrangeHRM";
		String actualPageTitle = driver.DriverManager.getDriver().getTitle();

		Assert.assertEquals(actualPageTitle, expectedPageTitle, "Page title not matched");
		ExtentLogger.info("Page Title Matched: "+actualPageTitle);
	}

	@Test(description = "Verify that Password label should exist in login page",
			priority = 1)
	public void verifyLabelUsername() {
		Assert.assertTrue(loginPage.isUserNameLabelDisplayed(), "UserName field is not displayed");
		if(loginPage.isUserNameLabelDisplayed()) {
			ExtentLogger.info("Username is displayed");
		}
	}
	
	@Test(description = "Verify that Username label should exist in login page",
			priority = 2)
	public void verifyLabelPassword() {
		Assert.assertTrue(loginPage.isPasswordLabelDisplayed(), "Password field is not displayed");
		if(loginPage.isPasswordLabelDisplayed()) {
			ExtentLogger.info("Password is displayed");
		}
	}
	
	@Test(description = "Verify that username field should exist and editable in login page",
			priority = 3)
	public void VerifyUserNameField() {
		Assert.assertTrue(loginPage.isUserNameEditable(), "Username field is not editable");
		if(loginPage.isUserNameEditable()) {
			ExtentLogger.info("Username field is Editable");
		}
		loginPage.enterUserName("Admin");
	}

	@Test(description = "Verify that username field should exist and editable in login page",
			priority = 4)
	public void VerifyPasswordField() {
		Assert.assertTrue(loginPage.isPasswordEditable(), "Password field is not editable");
		if(loginPage.isUserNameEditable()) {
			ExtentLogger.info("Password field is Editable");
		}
		loginPage.enterUserName("Admin");
	}

	@Test(description = "Verify login should success with valid credentials",
			priority = 3)
	@Parameters({"userName","password"})
	public void VerifyLoginWithValidCredentials(@Optional String userName, @Optional String password) {
		loginPage.login(userName, password);
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(),"dashboard is not displayed");
		//ExtentLogger.info("Dashboard is displayed");
	}
	
	@Test(dataProvider = "invalidLoginCredentials", dataProviderClass = LoginPageDataProvider.class, priority = 4)
	public void verifyLoginWithInvalidCredentials(String userName, String password){
		loginPage.login(userName, password);
		Assert.assertTrue(loginPage.isErrorMsgDisplayed(),"'invalid credentials' error message is not displayed");
		/*
		 * if(loginPage.isErrorMsgDisplayed()) {
		 * ExtentLogger.info("Errot message is displayed"); }
		 */
	}
}
