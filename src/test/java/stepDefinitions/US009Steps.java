package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import page.US009Page;
import utilities.Driver;
import utilities.OptionsMet;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.util.List;

/**
 * US009 - Kategoriler Basligi Altindaki Tum Kategorilerin Gorunurlugu
 * Step Definitions
 *
 * Acceptance Criteria:
 *   AC1 - Ana sayfa navbarinda Category ikonu gorunur ve aktif olmali
 *   AC2 - Men, Women, Juniors basliklari gorunur ve aktif olmali
 *   AC3 - Her kategori sayfasinda filtreleme ikonu gorunur ve aktif olmali
 *
 * @author Tural
 */
public class US009Steps {

    private final US009Page page = new US009Page();
    private final LoggerHelper logger = new LoggerHelper();

    // ===== LOGIN ADIMI =====

    @Given("Kullanici email {string} ve sifre {string} ile sisteme giris yapar")
    public void kullanici_email_ve_sifre_ile_sisteme_giris_yapar(String email, String password) {
        logger.info("Email ile login akisi baslatildi - email: " + email);
        ReusableMethods.wait(2);

        page.profileNavIcon.click();
        logger.info("Profile ikonuna tiklandi");
        ReusableMethods.wait(2);

        page.signInButtonFirst.click();
        logger.info("Sign In butonuna tiklandi");
        ReusableMethods.wait(2);

        // "Use Email Instead" butonu varsa tikla, yoksa zaten email modunda
        List<WebElement> emailToggleList = Driver.getAppiumDriver().findElements(
                AppiumBy.xpath("//android.view.View[@content-desc='*Use Email Instead']")
        );
        if (!emailToggleList.isEmpty()) {
            emailToggleList.get(0).click();
            logger.info("Use Email Instead butonuna tiklandi - email moduna gecildi");
            ReusableMethods.wait(2);
        } else {
            logger.info("Use Email Instead butonu yok - sayfa zaten email modunda");
        }

        page.emailInput.click();
        page.emailInput.clear();
        page.emailInput.sendKeys(email);
        logger.info("Email girildi: " + email);
        ReusableMethods.wait(1);

        page.passwordInput.click();
        page.passwordInput.clear();
        page.passwordInput.sendKeys(password);
        logger.info("Password girildi");
        ReusableMethods.wait(1);

        page.signInSubmitButton.click();
        logger.info("Sign In submit butonuna tiklandi");
        ReusableMethods.wait(5);

        // Login dogrulamasi
        List<WebElement> categoryCheck = Driver.getAppiumDriver().findElements(
                AppiumBy.accessibilityId("Category")
        );
        if (categoryCheck.isEmpty()) {
            throw new AssertionError("Login basarisiz! Category navbar ekranda yok. Email/password dogrulayin.");
        }
        logger.info("Login dogrulandi - ana sayfa Category navbar ile acildi");
    }

    // ===== AC1 - BOTTOM NAVBAR CATEGORY IKONU =====

    @Then("Kullanici bottom navbarda Category ikonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_bottom_navbarda_category_ikonun_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("AC1 - Bottom navbar Category ikonu gorunurluk ve aktiflik dogrulamasi");
        ReusableMethods.wait(2);

        Assert.assertTrue("Category navbar ikonu gorunur degil!", page.categoryNavIcon.isDisplayed());
        Assert.assertTrue("Category navbar ikonu aktif degil!", page.categoryNavIcon.isEnabled());

        logger.info("AC1 dogrulamasi basarili - Category ikonu gorunur ve aktif");
    }

    // ===== AC2 - CATEGORY SAYFASINDA BASLIKLAR =====

    @When("Kullanici bottom navbardan Category ikonuna tiklar")
    public void kullanici_bottom_navbardan_category_ikonuna_tiklar() {
        logger.info("Bottom navbar Category ikonuna tiklanir");
        ReusableMethods.wait(2);
        page.categoryNavIcon.click();
        logger.info("Category sayfasi acildi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Men, Women ve Juniors basliklarinin gorunur ve aktif oldugunu dogrular")
    public void kullanici_men_women_juniors_basliklarinin_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("AC2 - Men, Women, Juniors basliklari dogrulamasi");
        ReusableMethods.wait(2);

        Assert.assertTrue("Men basligi gorunur degil!", page.menTitle.isDisplayed());
        Assert.assertTrue("Men basligi aktif degil!", page.menTitle.isEnabled());
        logger.info("Men basligi gorunur ve aktif");

        Assert.assertTrue("Women basligi gorunur degil!", page.womenTitle.isDisplayed());
        Assert.assertTrue("Women basligi aktif degil!", page.womenTitle.isEnabled());
        logger.info("Women basligi gorunur ve aktif");

        Assert.assertTrue("Juniors basligi gorunur degil!", page.juniorsTitle.isDisplayed());
        Assert.assertTrue("Juniors basligi aktif degil!", page.juniorsTitle.isEnabled());
        logger.info("Juniors basligi gorunur ve aktif");

        logger.info("AC2 dogrulamasi basarili - tum basliklar gorunur ve aktif");
    }

    // ===== AC3 - HER KATEGORI SAYFASINDA FILTRELEME IKONU =====

    @When("Kullanici {string} kategorisine tiklar")
    public void kullanici_kategorisine_tiklar(String category) {
        logger.info(category + " kategorisine tiklanir");
        ReusableMethods.wait(2);

        switch (category) {
            case "Men":
                page.menTitle.click();
                break;
            case "Women":
                page.womenTitle.click();
                break;
            case "Juniors":
                page.juniorsTitle.click();
                break;
            default:
                throw new IllegalArgumentException("Bilinmeyen kategori: " + category);
        }
        logger.info(category + " kategorisi acildi");
        ReusableMethods.wait(3);
    }

    @Then("Kullanici acilan sayfada filtreleme ikonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_acilan_sayfada_filtreleme_ikonunun_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("Filtreleme ikonu gorunurluk ve aktiflik dogrulamasi");
        ReusableMethods.wait(2);

        Assert.assertTrue("Filtreleme ikonu gorunur degil!", page.filterIcon.isDisplayed());
        Assert.assertTrue("Filtreleme ikonu aktif degil!", page.filterIcon.isEnabled());

        logger.info("Filtreleme ikonu gorunur ve aktif - dogrulama basarili");
    }

    @And("Kullanici filtreleme ikonuna tiklar")
    public void kullanici_filtreleme_ikonuna_tiklar() {
        logger.info("Filtreleme ikonuna tiklanir - filtre paneli acilir");
        ReusableMethods.wait(1);
        page.filterIcon.click();
        logger.info("Filtreleme ikonu tiklandi");
        ReusableMethods.wait(2);
    }

    @And("Kullanici geri tusu ile filtre panelinden cikar")
    public void kullanici_geri_tusu_ile_filtre_panelinden_cikar() {
        logger.info("Geri tusu - filtre paneli kapatilir");
        ReusableMethods.wait(1);
        OptionsMet.KeyBack();
        ReusableMethods.wait(2);
        logger.info("Filtre paneli kapatildi - kategori sayfasina donuldu");
    }

    @And("Kullanici geri tusu ile kategori ana sayfasina doner")
    public void kullanici_geri_tusu_ile_kategori_ana_sayfasina_doner() {
        logger.info("Geri tusu - kategori ana sayfasina donulur");
        ReusableMethods.wait(1);
        OptionsMet.KeyBack();
        ReusableMethods.wait(2);
        logger.info("Kategori ana sayfasina donuldu");
    }
}