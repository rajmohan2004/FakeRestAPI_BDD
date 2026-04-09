package activites_fakeRestApi;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "./src/test/java/fakeRestApi/Activity_fakeRestFeat.feature",
	    glue = "activites_fakeRestApi",
	    plugin = {"pretty", "html:target/cucumber-report.html"},
	    monochrome = true
	)
public class ActivityFakeRestRun extends AbstractTestNGCucumberTests {

}
