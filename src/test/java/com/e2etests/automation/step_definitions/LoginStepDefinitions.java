package com.e2etests.automation.step_definitions;


import static org.junit.jupiter.api.Assertions.assertEquals; 
import com.e2etests.automation.page_objects.LoginPage;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinitions {
	
	private LoginPage loginPage ;

	public LoginStepDefinitions () {
		this.loginPage = new LoginPage();
	}

	@Given("je me connect sur lapplication Mercury")
	public void jeMeConnectSurLapplicationMercury() {
    loginPage.goToUrl();
	}

	@When("je saisie le username {string}")
	public void jeSaisieLeUsername(String name) {
		loginPage.fillUserName(name);

	}

	@When("je saisie le passeword {string}")
	public void jeSaisieLePasseword(String password) {
		loginPage.fillPassword(password);
	}

	@When("je clique sur le bouton submit")
	public void jeCliqueSurLeBoutonSubmit() {
		loginPage.clicBtnSubmit();
	}

	@Then("je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String text) {
		
		String message = LoginPage.welcomeMsg.getText();
		assertEquals(message,text);
		

	}

}
