package runner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty",
                "json:target/cucumber.json",},
        features = "src/test/resources/Features",
        glue = {"stepDefinitions"},
        tags = "@006",
        //tags = "@006",
        //tags = "@006",
        dryRun =false


)
public class Runner_US_006_008_011 {
}