package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import page.US024Page;
import utilities.Driver;
import utilities.OptionsMet;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.util.List;

/**
 * US024 - Odeme Sayfasi Step Definitions
 *
 * User Story:
 *   Kayitli bir kullanici olarak kontrollerini sagladigim siparislerimin
 *   odemesini gerceklestirebilecegim bir odeme sayfasi olmasini istiyorum.
 *
 * @author Tural
 */
public class US024Steps {

    private final US024Page page = new US024Page();
    private final LoggerHelper logger = new LoggerHelper();

    // ===== LOGIN ADIMI =====

    @Given("Kullanici US024 icin email {string} ve sifre {string} ile sisteme giris yapar")
    public void kullanici_us024_icin_email_ve_sifre_ile_sisteme_giris_yapar(String email, String password) {
        logger.info("US024 - Email ile login akisi baslatildi - email: " + email);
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
            logger.info("Use Email Instead butonuna tiklandi");
            ReusableMethods.wait(2);
        } else {
            logger.info("Sayfa zaten email modunda");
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
        logger.info("Sign In submit tiklandi");
        ReusableMethods.wait(5);

        // Login dogrulamasi
        List<WebElement> categoryCheck = Driver.getAppiumDriver().findElements(
                AppiumBy.accessibilityId("Category")
        );
        if (categoryCheck.isEmpty()) {
            throw new AssertionError("Login basarisiz! Category navbar ekranda yok.");
        }
        logger.info("Login dogrulandi - ana sayfa Category navbar ile acildi");
    }

    // ===== URUN SECIMI VE SEPETE EKLEME =====

