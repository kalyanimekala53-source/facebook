package Runner3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"featureofproject/login5.feature"},
		glue= {"stepdefinations"},
		plugin= {"pretty",
				"html:target/cucumber-reports",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				 "rerun:target/failedrerun.txt"
				
		},
		
		
		tags="@SIT",
		monochrome=true
		)


public class Runnerclass3 extends AbstractTestNGCucumberTests


{

}
