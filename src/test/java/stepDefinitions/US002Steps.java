package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.US002Page;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.US002HelperMethods;
import utils.LoggerHelper;

import java.time.Duration;

import static utilities.Driver.getAppiumDriver;

public class US002Steps {
    public static AndroidDriver driver = (AndroidDriver) getAppiumDriver();
    US002Page altBarPage = new US002Page();

    @Given("Kullanıcı ana sayfada olduğunu doğrular eğer ana sayfada değilse ana sayfaya yönlendirir")
    public void kullanici_ana_sayfada_oldugunu_dogrular_eger_ana_sayfada_degilse_ana_sayfaya_yonlendirir() {
        altBarPage = new US002Page();
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        try {
            WebDriverWait shortWait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.visibilityOf(altBarPage.mainPageScrollView));
            LoggerHelper.info("Zaten ana sayfadayız.");
        } catch (Exception e) {
            LoggerHelper.warn("Ana sayfada değiliz! Sayfa kurtarma senaryosu devreye giriyor.");

            try {
                wait.until(ExpectedConditions.elementToBeClickable(altBarPage.getAltBarNavigation("Home")));
                altBarPage.getAltBarNavigation("Home").click();
            } catch (Exception ex) {
                LoggerHelper.warn("Alt bar bulunamadı (Büyük ihtimalle SignIn sayfasındayız). Android Geri tuşuna basılıyor.");
                AndroidDriver androidDriver = (AndroidDriver) Driver.getAppiumDriver();
                androidDriver.navigate().back();
            }

            altBarPage = new US002Page();
            wait.until(ExpectedConditions.visibilityOf(altBarPage.mainPageScrollView));
        }

