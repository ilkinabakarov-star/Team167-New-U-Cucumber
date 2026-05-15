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
        tags = "@US11",
        dryRun = false,
        publish = true
)
public class Runner {

        // todo  maven repor icin
        //  testlere baslamadan once
        //  mvn clean
        //  test sonrası
        //  allure serve target/allure-results
}