package com.e2etests.automation.step_definitions;

import static org.junit.jupiter.api.Assertions.assertTrue;



import com.e2etests.automation.page_objects.RegisterPage;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinitions {
	private RegisterPage registerPage ;

	public RegisterStepDefinitions () {
		this.registerPage = new RegisterPage();
	}
	

	@Given("je redrige vers la page d enregistrement")
	public void jeRedrigeVersLaPageDEnregistrement() {
		registerPage.goToUrl();
	    
	}
	@When("je saisie mon prenom {string}")
	public void jeSaisieMonPrenom(String name) {
		registerPage.fillFirstname(name);
	    
	}
	@When("je saisie mon nom de famille {string}")
	public void jeSaisieMonNomDeFamille(String lastName) {
		registerPage.fillLastname(lastName);
	}
	@When("je saisie mon num de telephone {string}")
	public void jeSaisieMonNumDeTelephone(String Phone) {
		registerPage.fillPhone(Phone); 
	}
	@When("je saisie mon adresse email {string}")
	public void jeSaisieMonAdresseEmail(String Email) {
	    registerPage.fillEmail(Email);
	}
	@When("je saisie mon adresse {string}")
	public void jeSaisieMonAdresse(String Adresse) {
	    registerPage.fillAdress(Adresse);
	}
	@When("je saisie mon gouvernerat {string}")
	public void jeSaisieMonGouvernerat(String City) {
	    registerPage.fillCity(City);
	}
	@When("je saisie mon district {string}")
	public void jeSaisieMonDistrict(String State) {
	    registerPage.fillState(State);
	}
	@When("je saisie le code postal {string}")
	public void jeSaisieLeCodePostal(String PostalCode) {
	    registerPage.fillPostalCode(PostalCode);
	}
	@When("je saisie la pays de residence")
	public void jeSaisieLaPaysDeResidence() {
	    registerPage.fillcountry();
	}
	
	
	@When("je saisie le userName {string}")
	public void jeSaisieLeUserName(String userName) {
	    registerPage.filluserName(userName);
	}

	@When("je saisie le mot de passe {string}")
	public void jeSaisieLeMotDePasse(String Password) {
	    registerPage.fillPassword(Password);
	}
	@When("je saisie une autre fois le mot de passe {string}")
	public void jeSaisieUneAutreFoisLeMotDePasse(String confirmPassword) {
	    registerPage.fillconfirmPassword(confirmPassword);
	}
	@When("je clique sur le bouton envoyer")
	public void jeCliqueSurLeBoutonEnvoyer() {
	   registerPage.clicBtnSubmit();
	}
	@Then("le compte est creer {string}")
	public void leCompteEstCreer(String text) {
		String message = RegisterPage.successMessage.getText();
		assertTrue(message.contains(text));
		
		
	}




}