    @When("Kullanici US024 icin Category sayfasindan Men kategorisinden {string} urununu secer")
    public void kullanici_us024_icin_category_sayfasindan_men_kategorisinden_urununu_secer(String productName) {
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

    @And("Kullanici White renk secimi yapar")
    public void kullanici_white_renk_secimi_yapar() {
        logger.info("White renk secimi yapilir");
        ReusableMethods.wait(2);

        Assert.assertTrue("Urun detay sayfasi acilamadi - White renk secimi bulunamadi!",
                page.whiteColorOption.isDisplayed());

        page.whiteColorOption.click();
        logger.info("White renk secildi");
        ReusableMethods.wait(2);
    }

    @And("Kullanici sayfayi asagi kaydirip urunu sepete ekler")
    public void kullanici_sayfayi_asagi_kaydirip_urunu_sepete_ekler() {
        logger.info("Sayfa kisa bir swipe ile asagi kaydirilir");
        ReusableMethods.wait(2);

        // Kisa scroll - White altinda Add To Cart butonuna ulasacak kadar
        // Ekran orta-altindan ust-ortaya dogru swipe (yukari kaydirma)
        try {
            OptionsMet.swipe(832, 1772, 832, 1242);
        } catch (Exception e) {
            logger.info("Swipe sirasinda hata: " + e.getMessage());
        }
        ReusableMethods.wait(2);

        // Add To Cart butonuna direkt locator ile tikla (page object'tan)
        Assert.assertTrue("Add To Cart butonu gorunur degil!",
                page.addToCartButton.isDisplayed());
        page.addToCartButton.click();
        logger.info("Add To Cart butonu tiklandi - urun sepete eklendi");
        ReusableMethods.wait(3);
    }

    @And("Kullanici sepet ikonuna tiklayarak sepete gider")
    public void kullanici_sepet_ikonuna_tiklayarak_sepete_gider() {
        logger.info("Sepet ikonuna tiklanir");
        ReusableMethods.wait(2);
        page.cartIcon.click();
        logger.info("Sepet sayfasi acildi");
        ReusableMethods.wait(3);
    }

    // ===== CHECKOUT VE ADRES =====

    @When("Kullanici Proceed to Checkout butonuna tiklar")
    public void kullanici_proceed_to_checkout_butonuna_tiklar() {
        logger.info("Proceed to Checkout butonuna tiklanir");
        ReusableMethods.wait(2);

        Assert.assertTrue("Proceed to Checkout butonu gorunur degil!",
                page.proceedToCheckoutButton.isDisplayed());

        page.proceedToCheckoutButton.click();
        logger.info("Proceed to Checkout tiklandi - checkout sayfasi acildi");
        ReusableMethods.wait(3);
    }

    @And("Kullanici Shipping Address kismindaki Edit butonuna tiklar")
    public void kullanici_shipping_address_kismindaki_edit_butonuna_tiklar() {
        logger.info("Shipping Address Edit butonuna tiklanir");
        ReusableMethods.wait(2);
        page.shippingAddressEditButton.click();
        logger.info("Edit tiklandi - adres yonetimi sayfasi acildi");
        ReusableMethods.wait(3);
    }

    @And("Kullanici Add New Address butonuna tiklar")
    public void kullanici_add_new_address_butonuna_tiklar() {
        logger.info("Add New Address butonuna tiklanir");
        ReusableMethods.wait(2);
        page.addNewAddressButton.click();
        logger.info("Add New Address tiklandi - yeni adres formu acildi");
        ReusableMethods.wait(3);
    }

    // ===== ADRES FORMU DOLDURMA =====

    @When("Kullanici adres formundaki Full Name alanina {string} yazar")
    public void kullanici_adres_formundaki_full_name_alanina_yazar(String fullName) {
        logger.info("Full Name girilir: " + fullName);
        ReusableMethods.wait(2);
        page.fullNameInput.click();
        page.fullNameInput.clear();
        page.fullNameInput.sendKeys(fullName);
        logger.info("Full Name girildi");
        ReusableMethods.wait(1);
    }

    @And("Kullanici adres formundaki Email alanina {string} yazar")
    public void kullanici_adres_formundaki_email_alanina_yazar(String email) {
        logger.info("Email girilir: " + email);
        ReusableMethods.wait(1);
        page.addressEmailInput.click();
        page.addressEmailInput.clear();
        page.addressEmailInput.sendKeys(email);
        logger.info("Email girildi");
        ReusableMethods.wait(1);

        // Klavyeyi kapat - sonraki adimlarda sorun cikarmasin diye
        try {
            OptionsMet.hideKeyboard();
        } catch (Exception e) {
            logger.info("Klavye zaten kapali olabilir: " + e.getMessage());
        }
        ReusableMethods.wait(1);
    }

    @And("Kullanici telefon alan kodunu {string} olarak secer")
    public void kullanici_telefon_alan_kodunu_secer(String code) {
        logger.info("Telefon alan kodu dropdown'i acilir");
        ReusableMethods.wait(2);

        // Mevcut +1201 (varsayilan) butonuna tikla - dropdown acilacak
        page.phoneCountryCodeButton.click();
        logger.info("Alan kodu dropdown'i acildi");
        ReusableMethods.wait(2);

        // Dropdown'da scroll yap ve +1'i bul, tikla
        ReusableMethods.scrollWithPartialContentDesc(code);
        logger.info("Alan kodu secildi: " + code);
        ReusableMethods.wait(2);
    }

    @And("Kullanici telefon numarasi alanina {string} yazar")
    public void kullanici_telefon_numarasi_alanina_yazar(String phone) {
        logger.info("Telefon numarasi girilir: " + phone);
        ReusableMethods.wait(2);
        page.phoneNumberInput.click();
        page.phoneNumberInput.clear();
        page.phoneNumberInput.sendKeys(phone);
        logger.info("Telefon numarasi girildi");
        ReusableMethods.wait(1);

        try {
            OptionsMet.hideKeyboard();
        } catch (Exception e) {
            logger.info("Klavye zaten kapali olabilir");
        }
        ReusableMethods.wait(1);
    }

    @And("Kullanici Country dropdown'undan {string} secer")
    public void kullanici_country_dropdown_undan_secer(String country) {
        logger.info("Country dropdown'i acilir");
        ReusableMethods.wait(2);

        page.countryDropdown.click();
        logger.info("Country dropdown acildi");
        ReusableMethods.wait(2);

        ReusableMethods.scrollWithPartialContentDesc(country);
        logger.info("Ulke secildi: " + country);
        ReusableMethods.wait(2);
    }

    @And("Kullanici State dropdown'undan {string} secer")
    public void kullanici_state_dropdown_undan_secer(String state) {
        logger.info("State dropdown'i acilir");
        ReusableMethods.wait(2);

        page.stateDropdown.click();
        logger.info("State dropdown acildi");
        ReusableMethods.wait(2);

        ReusableMethods.scrollWithPartialContentDesc(state);
        logger.info("Eyalet secildi: " + state);
        ReusableMethods.wait(2);
    }

    @And("Kullanici City dropdown'undan {string} secer")
    public void kullanici_city_dropdown_undan_secer(String city) {
        logger.info("City dropdown'i acilir");
        ReusableMethods.wait(2);

        page.cityDropdown.click();
        logger.info("City dropdown acildi");
        ReusableMethods.wait(2);

        ReusableMethods.scrollWithPartialContentDesc(city);
        logger.info("Sehir secildi: " + city);
        ReusableMethods.wait(2);
    }

    @And("Kullanici Zip Code alanina {string} yazar")
    public void kullanici_zip_code_alanina_yazar(String zip) {
        logger.info("Zip Code girilir: " + zip);
        ReusableMethods.wait(2);
        page.zipCodeInput.click();
        page.zipCodeInput.clear();
        page.zipCodeInput.sendKeys(zip);
        logger.info("Zip Code girildi");
        ReusableMethods.wait(1);

        try {
            OptionsMet.hideKeyboard();
        } catch (Exception e) {
            logger.info("Klavye zaten kapali olabilir");
        }
        ReusableMethods.wait(1);
    }

    @And("Kullanici Street Address alanina {string} yazar")
    public void kullanici_street_address_alanina_yazar(String street) {
        logger.info("Street Address girilir: " + street);
        ReusableMethods.wait(2);
        page.streetAddressInput.click();
        page.streetAddressInput.clear();
        page.streetAddressInput.sendKeys(street);
        logger.info("Street Address girildi");
        ReusableMethods.wait(1);

        try {
            OptionsMet.hideKeyboard();
        } catch (Exception e) {
            logger.info("Klavye zaten kapali olabilir");
        }
        ReusableMethods.wait(1);
    }

    // ===== KAYITLI ADRES SECIMI =====

    @And("Kullanici geri donerek kayitli adresi secer")
    public void kullanici_geri_donerek_kayitli_adresi_secer() {
        logger.info("Geri donulur - kayitli adres listesi acilir");
        ReusableMethods.wait(2);

        // Adresi kaydettikten sonra geri don
        OptionsMet.KeyBack();
        ReusableMethods.wait(2);

        // Kayitli adres kartina tikla
        Assert.assertTrue("Kayitli adres kartt bulunamadi!",
                page.savedAddressCard.isDisplayed());
        page.savedAddressCard.click();
        logger.info("Kayitli adres secildi");
        ReusableMethods.wait(2);
    }

    // ===== ODEME ADIMLARI =====

    @And("Kullanici Save and Pay butonuna tiklar")
    public void kullanici_save_and_pay_butonuna_tiklar() {
        logger.info("Save & Pay butonuna tiklanir");
        ReusableMethods.wait(2);

        Assert.assertTrue("Save & Pay butonu gorunur degil!",
                page.savePayButton.isDisplayed());

        page.savePayButton.click();
        logger.info("Save & Pay tiklandi");
        ReusableMethods.wait(3);
    }

    @And("Kullanici odeme yontemi olarak Stripe secer")
    public void kullanici_odeme_yontemi_olarak_stripe_secer() {
        logger.info("Stripe odeme yontemi secilir");
        ReusableMethods.wait(2);

        Assert.assertTrue("Stripe odeme yontemi gorunur degil!",
                page.stripeOption.isDisplayed());
        Assert.assertTrue("Stripe odeme yontemi aktif degil!",
                page.stripeOption.isEnabled());

        page.stripeOption.click();
        logger.info("Stripe secildi");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici Confirm Order butonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_confirm_order_butonunun_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("AC3 - Confirm Order butonu dogrulamasi");
        ReusableMethods.wait(2);

        Assert.assertTrue("Confirm Order butonu gorunur degil!",
                page.confirmOrderButton.isDisplayed());
        Assert.assertTrue("Confirm Order butonu aktif degil!",
                page.confirmOrderButton.isEnabled());

        logger.info("AC3 dogrulamasi basarili - Confirm Order butonu gorunur ve aktif");
    }

    @And("Kullanici Confirm Order butonuna tiklar")
    public void kullanici_confirm_order_butonuna_tiklar() {
        logger.info("Confirm Order butonuna tiklanir");
        ReusableMethods.wait(2);
        page.confirmOrderButton.click();
        logger.info("Confirm Order tiklandi - Stripe odeme sayfasi acildi");
        ReusableMethods.wait(5);
    }
}