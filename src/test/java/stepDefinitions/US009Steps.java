package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import page.US009Page;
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
 *   AC3 - Filtreleme ikonlari aktif olmalidir
 *
 * Not:
 *   - exampleSteps.java icinde "Kullanici surucu ayarlarini yapar" ve
 *     "Kullanici surucuyu kapatir" step'leri zaten tanimli, onlari yeniden
 *     tanimlamiyoruz (Cucumber DuplicateStepDefinitionException firlatir).
 *
 * @author Tural
 */
public class US009Steps {

    private final US009Page page = new US009Page();
    private final LoggerHelper logger = new LoggerHelper();

    // ===== TC01 - Bottom Navbar Category Ikonu Dogrulama =====

    @Then("Kullanici bottom navbarda {string} ikonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_bottom_navbarda_ikonun_gorunur_ve_aktif_oldugunu_dogrular(String iconName) {
        logger.info("Bottom navbar '" + iconName + "' ikonu gorunurluk ve aktiflik dogrulamasi yapilir");
        ReusableMethods.wait(2);

        WebElement icon;
        switch (iconName) {
            case "Category":
                icon = page.categoryNavIcon;
                break;
            case "Home":
                icon = page.homeNavIcon;
                break;
            case "Wishlist":
                icon = page.wishlistNavIcon;
                break;
            case "Profile":
                icon = page.profileNavIcon;
                break;
            default:
                throw new IllegalArgumentException("Bilinmeyen navbar ikonu: " + iconName);
        }

        Assert.assertTrue(iconName + " ikonu gorunur degil!", icon.isDisplayed());
        Assert.assertTrue(iconName + " ikonu aktif degil!", icon.isEnabled());
        logger.info(iconName + " ikonu gorunur ve aktif - dogrulama basarili");
    }

    // ===== TC02 - Category Sayfasinda Basliklarin Dogrulamasi =====

    @Given("Kullanici bottom navbardan {string} ikonuna tiklar")
    public void kullanici_bottom_navbardan_ikonuna_tiklar(String iconName) {
        logger.info("Bottom navbar'dan '" + iconName + "' ikonuna tiklanir");
        ReusableMethods.wait(2);

        if ("Category".equals(iconName)) {
            page.categoryNavIcon.click();
        } else {
            throw new IllegalArgumentException("Bu step su an sadece 'Category' icin destekleniyor: " + iconName);
        }
        ReusableMethods.wait(2);
    }

    @Then("Kullanici {string} basliginin gorunur ve aktif oldugunu dogrular")
    public void kullanici_basliginin_gorunur_ve_aktif_oldugunu_dogrular(String title) {
        logger.info("'" + title + "' basligi gorunurluk ve aktiflik dogrulamasi yapilir");
        ReusableMethods.wait(1);

        WebElement element;
        switch (title) {
            case "Men":
                element = page.menTitle;
                break;
            case "Women":
                element = page.womenTitle;
                break;
            case "Juniors":
                element = page.juniorsTitle;
                break;
            default:
                throw new IllegalArgumentException("Bilinmeyen kategori basligi: " + title);
        }

        Assert.assertTrue(title + " basligi gorunur degil!", element.isDisplayed());
        Assert.assertTrue(title + " basligi aktif degil!", element.isEnabled());
        logger.info(title + " basligi gorunur ve aktif - dogrulama basarili");
    }

    // ===== TC03 - Filtreleme Ikonlari Dogrulamasi =====

    @Then("Kullanici filtreleme ikonunun gorunur ve aktif oldugunu dogrular")
    public void kullanici_filtreleme_ikonunun_gorunur_ve_aktif_oldugunu_dogrular() {
        logger.info("Filtreleme ikonlari gorunurluk ve aktiflik dogrulamasi yapilir");
        ReusableMethods.wait(2);

        List<WebElement> icons = page.getAllCategoryIcons();
        Assert.assertFalse("Filtreleme ikonlari bulunamadi! Liste bos.", icons.isEmpty());
        logger.info("Bulunan filtreleme ikonu sayisi: " + icons.size());

        for (int i = 0; i < icons.size(); i++) {
            WebElement icon = icons.get(i);
            Assert.assertTrue((i + 1) + ". filtreleme ikonu gorunur degil!", icon.isDisplayed());
            Assert.assertTrue((i + 1) + ". filtreleme ikonu aktif degil!", icon.isEnabled());
        }
        logger.info("Tum filtreleme ikonlari gorunur ve aktif - dogrulama basarili");
    }
}