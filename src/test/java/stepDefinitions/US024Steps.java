package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.US024Page;
import utilities.Driver;
import utilities.OptionsMet;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.time.Duration;
import java.util.List;

/**
 * US024 - Odeme Sayfasi Step Definitions
 * Yenileme tuzağından arındırılmış, pürüzsüz scroll ve ardışık geri dönme adımlı tam sürüm.
 * @author Tural
 */
public class US024Steps {

    private final US024Page page = new US024Page();
    private final LoggerHelper logger = new LoggerHelper();

    // ===== LOGIN ADIMI =====
    @Given("Kullanici US024 icin email {string} ve sifre {string} ile sisteme giris yapar")
    public void kullanici_us024_icin_email_ve_sifre_ile_sisteme_giris_yapar(String email, String password) {
        logger.info("US024 - Email ile login akisi baslatildi");

        page.profileNavIcon.click();
        page.signInButtonFirst.click();

        List<WebElement> emailToggleList = Driver.getAppiumDriver().findElements(
                By.xpath("//android.view.View[@content-desc='*Use Email Instead']")
        );
        if (!emailToggleList.isEmpty()) {
            emailToggleList.get(0).click();
        }

        page.emailInput.click();
        page.emailInput.clear();
        page.emailInput.sendKeys(email);

        page.passwordInput.click();
        page.passwordInput.clear();
        page.passwordInput.sendKeys(password);

        try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
        page.signInSubmitButton.click();

        logger.info("Giris yapildi, ana sayfanin yuklenmesi dinamik olarak bekleniyor...");

        boolean isLoaded = false;
        for (int i = 0; i < 15; i++) {
            List<WebElement> categoryCheck = Driver.getAppiumDriver().findElements(
                    AppiumBy.accessibilityId("Category")
            );
            if (!categoryCheck.isEmpty()) {
                isLoaded = true;
                break;
            }
            ReusableMethods.wait(1);
        }

        try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}

