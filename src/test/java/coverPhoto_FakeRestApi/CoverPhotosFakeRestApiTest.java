package coverPhoto_FakeRestApi;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "./src/test/java/coverPhotos_fakeRestApi/CoverPhotoFakeRest.feature",
	    glue = "coverPhotos_FakeRestApi",
	    plugin = {"pretty", "html:target/cucumber-report.html"},
	    monochrome = true
	)
public class CoverPhotosFakeRestApiTest extends AbstractTestNGCucumberTests{

}
