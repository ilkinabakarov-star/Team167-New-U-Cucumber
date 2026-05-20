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
 * Kullanıcının gönderdiği dinamik WebDriverWait şablonuna göre güncellenmiş sarsılmaz sürüm.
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
        try { OptionsMet.swipe(832, 1772, 832, 1242); } catch (Exception ignored) {}
        Assert.assertTrue(page.addToCartButton.isDisplayed());
        page.addToCartButton.click();
    }

    @And("Kullanici sepet ikonuna tiklayarak sepete gider")
    public void kullanici_sepet_ikonuna_tiklayarak_sepete_gider() {
        page.cartIcon.click();
    }

    // ===== CHECKOUT VE ADRES YONETIMI =====
    @When("Kullanici Proceed to Checkout butonuna tiklar")
    public void kullanici_proceed_to_checkout_butonuna_tiklar() {
        Assert.assertTrue(page.proceedToCheckoutButton.isDisplayed());
        page.proceedToCheckoutButton.click();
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
        try { OptionsMet.swipe(800, 1600, 800, 1000); } catch (Exception ignored) {}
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
        try { OptionsMet.swipe(800, 1600, 800, 1000); } catch (Exception ignored) {}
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

        try { OptionsMet.swipe(800, 1800, 800, 800); } catch (Exception ignored) {}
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
        try { OptionsMet.swipe(800, 1800, 800, 1000); } catch (Exception ignored) {}
        ReusableMethods.wait(1);

        try {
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
        try { OptionsMet.swipe(800, 1600, 800, 800); } catch (Exception ignored) {}
        Assert.assertTrue(page.confirmOrderButton.isDisplayed());
    }

    @And("Kullanici Confirm Order butonuna tiklar")
    public void kullanici_confirm_order_butonuna_tiklar() {
        page.confirmOrderButton.click();
        logger.info("Confirm Order tiklandi, Stripe formunun yuklenmesi bekleniyor...");
    }

    // ===== STRIPE KART İŞLEMLERİ (GÖNDERDİĞİN DİNAMİK ŞABLONA GÖRE) =====
    @And("Kullanici Stripe kart alanina {string} yazar")
    public void kullanici_stripe_kart_alanina_yazar(String cardNumber) {
        logger.info("Gonderilen dinamik bekleme sablonuna gore Stripe form doldurma baslatildi.");

        // Dinamik bekleme ile elementlerin hazır olmasını bekle
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(15));

        try {
            // 1. Kart numarası - gönderdiğin esnek locator mantığı
            WebElement cardNumberField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'Card number') or @index='0']")
            ));
            cardNumberField.click();
            cardNumberField.clear();
            cardNumberField.sendKeys("4242424242424242");

            // 2. Son kullanma tarihi (Gönderdiğin formatta "1228" veya "0831" olarak)
            WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'MM/YY') or @index='1']")
            ));
            dateField.click();
            dateField.clear();
            dateField.sendKeys("0831");

            // 3. CVC
            WebElement cvcField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'CVC') or @index='2']")
            ));
            cvcField.click();
            cvcField.clear();
            cvcField.sendKeys("123");

            // 4. Posta kodu
            WebElement zipField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'ZIP') or @index='3']")
            ));
            zipField.click();
            zipField.clear();
            zipField.sendKeys("12345");

            logger.info("Kart bilgileri başarıyla girildi");

            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
            ReusableMethods.wait(2);

            // 5. CONFIRM TIKLAMA ADIMI
            WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.Button[@resource-id=\"confirmBtn\"]")
            ));
            confirmBtn.click();
            logger.info("Stripe Confirm butonuna tıklandı, sipariş oluşturuluyor...");

            ReusableMethods.wait(10); // Başarı ekranına geçiş için güvenli bekleme

            // 6. GO TO ORDER DETAILS TIKLAMA ADIMI
            WebElement goToOrderBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.view.View[@content-desc=\"Go to order details\"]")
            ));
            goToOrderBtn.click();
            logger.info("Go to order details butonuna tıklandı.");
            ReusableMethods.wait(4);

            // 7. ORDER HISTORY DOĞRULAMA VE TEST PASSED KAPANIŞI
            WebElement orderHistoryTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.accessibilityId("Order History")
            ));
            Assert.assertTrue(orderHistoryTitle.isDisplayed());
            logger.info("Order History başarıyla doğrulandı. Test mükemmel şekilde PASSED!");

            ReusableMethods.wait(2); // İstediğin 2 saniyelik test sonu beklemesi

        } catch (Exception e) {
            logger.error("Kart bilgileri girilirken hata oluştu: " + e.getMessage());
            throw new RuntimeException("Kart bilgileri girilemedi", e);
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
            throw new AssertionError("Dropdown içinde '" + value + "' bulunamadı!");
        }
    }
}