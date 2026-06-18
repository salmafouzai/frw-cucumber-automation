package com.e2etests.automation.page_objects;




import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.Select;


import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class RegisterPage {
	private ConfigFileReader configFileReader;
	
	
	
/**@FindBy**/
	
	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement firstname;
	
	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lastname;
	
	@FindBy(how = How.NAME, using = "phone")
	public static WebElement phone;
	
	@FindBy(how = How.ID, using = "userName")
	public static WebElement email;
	
	@FindBy(how = How.NAME, using = "address1")
	public static WebElement adresse;
	
	@FindBy(how = How.NAME, using = "city")
	public static WebElement city;
	
	@FindBy(how = How.NAME, using = "state")
	public static WebElement state;
	 
	@FindBy(how = How.NAME, using = "postalCode")
	public static WebElement postalCode;
	
	@FindBy(how = How.NAME, using = "country")
	public static WebElement country;
	
	@FindBy(how = How.ID, using = "email")
	public static WebElement username;
	
	@FindBy(how = How.NAME, using = "password")
	public static WebElement password ;
	
	@FindBy(how = How.NAME, using = "confirmPassword")
	public static WebElement confirmPassWord ;
	
	@FindBy (how = How.NAME, using = "submit")
	public static WebElement btnSubmit ;
	
	@FindBy(how = How.XPATH, using = "//font[contains(text(),'Thank you for registering.')]")
	public static WebElement successMessage;
	
	
	
	
	public RegisterPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
	}
/**Create Methods **/
	
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("home.url"));
	}
	
	public void fillFirstname(String name) {
		firstname.sendKeys(name);
	}
	
	public void fillLastname(String lastName) {
		lastname.sendKeys(lastName);
	}
	public void fillPhone(String Phone) {
		phone.sendKeys(Phone);
	}
	public void fillEmail(String Email) {
		email.sendKeys(Email);
	}
	public void fillAdress(String Adresse) {
		adresse.sendKeys(Adresse);
		}
	public void fillCity(String City) {
		city.sendKeys(City);
		}
	public void fillState(String State) {
		state.sendKeys(State);
		}
	public void fillPostalCode(String PostalCode) {
		postalCode.sendKeys(PostalCode);
		}
	public void fillcountry() {
		 Select countryList = new Select(country);
		 countryList.selectByValue("TUNISIA");
		}
	public void filluserName(String userName) {
		username.sendKeys(userName);
		}
	public void fillPassword(String Password) {
		password.sendKeys(Password);
		}
	public void fillconfirmPassword(String confirmPassword) {
		confirmPassWord.sendKeys(confirmPassword);
		}
	public void clicBtnSubmit() {
		btnSubmit.click();
}
}
