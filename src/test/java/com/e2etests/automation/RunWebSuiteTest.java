package com.e2etests.automation;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE; 
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"C:\\Users\\salma\\eclipse-workspace\\AutomationQA\\src\\spec\\features\\features_files"},
		plugin = {"pretty","html:target/cucumber-report.html","json:target/cucumber-report.json"},
		tags = ("@login_valide"),
		//glue = {"com.e2etests.automation.step_definitions"},
		monochrome = true, 
		snippets = CAMELCASE
		)
public class RunWebSuiteTest {

}



