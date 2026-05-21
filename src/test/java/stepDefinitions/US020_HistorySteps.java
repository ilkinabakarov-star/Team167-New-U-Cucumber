package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import page.ReturnRequestPage;
import utilities.Driver;
import utilities.OptionsMet;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import javax.sound.midi.InvalidMidiDataException;

import static page.HistoryPage.*;
import static page.ReturnRequestPage.swipeButtonByDescription;
import static utilities.Driver.getAppiumDriver;
import static utilities.OptionsMet.KeyBack;
import static utilities.OptionsMet.clickButtonByDescription;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class US020_HistorySteps {

     public static AndroidDriver driver = (AndroidDriver) getAppiumDriver();
    //  todo burası sprintin ikinci yarisinda acilacak -->
    //   private AndroidDriver driver;
    LoggerHelper logger = new LoggerHelper();
    public static final String oldPaswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]" ;
    public static final String newPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]";
    public static final String comfirmPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]";
    public static final String cardNumberFieldXpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.widget.EditText";
    public static final String dateFieldXpath =  "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]";
    public static final String cvcFieldXpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]";
    public static final String zipFieldXpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]" ;


    @Given("Kullanici test ortami olusturur")
    public void kullanici_test_ortami_olusturur() {

        getAppiumDriver();
        ReusableMethods.wait(5);
        logger.info("Kullanici test ortami olusturur");

    }

    @Given("Kullanici uzerinde {string} yazan butona tiklar")
    public void kullanici_uzerinde_yazan_butona_tiklar(String buttonName) {

        // todo --> burası sprintin ikinci yarisinda açılacak
        //  driver = (AndroidDriver) Driver.getAppiumDriver();
        // todo buttonIsmi belli ise tiklama
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("Kullanici uzerinde " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("Kullanici phoneBox kutusuna {string} ile tanımlı telefon numarasini girer")
    public void kullanici_phone_box_kutusuna_ile_tanımlı_telefon_numarasini_girer(String phoneNumber) {

        // todo  farklı bir method ile xpath girisi
        ReusableMethods.wait(3);
        WebElement phoneBox = getAppiumDriver().findElement(By.xpath(phoneBoxXpath));
        phoneBox.click();
        phoneBox.clear();
        phoneBox.sendKeys(phoneNumber);
        logger.info("Kullanici phoneBox kutusuna " + phoneNumber + " ile tanımlı telefon numarasini girer");

    }

    @Given("Kullanici passwordBox kutusuna {string} degerini girer")
    public void kullanici_password_box_kutusuna_degerini_girer(String password) {

        // todo android icinde actions ile alt satıra gecme
        Actions actions = new Actions(getAppiumDriver());
        actions.sendKeys(Keys.TAB).perform();
        actions.sendKeys(password).perform();
        ReusableMethods.wait(1);
        actions.sendKeys(Keys.TAB).perform();
        logger.info("Kullanici passwordBox kutusuna " + password + " degerini girer");

    }

    @Given("Kullanici {string} yazan butona tiklar")
    public void kullanici_yazan_butona_tiklar(String buttonName) {

        // todo ismi bilinen butona normal tıklama
        ReusableMethods.wait(3);
        WebElement signInButton = getAppiumDriver().findElement(By.xpath("(//android.view.View[@content-desc=\"Sign In\"])[2]"));
        signInButton.click();
        logger.info("Kullanici " + buttonName + " yazan butona tiklar");

    }

    @When("Kullanici {string} ve {string} degerleri ile giris yapar")
    public void kullaniciVeDegerleriIleGirisYapar(String phoneNumber, String password ) {

        // todo historyPage sayfasindaki loginmethod ile giris
        loginWithPhoneNumber(phoneNumber, password);
        logger.info("Kullanici " + phoneNumber + " ve " + password + " degerleri ile giris yapar");

    }

    @Given("History kullanicisi {string} yazan butona tiklar")
    public void history_kullanicisi_yazan_butona_tiklar(String buttonName) {

        // todo profileButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("History kullanicisi {string} yazan butana tiklar")
    public void history_kullanicisi_yazan_butana_tiklar(String buttonName) {

        // todo changePasswordButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("History kullanicisi oldPasswordBox kutusuna eski sifreyi girer")
    public void history_kullanicisi_old_password_box_kutusuna_eski_sifreyi_girer() {

        // todo oldPasswordBox
        ReusableMethods.wait(3);
        WebElement oldPasswordBox = getAppiumDriver().findElement(By.xpath(oldPaswordBoxXpath));
        oldPasswordBox.click();
        oldPasswordBox.clear();
        oldPasswordBox.sendKeys("Query.2026!");
    }

    @Given("History kullancisi newPasswordBox kutusuna yeni sifreyi girer")
    public void history_kullancisi_new_password_box_kutusuna_yeni_sifreyi_girer() {

        // todo newPasswordBox
        ReusableMethods.wait(3);
        WebElement newPasswordBox = getAppiumDriver().findElement(By.xpath(newPasswordBoxXpath));
        newPasswordBox.click();
        newPasswordBox.clear();
        newPasswordBox.sendKeys("Query.2027!");
        logger.info("History kullancisi newPasswordBox kutusuna yeni sifreyi girer");

    }

    @Given("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer")
    public void history_kullanicisi_comfirm_password_box_kutusuna_yeni_sifreyi_girer() {

        // todo comfirmPasswordBox
        ReusableMethods.wait(3);
        WebElement comfirmPasswordBox = getAppiumDriver().findElement(By.xpath(comfirmPasswordBoxXpath));
        comfirmPasswordBox.click();
        comfirmPasswordBox.clear();
        comfirmPasswordBox.sendKeys("Query.2027!");
        logger.info("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer");

    }

    @Given("History kullanicisi {string} butonuna tiklar")
    public void history_kullanicisi_butonuna_tiklar(String buttonName) {

        // todo saveChangesButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " butonuna tiklar");

    }


    @When("History kullanicisi oldPaswordBox kutusuna {string} degerini girer")
    public void historyKullanicisiOldPaswordBoxKutusunaDegeriniGirer(String oldPassword) {

        // todo oldPasswordBox
        ReusableMethods.wait(3);
        WebElement oldPasswordBox = getAppiumDriver().findElement(By.xpath(oldPaswordBoxXpath));
        oldPasswordBox.click();
        oldPasswordBox.clear();
        oldPasswordBox.sendKeys(oldPassword);

    }

    @When("History kullancisi newPasswordBox kutusuna {string} degerini girer")
    public void historyKullancisiNewPasswordBoxKutusunaDegeriniGirer(String newPassword) {

        // todo newPasswordBox
        ReusableMethods.wait(3);
         WebElement newPasswordBox = getAppiumDriver().findElement(By.xpath(newPasswordBoxXpath));
        newPasswordBox.click();
        newPasswordBox.clear();
        newPasswordBox.sendKeys(newPassword);
        logger.info("History kullancisi newPasswordBox kutusuna yeni sifreyi girer");

    }

    @When("History kullanicisi comfirmPaswordBox kutusuna {string} degerini girer")
    public void historyKullanicisiComfirmPaswordBoxKutusunaDegeriniGirer(String newPassword) {

        // todo comfirmPasswordBox
        ReusableMethods.wait(3);
         WebElement comfirmPasswordBox = getAppiumDriver().findElement(By.xpath(comfirmPasswordBoxXpath));
        comfirmPasswordBox.click();
        comfirmPasswordBox.clear();
        comfirmPasswordBox.sendKeys(newPassword);
        logger.info("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer");
    }

    // todo =========== ek adimlar siparis olusturma islemlerine aitttir =============

    @Given("History kullanicisi test ortamini olusturur")
    public void history_kullanicisi_test_ortamini_olusturur() {

        // todo test ortami olusturma
        getAppiumDriver();
        ReusableMethods.wait(5);
        logger.info("History kullanicisi test ortamini olusturur");


    }
    @Given("History kullanicisi {string} ve {string} degerleri ile giris yapar")
    public void history_kullanicisi_ve_degerleri_ile_giris_yapar(String phoneNumber, String passwword) {

        // todo olusturulan method ile giris
        loginWithPhoneNumber(phoneNumber, passwword);
        logger.info("History kullanicisi " + phoneNumber + " ve " + passwword+" degerleri ile giris yapar");

    }

    @Given("History kullanicisi {string} ve {string} fiyati {string} olan urune tiklar")
    public void history_kullanicisi_ve_fiyati_olan_urune_tiklar(String productName, String reviewCount, String price) {

        // todo 3 farklı degeri bilinen urune tiklama islemi
        //  bir method olarak sprint sonunda reausable icine eklenecek
        ReusableMethods.wait(3);
        System.out.println("🛒 Ürün aranıyor: " + productName + " | Yorum: " + reviewCount + " | Fiyat: " + price);

        // 1. İlk deneme: Accessibility ID (content-desc) ile
        String accessibilityId = productName + "\n" + reviewCount + " (" + reviewCount + "  Reviews)\n" + price;
        System.out.println("1. Deneme - Accessibility ID: " + accessibilityId);

        try {
            WebElement elementByAccessibility = Driver.getAppiumDriver().findElement(AppiumBy.accessibilityId(accessibilityId));
            System.out.println("✓ Accessibility ID ile element bulundu!");
            elementByAccessibility.click();
            System.out.println("✅ Ürün tıklandı: " + productName);
            return;
        } catch (Exception e) {
            System.out.println("⚠️ Accessibility ID ile bulunamadı, XPath deneniyor...");
        }

        // 2. İkinci deneme: XPath ile
        String xpath = "//android.view.View[@content-desc=\"" + productName + "\n" + reviewCount + " (" + reviewCount + "  Reviews)\n" + price + "\"]";
        System.out.println("2. Deneme - XPath: " + xpath);

        try {
            WebElement elementByXPath = Driver.getAppiumDriver().findElement(By.xpath(xpath));
            System.out.println("✓ XPath ile element bulundu!");
            elementByXPath.click();
            System.out.println("✅ Ürün tıklandı: " + productName);
            return;
        } catch (Exception e) {
            System.out.println("⚠️ XPath ile bulunamadı, Android UIAutomator deneniyor...");
        }

        // 3. Üçüncü deneme: Android UIAutomator ile
        String uiAutomatorSelector = "new UiSelector().description(\"" + productName + "\n" + reviewCount + " (" + reviewCount + "  Reviews)\n" + price + "\")";
        System.out.println("3. Deneme - UIAutomator: " + uiAutomatorSelector);

        try {
            WebElement elementByUIAutomator = Driver.getAppiumDriver().findElement(AppiumBy.androidUIAutomator(uiAutomatorSelector));
            System.out.println("✓ UIAutomator ile element bulundu!");
            elementByUIAutomator.click();
            System.out.println("✅ Ürün tıklandı: " + productName);
            return;
        } catch (Exception e) {
            System.out.println("❌ Hiçbir locator stratejisi ile element bulunamadı!");
        }

        // 4. Son çare: Dinamik XPath (contains ile)
        System.out.println("4. Deneme - Dinamik XPath (contains)...");
        String dynamicXPath = "//android.view.View[contains(@content-desc, '" + productName + "')]";

        try {
            WebElement elementByDynamicXPath = Driver.getAppiumDriver().findElement(By.xpath(dynamicXPath));
            System.out.println("✓ Dinamik XPath ile element bulundu!");
            elementByDynamicXPath.click();
            System.out.println("✅ Ürün tıklandı: " + productName);
        } catch (Exception e) {
            System.err.println("❌ TÜM YÖNTEMLER BAŞARISIZ! Ürün bulunamadı: " + productName);
            throw new RuntimeException("Ürün bulunamadı: " + productName, e);
        }


    }

    @Given("History kullanicisi ekrani {int}, {int}, {int}, {int} noktasina kaydirir")
    public void history_kullanicisi_ekrani_noktasina_kaydirir(Integer x, Integer y, Integer endX, Integer endY) throws InvalidMidiDataException {

        // todo -- ekrani A(x1,y1) den B(X2,Y2) ye kadar kaydirir
        ReusableMethods.wait(2);
        OptionsMet.swipe(x, y, endX, endY);
        ReusableMethods.wait(2);
        logger.info("History kullanicisi ekrani "+ x+y + "noktalarindan" + endX+endY +"noktalarina kaydirir");

    }

    @Given("History kullanicisi bounds degerleri ile {string} butonuna tiklar")
    public void history_kullanicisi_bounds_degerleri_ile_butonuna_tiklar(String elementName) {


        String bounds;
        switch (elementName) {
            case "Profile":
                bounds = "[1152,2805][1440,3036]";
                break;
            case "Sign In":
                bounds = "[752,957][1376,1139]";
                break;
            case "Men Clothing":
                bounds = "[400,1122][736,1577]";
                break;
            case "Graphic Print Tee":
                bounds = "[64,1208][688,2195]";
                break;
            case "M":
                bounds = "[752,587][1376,1574]";
                break;
            case "Add to Cart":
                bounds = "[64,1873][724,2055]";
                break;
            case "Shopping Cart":
                bounds = "[1171,2767][1384,2980]";
                break;
            case "Proceed to Checkout":
                bounds = "[64,2373][1376,2556]";
                break;
            case "Shooping Adress":
                bounds = "[64,782][1376,1330]";
                break;
            case "Save & Pay":
                bounds = "[128,2717][1312,2899]";
                break;
            case "Stripe":
                bounds = "[64,859][688,1102]";
                break;
            case "Confirm Order":
                bounds = "[128,2668][1312,2850]";
                break;
            case "Confirm":
                bounds = "[56,872][1389,1043]";
                break;
            default:
                throw new IllegalArgumentException("Tanımlanmamış element adı: " + elementName);
        }
        System.out.println("'" + elementName + "' elementine tıklanıyor. Bounds: " + bounds);
        ReturnRequestPage.clickOnCenterOfBounds(Driver.getAppiumDriver(), bounds);

    }

    @Given("History kullanicisi ekrani {string} butonuna kaydirir")
    public void history_kullanicisi_ekrani_butonuna_kaydirir(String description) {

        // todo ideal kaydirma yontemi
        swipeButtonByDescription(description);
        logger.info("History kullanicisi ekrani " + description + " butonuna kaydirir");

    }

    @Given("History kullanicisi kart bilgilerini girer")
    public void history_kullanicisi_kart_bilgilerini_girer() {

       // todo sayfa degisiyor yuklenmesi zaman alıyor sayfanın yuklenmesini bekle
        WebDriverWait wait = new WebDriverWait(getAppiumDriver(), Duration.ofSeconds(15));

        // todo odeme bilgileri alanında locate almak adım adım olarak yapılmalı
        try {
            // todo cartNumberField
            WebElement cardNumberField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'Card number') or @index='0']")
            ));
            cardNumberField.click();
            cardNumberField.clear();
            cardNumberField.sendKeys("4242424242424242");

            // todo dateField
            WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'MM/YY') or @index='1']")
            ));
            dateField.click();
            dateField.clear();
            dateField.sendKeys("1228");

            // todo cvc field
            WebElement cvcField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'CVC') or @index='2']")
            ));
            cvcField.click();
            cvcField.clear();
            cvcField.sendKeys("321");

            // todo zipFiled
            WebElement zipField = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//android.widget.EditText[contains(@text, 'ZIP') or @index='3']")
            ));
            zipField.click();
            zipField.clear();
            zipField.sendKeys("12345");

            logger.info("Kart bilgileri başarıyla girildi");

        } catch (Exception e) {
            logger.error("Kart bilgileri girilirken hata oluştu: " + e.getMessage());
            throw new RuntimeException("Kart bilgileri girilemedi", e);
        }

    }

    // todo sipariş olusturma adimlari sonu




    // todo ===================================
    //  =======================================





    // todo siparis iptal islemleri

    @When("History kullanicisi {string} bounds degerlerine sahip buttona tiklar")
    public void historyKullanicisiBoundsDegerlerineSahipButtonaTiklar(String bounds) {

        // todo bounds degerleri ile tiklama
        ReusableMethods.wait(1);
        System.out.println("Tıklanacak elementin bounds değeri: " + bounds);
        ReturnRequestPage.clickOnCenterOfBounds(Driver.getAppiumDriver(), bounds);

    }

    @When("History kullanicisi ekrani {string} yazili butona kaydirir ve tiklar")
    public void historyKullanicisiEkraniYaziliButonaKaydirirVeTiklar(String elementText) {

        // todo
        ReusableMethods.wait(2);
        ReusableMethods.scrollWithUiScrollableContentDescClick(elementText);
        // todo ==================
        //  alttaki satiri silme
        ReusableMethods.wait(5);
        // todo ==================

    }

    @When("History kullanicisi OrderHistory sayfasina doner")
    public void historyKullanicisiOrderHistorySayfasinaDoner() {

        // todo keyback ozelligi ile bir onceki sayfaya geri donmek
        KeyBack();
        ReusableMethods.wait(2);

    }

    @When("History kullanicisi anaSayfaya doner alisVeris islemlerine devam eder")
    public void historyKullanicisiAnaSayfayaDonerAlisVerisIslemlerineDevamEder() {

        // todo alttaki kod satirini dikkatli kullan
        //  her hangi bir anda ana sayfa geri donmek icin gerekli kod
        //  normalde bu kod pek tavsiye edilmez
        ((AndroidDriver) driver).startActivity(new Activity("com.wise.querycart", "com.wise.querycart.MainActivity"));

    }

    @When("History kullanicisi {string} MyAccount sayfasinda oldugunu dogrular")
    public void historyKullanicisiMyAccountSayfasindaOldugunuDogrular(String userName) {

        // todo featuredan gelen isimle Dinamik XPath
        String dynamicXpath = String.format("//android.view.View[@content-desc='%s!']", userName);

        // todo Burada normal asserion islemi kısır donguye girer
        //  Kısır döngüye girmeden, elementin ekranda GÖRÜNÜR olup olmadığını doğruluyoruz
        boolean isUserPageDisplayed = driver.findElement(By.xpath(dynamicXpath)).isDisplayed();

        // todo burada boolean degiskeni ile assertion
        Assert.assertTrue("Hata: " + userName + " kullanıcısına ait My Account sayfası/elementi ekranda görünmedi!",
                isUserPageDisplayed);

        // todo assertion basarili ise
        logger.info("✅ Doğrulandı: Burası " + userName + " kullanıcısının MY ACCOUNT sayfasıdır.");
    }

    @When("History kullanicisi {string} yazisinin gorunur oldugunu dogrular")
    public void historyKullanicisiYazisininGorunurOldugunuDogrular(String menuItem) {

        // todo featuredan gelen menu elemaninin ismi ile Dinamik XPath olusturuyoruz
        String dynamicXpath = String.format("//android.view.View[@content-desc='%s']", menuItem);

        // Elementi bul
        WebElement element = driver.findElement(By.xpath(dynamicXpath));

        // todo elementin gorunurlugunu dogrula
        Assert.assertTrue(menuItem + " elementi görünür değil!", element.isDisplayed());

        // todo element gorunur ise log mesajı at
        logger.info("✓ " + menuItem + " elementi görünür durumda");




    }
}
