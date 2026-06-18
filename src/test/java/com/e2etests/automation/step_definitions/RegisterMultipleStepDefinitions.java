package com.e2etests.automation.step_definitions;


import static org.junit.jupiter.api.Assertions.assertTrue;

import com.e2etests.automation.page_objects.RegisterMultiplePage;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterMultipleStepDefinitions {
	
	private RegisterMultiplePage registerMultiplePage ;

	public RegisterMultipleStepDefinitions () {
		this.registerMultiplePage = new RegisterMultiplePage();
	}
	

	@When("je saisie le prenom {string}")
	public void jeSaisieLePrenom(String firstname) {
		registerMultiplePage.fillFirstname(firstname);
	    
	}
	@When("je saisie le nom de famille {string}")
	public void jeSaisieLeNomDeFamille(String lastName) {
		registerMultiplePage.fillLastname(lastName);
	}
	@When("je saisie le num de telephone {string}")
	public void jeSaisieLeNumDeTelephone(String phone) {
		registerMultiplePage.fillPhone(phone);
	}
	@When("je saisie le adresse email {string}")
	public void jeSaisieLeAdresseEmail(String email) {
		registerMultiplePage.fillEmail(email);
	}
	@When("je saisie le adresse {string}")
	public void jeSaisieLeAdresse(String adress) {
		registerMultiplePage.fillAdress(adress);
	}
	@When("je saisie le gouvernerat {string}")
	public void jeSaisieLeGouvernerat(String city) {
		registerMultiplePage.fillCity(city);
	}
	@When("je saisie le district {string}")
	public void jeSaisieLeDistrict(String state) {
		registerMultiplePage.fillState(state);
	}
	@When("je saisie les code postal {string}")
	public void jeSaisieLesCodePostal(String postalcode) {
		registerMultiplePage.fillPostalCode(postalcode);

	}
	@When("je saisie les pays de residence")
	public void jeSaisieLesPaysDeResidence() {
		registerMultiplePage.fillcountry();
	}
	@When("je saisie l userName {string}")
	public void jeSaisieLUserName(String username) {
		registerMultiplePage.filluserName(username);
	}
	@When("je saisie l mot de passe {string}")
	public void jeSaisieLMotDePasse(String password) {
		registerMultiplePage.fillPassword(password);
	}
	@When("je saisie une deuxieme fois le mot de passe {string}")
	public void jeSaisieUneDeuxiemeFoisLeMotDePasse(String confimPassword) {
		registerMultiplePage.fillconfirmPassword(confimPassword);
	}
	@When("je clique sur le bouton envoyerr")
	public void jeCliqueSurLeBoutonEnvoyerr() {
		registerMultiplePage.clicBtnSubmit();
	}
	@Then("le compte est creer deux fois {string}")
	public void leCompteEstCreerDeuxFois(String message) {
		String messagec = RegisterMultiplePage.successMessage.getText();
		assertTrue(messagec.contains(message));
	}



	



}
