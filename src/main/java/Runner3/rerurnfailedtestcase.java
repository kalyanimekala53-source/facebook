package Runner3;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"@target/failedrerun.txt"},
		glue= {"stepdefinations"},
		plugin= {"pretty",
				"html:target/cucumber-reports",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				 "rerun:target/failedrerun.txt"
		},
                
		
		tags="@SIT",
		monochrome=true
		)


public class rerurnfailedtestcase extends AbstractTestNGCucumberTests


{

}
