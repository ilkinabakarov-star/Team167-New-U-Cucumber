package page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.time.Duration;

/**
 * US012 - Urun Detay Sayfasi Page Object
 *
 * Akis:
 *   Ana Sayfa -> Profile -> Sign In -> Email Login
 *   -> Category -> Men -> Adidas Ultraboost 21 Sneakers
 *   -> Urun detay sayfasi (Details, Videos, Review, Shipping & Return)
 *
 * @author Tural
 */
public class US012Page {

    public US012Page() {
        PageFactory.initElements(
                new AppiumFieldDecorator(Driver.getAppiumDriver(), Duration.ofSeconds(15)),
                this
        );
    }

    // ===== LOGIN AKIS ELEMENTLERI =====

    /** Bottom navbar'daki Profile ikonu */
    @AndroidFindBy(accessibility = "Profile")
    public WebElement profileNavIcon;

    /** Profile sayfasindaki Sign In butonu (ilk gorulen) */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Sign In']")
    public WebElement signInButtonFirst;

    /**
     * "Use Email Instead" butonu - sayfa telefon modu ile aciliyorsa email moduna gecirir.
     * Bazen sayfa zaten email modunda acilir, o durumda bulunmaz.
     */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='*Use Email Instead']")
    public WebElement useEmailInsteadButton;

    /**
     * Email input alani.
     * "Email" label'inin yanindaki EditText - following-sibling kullanildi.
     * Bu strateji index'e bagimli degil, en sagla yontem.
     */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText[1]")
    public WebElement emailInput;

    /**
     * Password input alani.
     * "Password" label'inin yanindaki EditText.
     */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Password']/following-sibling::android.widget.EditText[1]")
    public WebElement passwordInput;

    /**
     * Login formundaki Sign In submit butonu.
     * Sayfada 2. "Sign In" content-desc'i (ilki sayfa basligi).
     */
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Sign In'])[2]")
    public WebElement signInSubmitButton;

    // ===== CATEGORY -> URUN NAVIGASYON ELEMENTLERI =====

    /** Bottom navbar'daki Category ikonu */
    @AndroidFindBy(accessibility = "Category")
    public WebElement categoryNavIcon;

    /** Category sayfasindaki Men basligi */
    @AndroidFindBy(accessibility = "Men")
    public WebElement menTitle;

    /**
     * Adidas Ultraboost 21 Sneakers urunu.
     */
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc, 'Adidas Ultraboost 21 Sneakers')]")
    public WebElement adidasUltraboostProduct;

    /** Urun detay sayfasindaki White renk secimi */
    @AndroidFindBy(accessibility = "White")
    public WebElement whiteColorOption;

    // ===== URUN DETAY SAYFASI BASLIKLARI (AC2-AC6) =====

    @AndroidFindBy(accessibility = "Details")
    public WebElement detailsTab;

    @AndroidFindBy(accessibility = "Videos")
    public WebElement videosTab;

    @AndroidFindBy(accessibility = "Review")
    public WebElement reviewTab;

    @AndroidFindBy(accessibility = "Shipping & Return")
    public WebElement shippingReturnTab;
}
