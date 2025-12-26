package testRunner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features/fridayyet.feature",
        glue = "stepDefinitions",
        plugin = {"pretty","html:target/cucumber-report.html","json:target/cucumber.json"},
        monochrome = true
)
public class TestRunner {
}
