package stepDefinitions;


import io.cucumber.java.en.*;
import io.cucumber.java.tr.*;
import page.HomePage;
import utilities.ReusableMethods;
import utils.LoggerHelper;

/**
 * US_001 - Home Page Access Step Definitions
 * @author [Sorumlu Kisi]
 *
 * NOT: "Kullanici sürücü ayarlarini yapar" ve "Kullanici surucuyu kapatir" adimlari
 *      mevcut exampleSteps class'inda zaten tanimli oldugu icin burada tekrar tanimlanmamistir.
 *      Cucumber bu adimlari otomatik olarak exampleSteps'ten bulacaktir.
 */
public class US001_HomePageSteps {

    HomePage homePage = new HomePage();
    LoggerHelper logger = new LoggerHelper();

    @Then("Kullanici uygulama acildiginda ana sayfanin yuklendigini dogrular")
    public void kullaniciUygulamaAcildigindaAnaSayfaninYuklendiginiDogrular() {
        logger.info("Kullanici uygulama acildiginda ana sayfanin yuklendigini dogrular");
        ReusableMethods.wait(3);
        homePage.verifyHomePageLoaded();
    }

    @Ve("Kullanici ana sayfada Profile alt navigasyon butonunun goruntulendigini dogrular")
    public void kullaniciAnaSayfadaProfileAltNavigasyonButonununGoruntulendiginiDogrular() {
        logger.info("Kullanici ana sayfada Profile alt navigasyon butonunun goruntulendigini dogrular");
        homePage.verifyProfileNavIsDisplayed();
    }

    @Ve("Kullanici ana sayfada Category alt navigasyon butonunun goruntulendigini dogrular")
    public void kullaniciAnaSayfadaCategoryAltNavigasyonButonununGoruntulendiginiDogrular() {
        logger.info("Kullanici ana sayfada Category alt navigasyon butonunun goruntulendigini dogrular");
        homePage.verifyCategoryNavIsDisplayed();
    }

    @Ve("Kullanici ana sayfada Profile alt navigasyon butonunun tiklanabilir oldugunu dogrular")
    public void kullaniciAnaSayfadaProfileAltNavigasyonButonununTiklanabilirOldugunuDogrular() {
        logger.info("Kullanici ana sayfada Profile alt navigasyon butonunun tiklanabilir oldugunu dogrular");
        homePage.verifyProfileNavIsClickable();
    }

    @Ve("Kullanici ana sayfada Category alt navigasyon butonunun tiklanabilir oldugunu dogrular")
    public void kullaniciAnaSayfadaCategoryAltNavigasyonButonununTiklanabilirOldugunuDogrular() {
        logger.info("Kullanici ana sayfada Category alt navigasyon butonunun tiklanabilir oldugunu dogrular");
        homePage.verifyCategoryNavIsClickable();
    }
}
