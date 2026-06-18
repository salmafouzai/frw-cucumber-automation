package com.e2etests.automation.step_definitions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.e2etests.automation.page_objects.AuthenticationPage;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class AuthenticationStepDefinitions {
	
	private AuthenticationPage authenticationPage ;

	public AuthenticationStepDefinitions () {
		this.authenticationPage = new AuthenticationPage();
	}

	@Given("je me connect a l application swagLabs")
	public void jeMeConnectALApplicationSwagLabs() {
		authenticationPage.login();
	    
	}
	@Then("je me redirige vers la page d acceuil {string}")
	public void jeMeRedirigeVersLaPageDAcceuil(String title) {
		
		String titlePage = AuthenticationPage.titlePage.getText();
		assertEquals(titlePage,title);
	}




}
