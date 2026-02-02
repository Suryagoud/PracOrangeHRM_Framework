package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import driver.DriverManager;
import utils.ExtentLogger;

public class LoginPage extends BasePage {
	
	public LoginPage(){
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	//Locators using TestNg
	@FindBy(xpath = "//label[text()='Username']")
	private WebElement labelUserName;

	@FindBy(xpath = "//label[text()='Password']")
	private WebElement labelPassword;

	@FindBy(name = "username")
	private WebElement usernameElement;

	@FindBy(name = "password")
	private WebElement passwordElement;

	@FindBy(xpath = "//button[normalize-space(text()='Login')]")
	private WebElement loginElement;

	@FindBy(xpath = "//p[text()='Invalid credentials']")
	private WebElement labelErrMsg;
	
	//Actions
		public boolean isUserNameLabelDisplayed() {
			return isElementDisplayed(labelUserName);
		}

		public boolean isUserNameLabelDisplayed(long timeout) {
			return isElementDisplayed(labelUserName, timeout);
		}

		public boolean isPasswordLabelDisplayed() {
			return isElementDisplayed(labelPassword);
		}

		public boolean isPasswordLabelDisplayed(long timeout) {
			return isElementDisplayed(labelPassword, timeout);
		}

		public boolean isUserNameEditable() {
			return isEditable(labelUserName);
		}
		
		public boolean isUserNameEditable(long timeout) {
			return isEditable(labelUserName, timeout);
		}
		
		public boolean isPasswordEditable() {
			return isEditable(labelPassword);
		}
		
		public boolean isPasswordEditable(long timeout) {
			return isEditable(labelPassword, timeout);
		}

		public void enterUserName(String username) {
			ExtentLogger.info("Entered username: "+username);
			type(usernameElement, username);
		}

		public void enterPassword(String password) {
			ExtentLogger.info("Entered Password: "+password);
			type(passwordElement, password);
		}

		public void clickLogin() {
			ExtentLogger.info("Clicked on login button");
			click(loginElement);
		}

		public void clickLogin(long timeout) {
			//WaitUtils.waitForClickable(loginElement, timeout);
			ExtentLogger.info("Clicked on login button");
			click(loginElement);
		}
		
		public void login(String username, String password) {
			if(this.isUserNameLabelDisplayed() && this.isEditable(usernameElement)) {
				this.enterUserName(username);
				if(this.isPasswordLabelDisplayed() && this.isEditable(passwordElement)) {
					this.enterPassword(password);
				}
				if(isElementDisplayed(loginElement) && this.isEditable(loginElement)) {
					this.clickLogin();
				}
			}
		}
		
		public boolean isErrorMsgDisplayed() {
			return isElementDisplayed(labelErrMsg);
		}
}
