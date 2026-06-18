package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class AuthenticationPage {
	
	
private ConfigFileReader configFileReader;
	
	/**@FindBy**/
@FindBy(how = How.ID, using = "user-name")
public static WebElement username;

@FindBy(how = How.ID, using = "password")
public static WebElement password;


@FindBy(how = How.ID, using = "login-button")
public static WebElement loginButton;

@FindBy(how = How.XPATH, using = "//span[@class='title']")
public static WebElement titlePage;

@FindBy(how = How.XPATH, using = "//h3[@data-test=\'error\']")
public static WebElement errorMessage;



public AuthenticationPage() {
	PageFactory.initElements(Setup.getDriver(), this);
	this.configFileReader = new ConfigFileReader();
}

/**Create Methods **/

public void login() {
	Setup.getDriver().get(configFileReader.getProperties("home.url"));
	username.clear();
	username.sendKeys(configFileReader.getProperties("home.username"));
	password.clear();
	password.sendKeys(configFileReader.getProperties("home.password"));
	loginButton.click();
}

//public void goToUrl() {
//	Setup.getDriver().get(configFileReader.getProperties("home.url"));
//}
//
//public void fillUserName() {
//	username.clear();
//	username.sendKeys(configFileReader.getProperties("home.username"));
//}
//	public void fillPassword() {
//		password.clear();
//		password.sendKeys(configFileReader.getProperties("home.password"));
//}
//	public void clicLoginBtn() {
//		loginButton.click();
//	}
}
