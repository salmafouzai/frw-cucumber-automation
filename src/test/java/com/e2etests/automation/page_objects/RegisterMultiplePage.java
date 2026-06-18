package com.e2etests.automation.page_objects;




import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.Select;


import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class RegisterMultiplePage {
	private ConfigFileReader configFileReader;
	
	
	
/**@FindBy**/
	
	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement fname;
	
	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lname;
	
	@FindBy(how = How.NAME, using = "phone")
	public static WebElement mobile;
	
	@FindBy(how = How.ID, using = "userName")
	public static WebElement emailadresse;
	
	@FindBy(how = How.NAME, using = "address1")
	public static WebElement adresse;
	
	@FindBy(how = How.NAME, using = "city")
	public static WebElement cityc;
	
	@FindBy(how = How.NAME, using = "state")
	public static WebElement statec;
	 
	@FindBy(how = How.NAME, using = "postalCode")
	public static WebElement postalCodec;
	
	@FindBy(how = How.NAME, using = "country")
	public static WebElement countryc;
	
	@FindBy(how = How.ID, using = "email")
	public static WebElement usernamec;
	
	@FindBy(how = How.NAME, using = "password")
	public static WebElement passwordc ;
	
	@FindBy(how = How.NAME, using = "confirmPassword")
	public static WebElement confirmPassWordc ;
	
	@FindBy (how = How.NAME, using = "submit")
	public static WebElement btnSubmit ;
	
	@FindBy(how = How.CSS, using = "p:nth-child(3) font:nth-child(1) b:nth-child(1)")
	public static WebElement successMessage;
	
	
	
	
	public RegisterMultiplePage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
	}
/**Create Methods **/
	
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("home.url"));
	}
	
	public void fillFirstname(String firstname) {
		fname.sendKeys(firstname);
	}
	
	public void fillLastname(String lastName) {
		lname.sendKeys(lastName);
	}
	public void fillPhone(String Phone) {
		mobile.sendKeys(Phone);
	}
	public void fillEmail(String email) {
		emailadresse.sendKeys(email);
	}
	public void fillAdress(String adress) {
		adresse.sendKeys(adress);
		}
	public void fillCity(String city) {
		cityc.sendKeys(city);
		}
	public void fillState(String state) {
		statec.sendKeys(state);
		}
	public void fillPostalCode(String postalcode) {
		postalCodec.sendKeys(postalcode);
		}
	public void fillcountry() {
		 Select countryList = new Select(countryc);
		 countryList.selectByValue("TUNISIA");
		}
	public void filluserName(String username) {
		usernamec.sendKeys(username);
		}
	public void fillPassword(String password) {
		passwordc.sendKeys(password);
		}
	public void fillconfirmPassword(String confimPassword) {
		confirmPassWordc.sendKeys(confimPassword);
		}
	public void clicBtnSubmit() {
		btnSubmit.click();
}
}