        if (!isLoaded) {
            throw new AssertionError("Login basarisiz! 15 saniye beklendi ancak Category navbar ekranda gorulemedi.");
        }
        logger.info("Login basarili! Ana sayfa ve Category navbar ekranda goruldu.");
    }

    // ===== URUN SECIMI VE SEPETE EKLEME =====
    @When("Kullanici US024 icin Category sayfasindan Men kategorisinden {string} urununu secer")
    public void kullanici_us024_icin_category_sayfasindan_men_kategorisinden_urununu_secer(String productName) {
        page.categoryNavIcon.click();
        page.menTitle.click();
        ReusableMethods.scrollWithPartialContentDesc(productName);
    }

    @And("Kullanici White renk secimi yapar")
    public void kullanici_white_renk_secimi_yapar() {
        Assert.assertTrue(page.whiteColorOption.isDisplayed());
        page.whiteColorOption.click();
    }

    @And("Kullanici sayfayi asagi kaydirip urunu sepete ekler")
    public void kullanici_sayfayi_asagi_kaydirip_urunu_sepete_ekler() {
        try { OptionsMet.swipe(700, 2200, 700, 1200); } catch (Exception ignored) {}
        Assert.assertTrue(page.addToCartButton.isDisplayed());
        page.addToCartButton.click();
    }

    @And("Kullanici sepet ikonuna tiklayarak sepete gider")
    public void kullanici_sepet_ikonuna_tiklayarak_sepete_gider() {
        logger.info("Pixel 7 Pro sag alt kosedeki turuncu sepet butonuna koordinat ile tiklaniyor...");
        int targetX = 1277;
        int targetY = 2873;

        try {
            ReusableMethods.wait(3);
            OptionsMet.swipe(targetX, targetY, targetX, targetY);
            logger.info("Koordinat tetiklemesiyle sepet ikonuna başarıyla tıklandı.");
            ReusableMethods.wait(2);
        } catch (Exception e) {
            throw new AssertionError("Sepet butonuna tıklanırken hata oluştu! Detay: " + e.getMessage());
        }
    }

    // ===== CHECKOUT VE ADRES YONETIMI =====
    @When("Kullanici Proceed to Checkout butonuna tiklar")
    public void kullanici_proceed_to_checkout_butonuna_tiklar() {
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(10));
        WebElement proceedBtn = wait.until(ExpectedConditions.elementToBeClickable(page.proceedToCheckoutButton));
        proceedBtn.click();
    }

    @And("Kullanici Shipping Address kismindaki Edit butonuna tiklar")
    public void kullanici_shipping_address_kismindaki_edit_butonuna_tiklar() {
        page.shippingAddressEditButton.click();
    }

    @And("Kullanici Add New Address butonuna tiklar")
    public void kullanici_add_new_address_butonuna_tiklar() {
        page.addNewAddressButton.click();
    }

    // ===== ADRES FORMU DOLDURMA =====
    @When("Kullanici adres formundaki Full Name alanina {string} yazar")
    public void kullanici_adres_formundaki_full_name_alanina_yazar(String fullName) {
        page.fullNameInput.click();
        page.fullNameInput.clear();
        page.fullNameInput.sendKeys(fullName);
    }

    @And("Kullanici adres formundaki Email alanina {string} yazar")
    public void kullanici_adres_formundaki_email_alanina_yazar(String email) {
        page.addressEmailInput.click();
        page.addressEmailInput.clear();
        page.addressEmailInput.sendKeys(email);
        try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
    }

    @And("Kullanici telefon alan kodunu {string} olarak secer")
    public void kullanici_telefon_alan_kodunu_secer(String code) {
        page.phoneCountryCodeButton.click();
        selectFromDropdown(code);
        try { OptionsMet.swipe(500, 500, 500, 500); } catch (Exception ignored) {}
    }

    @And("Kullanici telefon numarasi alanina {string} yazar")
    public void kullanici_telefon_numarasi_alanina_yazar(String phone) {
        logger.info("Telefon numarasi alanina yaziliyor: " + phone);
        try {
            WebElement phoneField = Driver.getAppiumDriver().findElement(By.xpath("(//android.widget.EditText)[3]"));
            org.openqa.selenium.Point loc = phoneField.getLocation();
            org.openqa.selenium.Dimension size = phoneField.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));

            phoneField.clear();
            phoneField.sendKeys(phone);
            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
        } catch (Exception e) {
            throw new AssertionError("Telefon alanına ulaşılamadı!");
        }
    }

    @And("Kullanici Country dropdown'undan {string} secer")
    public void kullanici_country_dropdown_undan_secer(String country) {
        page.countryDropdown.click();
        selectFromDropdown(country);
    }

    @And("Kullanici State dropdown'undan {string} secer")
    public void kullanici_state_dropdown_undan_secer(String state) {
        page.stateDropdown.click();
        selectFromDropdown(state);
    }

    @And("Kullanici City dropdown'undan {string} secer")
    public void kullanici_city_dropdown_undan_secer(String city) {
        page.cityDropdown.click();
        selectFromDropdown(city);
    }

    @And("Kullanici Zip Code alanina {string} yazar")
    public void kullanici_zip_code_alanina_yazar(String zip) {
        try { OptionsMet.swipe(700, 2000, 700, 1300); } catch (Exception ignored) {}
        ReusableMethods.wait(1);

        try {
            WebElement zipField = Driver.getAppiumDriver().findElement(By.xpath("(//android.widget.EditText)[4]"));
            org.openqa.selenium.Point loc = zipField.getLocation();
            org.openqa.selenium.Dimension size = zipField.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));

            zipField.clear();
            zipField.sendKeys(zip);
            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
        } catch (Exception e) {
            throw new AssertionError("Zip Code giriş alanına yazılamadı!");
        }
    }

    @And("Kullanici Street Address alanina {string} yazar")
    public void kullanici_street_address_alanina_yazar(String street) {
        try { OptionsMet.swipe(700, 2000, 700, 1300); } catch (Exception ignored) {}
        ReusableMethods.wait(1);

        try {
            WebElement streetField = Driver.getAppiumDriver().findElement(By.xpath("(//android.widget.EditText)[5]"));
            org.openqa.selenium.Point loc = streetField.getLocation();
            org.openqa.selenium.Dimension size = streetField.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));

            streetField.clear();
            streetField.sendKeys(street);
            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
        } catch (Exception e) {
            throw new AssertionError("Street Address alanına yazılamadı!");
        }
    }

    // ===== ADRES SECIMI VE GERI DONUS =====
    @And("Kullanici geri donerek kayitli adresi secer")
    public void kullanici_geri_donerek_kayitli_adresi_secer() {
        try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}

        try { OptionsMet.swipe(700, 2200, 700, 1000); } catch (Exception ignored) {}
        ReusableMethods.wait(1);

        try {
            WebElement addAddressBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc='Add Address']"));
            addAddressBtn.click();
            logger.info("Add Address butonuna basildi, form onaylandi.");
        } catch (Exception e) {
            OptionsMet.KeyBack();
        }

        ReusableMethods.wait(1);
        OptionsMet.KeyBack();
        ReusableMethods.wait(2);

        try {
            org.openqa.selenium.Point loc = page.profileAddressCard.getLocation();
            org.openqa.selenium.Dimension size = page.profileAddressCard.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));
            logger.info("Girilen guncel adres karti basariyla secildi.");
        } catch (Exception e) {
            throw new AssertionError("profileAddressCard hiyerarşide bulunamadı!");
        }
    }

    // ===== ODEME ADIMLARI =====
    @And("Kullanici Save and Pay butonuna tiklar")
    public void kullanici_save_and_pay_butonuna_tiklar() {
        try { OptionsMet.swipe(700, 2200, 700, 1200); } catch (Exception ignored) {}
        ReusableMethods.wait(1);

        try {
            // image_44a908.png üzerindeki mükerrer çağrı hatası düzeltildi
            org.openqa.selenium.Point loc = page.savePayButton.getLocation();
            org.openqa.selenium.Dimension size = page.savePayButton.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));
            logger.info("Save & Pay basariyla tiklandi.");
        } catch (Exception e) {
            throw new AssertionError("Save & Pay butonu bulunamadı!");
        }
    }

    @And("Kullanici odeme yontemi olarak Stripe secer")
    public void kullanici_odeme_yontemi_olarak_stripe_secer() {
        page.stripeOption.click();
        logger.info("Stripe odeme yontemi secildi.");
    }

    @Then("Kullanici Confirm Order butonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_confirm_order_butonunun_gorunur_ve_aktif_oldugunu_dogrular() {
        try { OptionsMet.swipe(700, 2000, 700, 1200); } catch (Exception ignored) {}
        Assert.assertTrue(page.confirmOrderButton.isDisplayed());
    }

    @And("Kullanici Confirm Order butonuna tiklar")
    public void kullanici_confirm_order_butonuna_tiklar() {
        page.confirmOrderButton.click();
        logger.info("Confirm Order tiklandi, Stripe formunun yuklenmesi bekleniyor...");
    }

    // ===== STRIPE KART İŞLEMLERİ VE YENİ İNCELEME ADIMLARI =====
    @And("Kullanici Stripe kart alanina {string} yazar")
    public void kullanici_stripe_kart_alanina_yazar(String cardNumber) {
        logger.info("Stripe web formunun render edilmesi bekleniyor...");
        ReusableMethods.wait(12);

        try { OptionsMet.swipe(720, 1200, 720, 1200); } catch (Exception ignored) {}
        ReusableMethods.wait(2);

        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(10));

        try {
            // hocanın kart doldurma adımları
            WebElement cardNumberField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'Card number') or @index='0']")
            ));
            cardNumberField.click();
            cardNumberField.clear();
            cardNumberField.sendKeys("4242424242424242");

            WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'MM/YY') or @index='1']")
            ));
            dateField.click();
            dateField.clear();
            dateField.sendKeys("1228");

            WebElement cvcField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'CVC') or @index='2']")
            ));
            cvcField.click();
            cvcField.clear();
            cvcField.sendKeys("321");

            WebElement zipField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'ZIP') or @index='3']")
            ));
            zipField.click();
            zipField.clear();
            zipField.sendKeys("12345");

            logger.info("Kart bilgileri başarıyla girildi");

            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
            ReusableMethods.wait(2);

            WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.Button[@resource-id=\"confirmBtn\"]")
            ));
            confirmBtn.click();
            logger.info("Stripe Confirm butonuna tiklandi - odeme isleniyor...");
            ReusableMethods.wait(3);

            WebElement goToOrderBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.view.View[@content-desc=\"Go to order details\"]")
            ));
            goToOrderBtn.click();
            logger.info("Go to order details butonuna tiklandi");
            ReusableMethods.wait(4);

            // ============ 7. ORDER HISTORY DOĞRULAMA ============
            WebElement orderHistoryTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.accessibilityId("Order History")
            ));
            Assert.assertTrue(orderHistoryTitle.isDisplayed());
            logger.info("Order History yazısı başarıyla doğrulandı.");

            // ============ 8. EN GÜNCEL SİPARİŞE TIKLAMA ============
            logger.info("En guncel siparis kartina tiklaniyor...");
            WebElement orderCard = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.ImageView[contains(@content-desc, 'Delivery Status') or contains(@content-desc, 'Pending')]")
            ));
            orderCard.click();
            ReusableMethods.wait(2);

            // ============ 9. GÜVENLİ VE PÜRÜZSÜZ SCROLL SİSTEMİ ============
            logger.info("Siparis detay sayfasinda en alta kadar yumusak scroll yapiliyor...");
            OptionsMet.swipe(700, 2000, 700, 600);
            ReusableMethods.wait(2);
            OptionsMet.swipe(700, 2000, 700, 600);
            ReusableMethods.wait(2);
            OptionsMet.swipe(700, 2000, 700, 600);
            ReusableMethods.wait(2);

            logger.info("Yenileme tetiklenmeden sayfa basina pruzsuzce tirmaniyor...");
            // pull-to-refresh'e takılmamak için üst pikselleri koruyarak orta-alt bölgeden kaydırıyoruz
            OptionsMet.swipe(700, 1300, 700, 2400);
            ReusableMethods.wait(2);
            OptionsMet.swipe(700, 1300, 700, 2400);
            ReusableMethods.wait(2);
            OptionsMet.swipe(700, 1300, 700, 2400);
            ReusableMethods.wait(2);

            // ============ 10. DETAY SAYFASINDAN 2 KEZ GERİ GELME ============
            logger.info("Siparis detayindan ardisik 2 kez geri geliniyor...");
            OptionsMet.KeyBack();
            ReusableMethods.wait(1);
            OptionsMet.KeyBack();
            ReusableMethods.wait(1);
            OptionsMet.KeyBack();
            ReusableMethods.wait(1);
            OptionsMet.KeyBack();
            ReusableMethods.wait(1);
            OptionsMet.KeyBack();
            ReusableMethods.wait(1);


            // ============ 11. ANA SAYFAYA DÖNÜŞ VE TEST BİTİŞİ ============
            logger.info("Home Page ikonuna tiklanarak ana sayfaya donuluyor...");
            WebElement homePageNavIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.ImageView[@content-desc=\"Home\"]")
            ));
            homePageNavIcon.click();
            ReusableMethods.wait(3);

            logger.info("MÜKEMMEL! TEST 0 HATA İLE TAMAMEN GEÇTİ.");

        } catch (Exception e) {
            logger.error("Kart bilgileri girilirken veya siparis adimlarinda hata olustu: " + e.getMessage());
            throw new RuntimeException("Test adımları tamamlanamadı", e);
        }
    }

    private void selectFromDropdown(String value) {
        String xpathButton = "//android.widget.Button[@content-desc='" + value + "']";
        String xpathView = "//android.view.View[@content-desc='" + value + "']";

        List<WebElement> matches = Driver.getAppiumDriver().findElements(By.xpath(xpathButton));
        if (matches.isEmpty()) {
            matches = Driver.getAppiumDriver().findElements(By.xpath(xpathView));
        }

        if (!matches.isEmpty() && matches.get(0).isDisplayed()) {
            matches.get(0).click();
            return;
        }

        try {
            String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                    + ".scrollIntoView(new UiSelector().description(\"" + value + "\"))";
            Driver.getAppiumDriver().findElement(AppiumBy.androidUIAutomator(uiScrollable)).click();
        } catch (Exception e) {
            throw new AssertionError("Dropdown icinde '" + value + "' bulunamadi!");
        }
    }
}