package dataProviders;

import org.testng.annotations.DataProvider;

public class LoginPageDataProvider {
	
	@DataProvider(name = "invalidLoginCredentials")
	public static Object[][] invalidLoginData(){
		 return new Object[][]{
	            {"admin", "admin1234"},
	            {"user", "user123"}
	        };
	}
}
