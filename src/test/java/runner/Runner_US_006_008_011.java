package runner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {
                "pretty",
                "json:target/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        features = "src/test/resources/Features",
        glue = {"stepDefinitions"},
        //tags = "@006",
        //tags = "@008V1",
        //tags = "@008V2",
        //tags = "@008V3",
        //tags = "@008V4",
        //tags = "@011",
        tags = "@011V22",


        dryRun =false


)
public class Runner_US_006_008_011 {

    // todo  maven repor icin
    //  testlere baslamadan once
    //  mvn clean test
    //  test sonrası
    //  allure serve target/allure-results
}