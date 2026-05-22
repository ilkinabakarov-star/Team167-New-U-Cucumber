package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.tr.*;

import page.US004Page;
import utilities.Driver;
import utils.LoggerHelper;

import javax.sound.midi.InvalidMidiDataException;
import java.util.List;

/**
 * US_004 - Categories Step Definitions
 *
 * Bir kullanici olarak anasayfada categories basligi altinda kategorileri
 * gorup istedigim kategoriden urun secebilmek istiyorum.
 *
 * NOT: Tum step'ler "US004 - " prefix'i ile baslar. Bu sayede mevcut
 *      exampleSteps.java'daki ayni isimli step'lerle CAKISMA olmaz.
 *      Cucumber duplicate step exception firlatmaz.
 *
 * Page Object: US004Page (izole)
 */
public class US004_CategoriesSteps {

    private US004Page us004Page;
    private LoggerHelper logger = new LoggerHelper();
    private String selectedCategoryName;
    private String selectedProductName;

    /** Lazy initialization - driver hazir oldugunda olusturulur */
    private US004Page page() {
        if (us004Page == null) {
            us004Page = new US004Page();
        }
        return us004Page;
    }

    @When("US004 - Kullanici sürücü ayarlarini yapar")
    public void us004_kullaniciSurucuAyarlariniYapar() {
        logger.info("US004 - Kullanici surucu ayarlarini yapar");
        Driver.getAppiumDriver();
    }

    @Then("US004 - Kullanici Categories butonuna tiklar")
    public void us004_kullaniciCategoriesButonunaTiklar() {
        logger.info("US004 - Kullanici Categories butonuna tiklar");
        page().clickCategoriesNavButton();
    }

    @Then("US004 - Kullanici Categories basligi altindaki tum kategorilerin gorunur oldugunu dogrular")
    public void us004_kullaniciTumKategorilerinGorunurOldugunuDogrular() throws InvalidMidiDataException {
        logger.info("US004 - Kullanici Categories basligi altindaki tum kategorilerin gorunur oldugunu dogrular");
        List<String> actualCategories = page().collectAllVisibleCategories();
        logger.info("Toplanan kategori sayisi: " + actualCategories.size());
        page().verifyAllCategoriesAreVisible(actualCategories);
    }

    @Ve("US004 - Kullanici {string} kategorisini secer")
    public void us004_kullaniciKategorisiniSecer(String categoryName) throws InvalidMidiDataException {
        logger.info("US004 - Kullanici " + categoryName + " kategorisini secer");
        selectedCategoryName = categoryName;
        page().selectCategory(categoryName);
    }

    @And("US004 - Kullanici secilen kategoriye ait urunlerin listelendigini dogrular")
    public void us004_kullaniciSecilenKategorininUrunlerinListelendiginiDogrular() {
        logger.info("US004 - Kullanici secilen kategoriye ait urunlerin listelendigini dogrular");
        page().verifyCategoryPageDisplayed(selectedCategoryName);
    }

    @Ve("US004 - Kullanici secilen kategoriden {string} urununu secer")
    public void us004_kullaniciSecilenKategoridenUrununuSecer(String productName) {
        logger.info("US004 - Kullanici secilen kategoriden " + productName + " urununu secer");
        selectedProductName = productName;
        page().selectProduct(productName);
    }

    @Then("US004 - Kullanici secilen urune ait detay sayfasinin goruntulendigini dogrular")
    public void us004_kullaniciSecilenUruneAitDetaySayfasininGoruntulendiginiDogrular() {
        logger.info("US004 - Kullanici secilen urune ait detay sayfasinin goruntulendigini dogrular");
        page().verifyProductDetailDisplayed(selectedProductName);
    }

    @Ve("US004 - Kullanici surucuyu kapatir")
    public void us004_kullaniciSurucuyuKapatir() {
        logger.info("US004 - Kullanici surucuyu kapatir");
        Driver.quitAppiumDriver();
    }
}
