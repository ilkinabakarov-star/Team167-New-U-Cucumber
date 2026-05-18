package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import page.US024Page;
import utilities.Driver;
import utilities.OptionsMet;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.util.List;

/**
 * US024 - Odeme Sayfasi Step Definitions
 * Gönderilen Page elementlerine ve Native Stripe akışına göre sıfırlanmış kararlı sürüm.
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

        ReusableMethods.wait(4); // Ana sayfa render süresi

        try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}

        List<WebElement> categoryCheck = Driver.getAppiumDriver().findElements(
                AppiumBy.accessibilityId("Category")
        );
        if (categoryCheck.isEmpty()) {
            throw new AssertionError("Login basarisiz! Category navbar ekranda yok.");
        }
        logger.info("Login basarili!");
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
        logger.info("Telefon numarası alanına jet hızıyla yazılıyor: " + phone);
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
            // DERLEME HATASI ÇÖZÜMÜ: Page dosyasındaki gerçek isme (page.profileAddressCard) tıkatılıyor.
            org.openqa.selenium.Point loc = page.profileAddressCard.getLocation();
            org.openqa.selenium.Dimension size = page.profileAddressCard.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));
            logger.info("Girilen güncel adres kartı başarıyla seçildi.");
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
            WebElement savePayBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc='Save & Pay']"));
            org.openqa.selenium.Point loc = savePayBtn.getLocation();
            org.openqa.selenium.Dimension size = savePayBtn.getSize();
            OptionsMet.swipe(loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2),
                    loc.getX() + (size.getWidth() / 2), loc.getY() + (size.getHeight() / 2));
            logger.info("Save & Pay başarıyla tıklandı.");
        } catch (Exception e) {
            throw new AssertionError("Save & Pay butonu bulunamadı!");
        }
    }

    @And("Kullanici odeme yontemi olarak Stripe secer")
    public void kullanici_odeme_yontemi_olarak_stripe_secer() {
        WebElement stripeBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc='Stripe']"));
        stripeBtn.click();
        logger.info("Stripe ödeme yöntemi seçildi.");
    }

    @Then("Kullanici Confirm Order butonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_confirm_order_butonunun_gorunur_ve_aktif_oldugunu_dogrular() {
        try { OptionsMet.swipe(800, 1600, 800, 800); } catch (Exception ignored) {}
        WebElement confirmOrderBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc='Confirm Order']"));
        Assert.assertTrue(confirmOrderBtn.isDisplayed());
    }

    @And("Kullanici Confirm Order butonuna tiklar")
    public void kullanici_confirm_order_butonuna_tiklar() {
        WebElement confirmOrderBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc='Confirm Order']"));
        confirmOrderBtn.click();
        ReusableMethods.wait(4);
    }

    @And("Kullanici Stripe kart alanina {string} yazar")
    public void kullanici_stripe_kart_alanina_yazar(String cardNumber) {
        logger.info("NATIVE AKSINDA KART BİLGİLERİ DOLDURULUYOR...");

        // Elementlerin yüklenmesi ve render olması için akıllı ve sarsılmaz mola süresi tanıyoruz
        ReusableMethods.wait(7);

        try {
            // 1. CARD NUMBER GİRİŞİ (Verilen kesin Native XPath)
            WebElement cardNumberField = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.EditText"));

            // Alana odaklanmayı garanti etmek için tam merkez koordinatına dokunuyoruz
            org.openqa.selenium.Point loc1 = cardNumberField.getLocation();
            org.openqa.selenium.Dimension size1 = cardNumberField.getSize();
            OptionsMet.swipe(loc1.getX() + (size1.getWidth() / 2), loc1.getY() + (size1.getHeight() / 2),
                    loc1.getX() + (size1.getWidth() / 2), loc1.getY() + (size1.getHeight() / 2));
            ReusableMethods.wait(1);

            cardNumberField.clear();
            cardNumberField.sendKeys("4242424242424242");
            logger.info("Card Number başarıyla girildi.");
            ReusableMethods.wait(1);

            // 2. MM / YY GİRİŞİ (08 / 31)
            WebElement expirationField = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]"));
            org.openqa.selenium.Point loc2 = expirationField.getLocation();
            org.openqa.selenium.Dimension size2 = expirationField.getSize();
            OptionsMet.swipe(loc2.getX() + (size2.getWidth() / 2), loc2.getY() + (size2.getHeight() / 2),
                    loc2.getX() + (size2.getWidth() / 2), loc2.getY() + (size2.getHeight() / 2));

            expirationField.clear();
            expirationField.sendKeys("0831");
            logger.info("Expiration Date başarıyla girildi.");
            ReusableMethods.wait(1);

            // 3. CVC GİRİŞİ (123)
            WebElement cvcField = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]"));
            org.openqa.selenium.Point loc3 = cvcField.getLocation();
            org.openqa.selenium.Dimension size3 = cvcField.getSize();
            OptionsMet.swipe(loc3.getX() + (size3.getWidth() / 2), loc3.getY() + (size3.getHeight() / 2),
                    loc3.getX() + (size3.getWidth() / 2), loc3.getY() + (size3.getHeight() / 2));

            cvcField.clear();
            cvcField.sendKeys("123");
            logger.info("CVC başarıyla girildi.");
            ReusableMethods.wait(1);

            // 4. ZIP GİRİŞİ (12345)
            WebElement zipField = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]"));
            org.openqa.selenium.Point loc4 = zipField.getLocation();
            org.openqa.selenium.Dimension size4 = zipField.getSize();
            OptionsMet.swipe(loc4.getX() + (size4.getWidth() / 2), loc4.getY() + (size4.getHeight() / 2),
                    loc4.getX() + (size4.getWidth() / 2), loc4.getY() + (size4.getHeight() / 2));

            zipField.clear();
            zipField.sendKeys("12345");
            logger.info("Postal Zip başarıyla girildi.");

            try { OptionsMet.hideKeyboard(); } catch (Exception ignored) {}
            ReusableMethods.wait(2);

            // 5. CONFIRM BUTONUNA TIKLAMA
            WebElement confirmBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.widget.Button[@resource-id=\"confirmBtn\"]"));
            confirmBtn.click();
            logger.info("Stripe Confirm butonuna tıklandı, sipariş oluşturuluyor...");

            // Banka onayı ve başarı ekranına geçiş süreci için sarsılmaz mola
            ReusableMethods.wait(7);

            // 6. GO TO ORDER DETAILS TIKLAMA
            WebElement goToOrderBtn = Driver.getAppiumDriver().findElement(By.xpath("//android.view.View[@content-desc=\"Go to order details\"]"));
            goToOrderBtn.click();
            logger.info("Go to order details butonuna tıklandı.");
            ReusableMethods.wait(4);

            // 7. ORDER HISTORY VERIFICATION
            WebElement orderHistoryTitle = Driver.getAppiumDriver().findElement(AppiumBy.accessibilityId("Order History"));
            Assert.assertTrue(orderHistoryTitle.isDisplayed());
            logger.info("Tebrikler! Order History başarıyla doğrulandı ve test passed oldu.");

            ReusableMethods.wait(2);

        } catch (Exception e) {
            throw new AssertionError("Stripe ödeme aşamalarında Native element hatası! Detay: " + e.getMessage());
        }
    }

    // ===== DERLEME HATASINI ÇÖZEN dropdown YARDIMCI METODU =====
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