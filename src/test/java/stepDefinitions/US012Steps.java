package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import page.US012Page;
import utilities.Driver;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.util.List;

/**
 * US012 - Urun Detay Sayfasi Step Definitions
 *
 * @author Tural
 */
public class US012Steps {

    private final US012Page page = new US012Page();
    private final LoggerHelper logger = new LoggerHelper();

    // ===== LOGIN ADIMLARI =====

    @Given("Kullanici email {string} ve password {string} ile sisteme giris yapar")
    public void kullanici_email_ve_password_ile_sisteme_giris_yapar(String email, String password) {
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

        // Email gir
        page.emailInput.click();
        page.emailInput.clear();
        page.emailInput.sendKeys(email);
        logger.info("Email girildi: " + email);
        ReusableMethods.wait(1);

        // Password gir
        page.passwordInput.click();
        page.passwordInput.clear();
        page.passwordInput.sendKeys(password);
        logger.info("Password girildi");
        ReusableMethods.wait(1);

        // Sign In submit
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

    // ===== URUN SAYFASINA GIDIS (AC1) =====

    @When("Kullanici Category sayfasindan Men kategorisinden {string} urununu secer")
    public void kullanici_category_sayfasindan_men_kategorisinden_urununu_secer(String productName) {
        logger.info("Category -> Men -> " + productName + " urunu secilecek");
        ReusableMethods.wait(2);

        page.categoryNavIcon.click();
        logger.info("Category navbar ikonuna tiklandi");
        ReusableMethods.wait(2);

        page.menTitle.click();
        logger.info("Men basligina tiklandi");
        ReusableMethods.wait(2);

        ReusableMethods.scrollWithPartialContentDesc(productName);
        logger.info("Urun bulundu ve tiklandi: " + productName);
        ReusableMethods.wait(3);
    }

    @Then("Kullanici urun detay sayfasinin acildigini dogrular")
    public void kullanici_urun_detay_sayfasinin_acildigini_dogrular() {
        logger.info("Urun detay sayfasi acildi mi dogrulanir (White renk secimi ile)");
        ReusableMethods.wait(2);

        Assert.assertTrue("Urun detay sayfasi acilamadi - White renk secimi bulunamadi!",
                page.whiteColorOption.isDisplayed());

        page.whiteColorOption.click();
        logger.info("White renk secildi - urun detay sayfasi dogrulandi");
        ReusableMethods.wait(2);
    }

    // ===== AC2 - BASLIKLARIN GORUNURLUGU =====

    @Then("Kullanici urun sayfasinda Details, Videos, Review ve Shipping Return basliklarinin gorunur ve aktif oldugunu dogrular")
    public void kullanici_urun_sayfasinda_basliklarin_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("AC2 - 4 baslik gorunurluk ve aktiflik dogrulamasi");
        ReusableMethods.wait(2);

        // Once sayfayi asagi kaydirip Details sekmesini ekrana getir
        // scrollWithUiScrollableContentDesc tiklamaz, sadece scroll yapar
        logger.info("Sekmeleri gorunur kilmak icin sayfa asagi kaydirilir");
        ReusableMethods.scrollWithUiScrollableContentDesc("Details");
        ReusableMethods.wait(2);

        // Simdi 4 baslik da ekranda - dogrulama
        Assert.assertTrue("Details basligi gorunur degil!", page.detailsTab.isDisplayed());
        Assert.assertTrue("Details basligi aktif degil!", page.detailsTab.isEnabled());
        logger.info("Details basligi gorunur ve aktif");

        Assert.assertTrue("Videos basligi gorunur degil!", page.videosTab.isDisplayed());
        Assert.assertTrue("Videos basligi aktif degil!", page.videosTab.isEnabled());
        logger.info("Videos basligi gorunur ve aktif");

        Assert.assertTrue("Review basligi gorunur degil!", page.reviewTab.isDisplayed());
        Assert.assertTrue("Review basligi aktif degil!", page.reviewTab.isEnabled());
        logger.info("Review basligi gorunur ve aktif");

        Assert.assertTrue("Shipping & Return basligi gorunur degil!", page.shippingReturnTab.isDisplayed());
        Assert.assertTrue("Shipping & Return basligi aktif degil!", page.shippingReturnTab.isEnabled());
        logger.info("Shipping & Return basligi gorunur ve aktif");

        logger.info("AC2 dogrulamasi basarili - tum basliklar gorunur ve aktif");
    }

    // ===== AC3 - DETAILS BUTONU =====

    @When("Kullanici Details butonuna tiklar")
    public void kullanici_details_butonuna_tiklar() {
        logger.info("Details butonuna tiklanir");
        ReusableMethods.wait(1);
        page.detailsTab.click();
        logger.info("Details butonu tiklandi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Details icerigi goruntulendigini dogrular")
    public void kullanici_details_icerigi_goruntulendigini_dogrular() {
        logger.info("AC3 - Details icerik dogrulamasi");
        ReusableMethods.wait(1);
        Assert.assertTrue("Details basligi tiklamadan sonra gorunmuyor!",
                page.detailsTab.isDisplayed());
        logger.info("AC3 dogrulamasi basarili");
    }

    // ===== AC4 - VIDEOS BUTONU =====

    @When("Kullanici Videos butonuna tiklar")
    public void kullanici_videos_butonuna_tiklar() {
        logger.info("Videos butonuna tiklanir");
        ReusableMethods.wait(1);
        page.videosTab.click();
        logger.info("Videos butonu tiklandi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Videos icerigi goruntulendigini dogrular")
    public void kullanici_videos_icerigi_goruntulendigini_dogrular() {
        logger.info("AC4 - Videos icerik dogrulamasi");
        ReusableMethods.wait(1);
        Assert.assertTrue("Videos basligi tiklamadan sonra gorunmuyor!",
                page.videosTab.isDisplayed());
        logger.info("AC4 dogrulamasi basarili");
    }

    // ===== AC5 - REVIEW BUTONU =====

    @When("Kullanici Review butonuna tiklar")
    public void kullanici_review_butonuna_tiklar() {
        logger.info("Review butonuna tiklanir");
        ReusableMethods.wait(1);
        page.reviewTab.click();
        logger.info("Review butonu tiklandi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Review icerigi goruntulendigini dogrular")
    public void kullanici_review_icerigi_goruntulendigini_dogrular() {
        logger.info("AC5 - Review icerik dogrulamasi");
        ReusableMethods.wait(1);
        Assert.assertTrue("Review basligi tiklamadan sonra gorunmuyor!",
                page.reviewTab.isDisplayed());
        logger.info("AC5 dogrulamasi basarili");
    }

    // ===== AC6 - SHIPPING & RETURN BUTONU =====

    @When("Kullanici Shipping Return butonuna tiklar")
    public void kullanici_shipping_return_butonuna_tiklar() {
        logger.info("Shipping & Return butonuna tiklanir");
        ReusableMethods.wait(1);
        page.shippingReturnTab.click();
        logger.info("Shipping & Return butonu tiklandi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Shipping Return icerigi goruntulendigini dogrular")
    public void kullanici_shipping_return_icerigi_goruntulendigini_dogrular() {
        logger.info("AC6 - Shipping & Return icerik dogrulamasi");
        ReusableMethods.wait(1);
        Assert.assertTrue("Shipping & Return basligi tiklamadan sonra gorunmuyor!",
                page.shippingReturnTab.isDisplayed());
        logger.info("AC6 dogrulamasi basarili");
    }
}
