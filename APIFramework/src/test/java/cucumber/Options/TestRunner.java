package cucumber.Options;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.jupiter.api.Tags;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/features",
                glue={"stepDefinations"},
                plugin="json:target/jsonReports/cucumber-report.json" )
//plugin below is useful if i want to which scenario is executing and will display in output
//plugin = {"pretty", "html:target/cucumber-reports/report.html"},

public class TestRunner {
}
