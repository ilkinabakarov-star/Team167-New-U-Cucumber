package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * US009 - Kategoriler Basligi Altindaki Tum Kategorilerin Gorunurlugu
 *
 * User Story:
 *   Bir kullanici olarak Kategoriler basligi altinda sitede bulunan
 *   tum kategorileri gorebilmek istiyorum.
 *
 * Acceptance Criteria:
 *   AC1 - Ana sayfa navbarinda Category ikonu gorunur ve aktif olmali
 *   AC2 - Men, Women, Junior basliklari gorunur ve aktif olmali
 *   AC3 - Filtreleme ikonlari aktif olmalidir
 *
 * Calistirmadan once:
 *   - mvn clean
 * Calistirdiktan sonra rapor icin:
 *   - allure serve target/allure-results
 *
 * Calistirilan dosya: src/test/resources/Features/US009_Categories.feature
 * Sadece @US009 etiketli senaryolari calistirir.
 *
 * @author Tural
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {
                "pretty",
                "json:target/cucumber-US009.json",
                "html:target/cucumber-html-report-US009.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        features = "src/test/resources/Features/US009_Categories.feature",
        glue = {"stepDefinitions"},
        tags = "@US009",
        dryRun = false,
        publish = true
)
public class US009Runner {
}
