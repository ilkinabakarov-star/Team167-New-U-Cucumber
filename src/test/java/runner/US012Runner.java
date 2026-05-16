package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * US012 - Urun Detay Sayfasinda Detayli Bilgilere Ulasma test runner
 *
 * User Story:
 *   Bir kullanici olarak sayfada sectigim urun ile ilgili
 *   detayli bilgilere ulasabilmek istiyorum.
 *
 * Acceptance Criteria:
 *   AC1 - Ana sayfadan secilen urun sayfasina gecilebilmeli
 *   AC2 - Urun sayfasinda Details, Videos, Review, Shipping & Return basliklari gorunur ve aktif olmali
 *   AC3 - Details butonuna tiklandiginda Product Details basligi ve urune ait bilgiler goruntulenmeli
 *   AC4 - Videos butonuna tiklandiginda Product Videos basligi ve urune ait videolar goruntulenmeli
 *   AC5 - Review butonuna tiklandiginda Review basligi ve urune ait degerlendirmeler goruntulenmeli
 *   AC6 - Shipping & Return butonuna tiklandiginda kargo ve iade kosullari goruntulenmeli
 *
 * Calistirmadan once:
 *   - mvn clean
 * Calistirdiktan sonra rapor icin:
 *   - allure serve target/allure-results
 *
 * Calistirilan dosya: src/test/resources/Features/US012_ProductDetails.feature
 * Sadece @US012 etiketli senaryolari calistirir.
 *
 * @author Tural
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {
                "pretty",
                "json:target/cucumber-US012.json",
                "html:target/cucumber-html-report-US012.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        features = "src/test/resources/Features/US012_ProductDetails.feature",
        glue = {"stepDefinitions"},
        tags = "@US012",
        dryRun = false,
        publish = true
)
public class US012Runner {
}