        Assert.assertTrue("Ana sayfaya yönlendirme başarısız oldu! ERROR", altBarPage.mainPageScrollView.isDisplayed());
    }

    @When("Kullanici alt bardaki {string} butonuna tıklar")
    public void kullanici_alt_bardaki_butonuna_tiklar(String buttonName) {
        LoggerHelper.info("Alt barda " + buttonName + " butonuna güvenli tıklama yapılıyor");
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        if (buttonName.trim().equalsIgnoreCase("Cart")) {
            US002HelperMethods.clickByDynamicRatio(driver, 720, 2800);
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(altBarPage.getAltBarNavigation(buttonName)));
            altBarPage.getAltBarNavigation(buttonName).click();
        }
    }

    @Then("Kullanici alt barda {string} butonunun görünür olduğunu doğrular")
    public void kullanici_alt_barda_butonunun_gorunur_oldugunu_dogrular(String buttonName) {
        LoggerHelper.info("Alt barda " + buttonName + " butonunun görünürlüğü kontrol ediliyor");
        if (buttonName.trim().equalsIgnoreCase("Cart")) {
            Assert.assertTrue("Cart butonu görünür değil! ERROR", altBarPage.cartButton.isDisplayed());
        } else {
            Assert.assertTrue(buttonName + " butonu görünür değil! ERROR", altBarPage.getAltBarNavigation(buttonName).isDisplayed());
        }
    }

    @Then("Kullanici {string} sayfasına yönlendirildiğini doğrular")
    public void kullanici_sayfasina_yonlendirildigini_dogrular(String pageName) {
        altBarPage = new US002Page();
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        LoggerHelper.info("Kayıtlı olmayan kullanıcının " + pageName + " sayfasına yönlendirilmesi doğrulanıyor");

        switch (pageName) {
            case "Home":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.mainPageScrollView));
                Assert.assertTrue("Kayıtlı olmayan kullanıcı ana sayfasında ScrollView bulunamadı! ERROR", altBarPage.mainPageScrollView.isDisplayed());
                break;
            case "Category":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.menCategoryInCategoryPage));
                Assert.assertTrue("Kayıtlı olmayan kullanıcı Kategori sayfasında 'Men' bağlantısı bulunamadı! ERROR", altBarPage.menCategoryInCategoryPage.isDisplayed());
                break;
            case "Cart":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.shoppingCartTextInCart));
                Assert.assertTrue("Kayıtlı olmayan kullanıcı Sepet sayfasında 'Shopping Cart' logosu bulunamadı! ERROR", altBarPage.shoppingCartTextInCart.isDisplayed());
                break;
            case "Wishlist":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.signInButtonInSignInPage));
                Assert.assertTrue("Kayıtlı olmayan kullanıcı İstek Listesi sayfasında 'Sign In' logosu bulunamadı! ERROR", altBarPage.signInButtonInSignInPage.isDisplayed());
                break;
            case "Profile":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.signInButtonInProfilePage));
                Assert.assertTrue("Kayıtlı olmayan kullanıcı İstek Listesi sayfasında 'Sign In' logosu bulunamadı! ERROR", altBarPage.signInButtonInProfilePage.isDisplayed());
                break;
            default:
                LoggerHelper.error("Kayıtlı olmayan kullanıcı için bilinmeyen sayfa gönderildi: " + pageName);
                throw new RuntimeException("Kayıtlı olmayan kullanıcı için bilinmeyen sayfa gönderildi! Feature dosyası kontrol edilmeli.");
        }
    }

    @Then("Kullanici üst barda arama kutusunun görünür olduğunu doğrular")
    public void kullaniciUstBardaAramaKutusununGorunurOldugunuDogrular() {
        LoggerHelper.info("Üst barda arama butonunun görünürlüğü kontrol ediliyor");
        Assert.assertTrue("Arama butonu gözükmüyor! ERROR", altBarPage.searchButtonInTopbar.isDisplayed());
    }

    @And("Kullanıcı arama tuşuna tıklar")
    public void kullaniciAramaTusunaTiklar() {
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(),
                Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                AppiumBy.accessibilityId("Success\nLogged Out Successfully.")
        ));

        LoggerHelper.info("Üst bardaki arama butonuna tıklanıyor");
        wait.until(ExpectedConditions.elementToBeClickable(altBarPage.searchButtonInTopbar));
        altBarPage.searchButtonInTopbar.click();
    }

    @Then("Kullanıcı arama kutusunun görünür olduğunu doğrular")
    public void kullaniciAramaKutusununGorunurOldugunuDogrular() {
        LoggerHelper.info("Arama kutusunun ekranda açıldığı doğrulanıyor");
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(),
                Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        wait.until(ExpectedConditions.visibilityOf(altBarPage.getSearchBox()));
        Assert.assertTrue("Arama kutusu gözükmüyor! ERROR", altBarPage.getSearchBox().isDisplayed());
    }

    @When("Kullanici arama kutusuna {string} ürün adı yazar ve aratır")
    public void kullaniciAramaKutusunaUrunAdiYazarVeAratir(String searchWord) {
        LoggerHelper.info("Arama kutusuna '" + searchWord + "' yazılıyor");
        AndroidDriver driver = (AndroidDriver) Driver.getAppiumDriver();

        altBarPage.getSearchBox().sendKeys(searchWord);
        driver.executeScript("mobile: performEditorAction", java.util.Map.of("action", "search"));
    }

    @Then("Arama sonuçlarının listelendiğini doğrular")
    public void aramaSonuclarininListelendiginiDogrular() {
        LoggerHelper.info("Arama sonuç sayısının sıfırdan büyük olduğu doğrulanıyor");
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));
        ReusableMethods.wait(1);
        altBarPage = new US002Page();
        wait.until(ExpectedConditions.visibilityOf(altBarPage.searchResultCountInSearchResultPage));

        String rawText = altBarPage.searchResultCountInSearchResultPage.getAttribute("content-desc").replaceAll("\\D", "").trim();


        int resultCount;
        if (rawText.isEmpty()) {
            resultCount = 0;
        } else {
            resultCount = Integer.parseInt(rawText);
        }

        Assert.assertTrue("Arama sonucunda herhangi bir sonuç bulunamadı! Sayı: " + resultCount + " ERROR", resultCount > 0);
    }

    @When("Kayitli kullanici alt bardaki {string} butonuna tıklar")
    public void kayitliKullaniciAltBardakiButonunaTiklar(String buttonName) {
        LoggerHelper.info("Kayıtlı kullanıcı alt barda " + buttonName + " butonuna tıklıyor");
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));
        if (buttonName.trim().equalsIgnoreCase("Cart")) {
            US002HelperMethods.clickByDynamicRatio(driver, 720, 2800);
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(altBarPage.getAltBarNavigation(buttonName)));
            altBarPage.getAltBarNavigation(buttonName).click();
        }
    }

    @Then("Kayitli kullanici {string} sayfasına yönlendirildiğini doğrular")
    public void kayitliKullaniciSayfasinaYonlendirildiginiDogrular(String pageName) {
        altBarPage = new US002Page();
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        LoggerHelper.info("Kayıtlı kullanıcının " + pageName + " sayfasına yönlendirilmesi doğrulanıyor");

        switch (pageName) {
            case "Home":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.mainPageScrollView));
                Assert.assertTrue("Ana sayfada ScrollView bulunamadı! ERROR", altBarPage.mainPageScrollView.isDisplayed());
                break;
            case "Category":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.menCategoryInCategoryPage));
                Assert.assertTrue("Kategori sayfasında 'Men' kategori bağlantısı bulunamadı! ERROR", altBarPage.menCategoryInCategoryPage.isDisplayed());
                break;
            case "Cart":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.shoppingCartTextInCart));
                Assert.assertTrue("Sepet sayfasında 'Shopping Cart' logosu bulunamadı! ERROR", altBarPage.shoppingCartTextInCart.isDisplayed());
                break;
            case "Wishlist":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.wishlistTextInWishlist));
                Assert.assertTrue("İstek Listesi sayfasında 'Wishlist' logosu bulunamadı! ERROR", altBarPage.wishlistTextInWishlist.isDisplayed());
                break;
            case "Profile":
                wait.until(ExpectedConditions.visibilityOf(altBarPage.myAccountButtonInProfilePage));
                Assert.assertTrue("Profil sayfasında 'My Account' butonu bulunamadı! ERROR", altBarPage.myAccountButtonInProfilePage.isDisplayed());
                break;
            default:
                LoggerHelper.error("Kayıtlı kullanıcı için bilinmeyen sayfa gönderildi: " + pageName);
                throw new RuntimeException("Bilinmeyen sayfa gönderildi! Feature dosyası kontrol edilmeli.");
        }
    }


    @And("Kullanici profile sayfasindaki Sign In butonuna tiklar")
    public void kullaniciProfileSayfasindakiSignInButonunaTiklar() {
        altBarPage.signInButtonInProfilePage.click();
    }

    @And("Kullanici sisteme e-posta ile giris yapar")
    public void kullaniciSistemeEPostaIleGirisYapar() {
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        wait.until(ExpectedConditions.visibilityOf(altBarPage.useEmailButtonInSignInPage));
        altBarPage.useEmailButtonInSignInPage.click();

        wait.until(ExpectedConditions.visibilityOf(altBarPage.emailInputInSignInPage));
        altBarPage.emailInputInSignInPage.click();
        altBarPage.emailInputInSignInPage.sendKeys(ConfigReader.getProperty("email"));

        wait.until(ExpectedConditions.visibilityOf(altBarPage.passwordInputInSignInPage));
        altBarPage.passwordInputInSignInPage.click();
        altBarPage.passwordInputInSignInPage.sendKeys(ConfigReader.getProperty("password"));

        AndroidDriver driver = (AndroidDriver) Driver.getAppiumDriver();
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        altBarPage = new US002Page();
        wait.until(ExpectedConditions.elementToBeClickable(altBarPage.signInButtonInSignInPage));
        altBarPage.signInButtonInSignInPage.click();
    }

    @And("Kullanici cikis yapar")
    public void kullaniciCikisYapar() {
        LoggerHelper.info("Kullanıcı çıkış yapma senaryosu başlıyor");
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("timeout"))));

        wait.until(ExpectedConditions.elementToBeClickable(altBarPage.getAltBarNavigation("Profile")));
        altBarPage.getAltBarNavigation("Profile").click();

        wait.until(ExpectedConditions.elementToBeClickable(altBarPage.logoutButtonInProfilePage));
        US002HelperMethods.clickByDynamicRatio(driver, 440, 2700);

    }

    @Given("Kullanici test ortamini olusturur")
    public void kullanici_test_ortamini_olusturur() {
        LoggerHelper.info("Test ortami kuruluyor...");
        getAppiumDriver();
    }
}