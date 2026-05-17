package page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.time.Duration;

/**
 * US009 - Kategoriler Sayfasi Page Object
 *
 * User Story:
 *   Bir kullanici olarak Kategoriler basligi altinda sitede bulunan
 *   tum kategorileri gorebilmek istiyorum.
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

    // ===== LOGIN AKIS ELEMENTLERI =====

    /** Bottom navbar'daki Profile ikonu */
    @AndroidFindBy(accessibility = "Profile")
    public WebElement profileNavIcon;

    /** Profile sayfasindaki Sign In butonu (ilk gorulen) */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Sign In']")
    public WebElement signInButtonFirst;

    /** "Use Email Instead" butonu - telefon modu icin */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='*Use Email Instead']")
    public WebElement useEmailInsteadButton;

    /** Email input - "Email" label'inin yanindaki EditText */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText[1]")
    public WebElement emailInput;

    /** Password input - "Password" label'inin yanindaki EditText */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Password']/following-sibling::android.widget.EditText[1]")
    public WebElement passwordInput;

    /** Login formundaki Sign In submit butonu */
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Sign In'])[2]")
    public WebElement signInSubmitButton;

    // ===== BOTTOM NAVBAR (AC1) =====

    /** Bottom navbar'daki Category ikonu */
    @AndroidFindBy(accessibility = "Category")
    public WebElement categoryNavIcon;

    // ===== CATEGORY SAYFASI BASLIKLAR (AC2) =====

    @AndroidFindBy(accessibility = "Men")
    public WebElement menTitle;

    @AndroidFindBy(accessibility = "Women")
    public WebElement womenTitle;

    @AndroidFindBy(accessibility = "Juniors")
    public WebElement juniorsTitle;

    // ===== FILTRE IKONU (AC3) =====

    /**
     * Filtreleme ikonu - bounds tabanli locator.
     *
     * Aciklama:
     *   Uygulama Flutter ile yazildigi icin elementlere content-desc atanmamis.
     *   Sayfa degisse bile ikonun ekrandaki konumu (bounds) ve hiyerarsideki
     *   sirasi (index) sabit kaldigi icin bu en sagla locator.
     *   Sadece gecici elementId degisiyor.
     *
     *   Men, Women, Juniors sayfalarinin uchunde de ayni bounds'da bulunur.
     */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@bounds='[1454,266][1529,340]']")
    public WebElement filterIcon;
}