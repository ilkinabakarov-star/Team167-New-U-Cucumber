package page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.time.Duration;
import java.util.List;

/**
 * US009 - Kategoriler Sayfasi Page Object
 *
 * Bu sayfa, ana sayfa bottom navbar'daki Category ikonuna tiklandiginda
 * acilan sayfayi temsil eder. Men, Women, Juniors basliklari ve her birinin
 * yanindaki kategori ikonlari burada bulunur.
 *
 * @author Tural
 */
public class US009Page {

    public US009Page() {
        PageFactory.initElements(
                new AppiumFieldDecorator(Driver.getAppiumDriver(), Duration.ofSeconds(15)),
                this
        );
    }

    // ===== BOTTOM NAVBAR =====

    /** Bottom navbar'daki Category ikonu (ana sayfada gorunur) */
    @AndroidFindBy(accessibility = "Category")
    public WebElement categoryNavIcon;

    /** Bottom navbar'daki Home ikonu */
    @AndroidFindBy(accessibility = "Home")
    public WebElement homeNavIcon;

    /** Bottom navbar'daki Wishlist ikonu */
    @AndroidFindBy(accessibility = "Wishlist")
    public WebElement wishlistNavIcon;

    /** Bottom navbar'daki Profile ikonu */
    @AndroidFindBy(accessibility = "Profile")
    public WebElement profileNavIcon;

    // ===== CATEGORY SAYFASI BASLIKLAR =====

    /** Category sayfasindaki Men basligi */
    @AndroidFindBy(accessibility = "Men")
    public WebElement menTitle;

    /** Category sayfasindaki Women basligi */
    @AndroidFindBy(accessibility = "Women")
    public WebElement womenTitle;

    /** Category sayfasindaki Juniors basligi */
    @AndroidFindBy(accessibility = "Juniors")
    public WebElement juniorsTitle;

    // ===== CATEGORY SAYFASI IKONLAR (filtreleme/secim ikonlari) =====

    /**
     * Men basliginin yanindaki kategori ikonu.
     * Tree yapisina gore Men View'inin kardesi olan ImageView.
     */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Men']/following-sibling::android.widget.ImageView[1]")
    public WebElement menIcon;

    /** Women basliginin yanindaki kategori ikonu */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Women']/following-sibling::android.widget.ImageView[1]")
    public WebElement womenIcon;

    /** Juniors basliginin yanindaki kategori ikonu */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Juniors']/following-sibling::android.widget.ImageView[1]")
    public WebElement juniorsIcon;

    /**
     * Category sayfasindaki tum kategori secim ikonlarini liste olarak doner.
     * AC: "Filtreleme ikonlari aktif olmalidir" - hepsini topluca dogrulamak icin.
     */
    public List<WebElement> getAllCategoryIcons() {
        return Driver.getAppiumDriver().findElements(
                AppiumBy.xpath("//android.view.View[@content-desc='Men' or @content-desc='Women' or @content-desc='Juniors']/following-sibling::android.widget.ImageView[1]")
        );
    }
}