package page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.time.Duration;

/**
 * US024 - Odeme Sayfasi Page Object
 *
 * User Story:
 *   Kayitli bir kullanici olarak kontrollerini sagladigim siparislerimin
 *   odemesini gerceklestirebilecegim bir odeme sayfasi olmasini istiyorum.
 *
 * Akis:
 *   Login -> Category -> Men -> Adidas Ultraboost -> Scroll + Add to Cart
 *   -> Sepet -> Proceed to Checkout -> Edit Shipping
 *   -> Add New Address -> Form doldur -> Save & Pay -> Stripe -> Confirm Order
 *
 * @author Tural
 */
public class US024Page {

    public US024Page() {
        PageFactory.initElements(
                new AppiumFieldDecorator(Driver.getAppiumDriver(), Duration.ofSeconds(15)),
                this
        );
    }

    // ===== LOGIN AKIS ELEMENTLERI =====

    @AndroidFindBy(accessibility = "Profile")
    public WebElement profileNavIcon;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Sign In']")
    public WebElement signInButtonFirst;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='*Use Email Instead']")
    public WebElement useEmailInsteadButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText[1]")
    public WebElement emailInput;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Password']/following-sibling::android.widget.EditText[1]")
    public WebElement passwordInput;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Sign In'])[2]")
    public WebElement signInSubmitButton;

    // ===== URUN SAYFASI ELEMENTLERI =====

    @AndroidFindBy(accessibility = "Category")
    public WebElement categoryNavIcon;

    @AndroidFindBy(accessibility = "Men")
    public WebElement menTitle;

    /** Urun detay sayfasindaki White renk secimi */
    @AndroidFindBy(accessibility = "White")
    public WebElement whiteColorOption;

    /** Add To Cart butonu */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Add To Cart']")
    public WebElement addToCartButton;

    /**
     * Sag alt kosedeki sepet (cart) ikonu - bounds tabanli locator
     */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@bounds='[1393,2289][1568,2464]']")
    public WebElement cartIcon;

    // ===== CHECKOUT ELEMENTLERI =====

    /**
     * Proceed to Checkout butonu.
     * Accessibility (content-desc) kullaniliyor - widget type'a bagimli degil.
     */
    @AndroidFindBy(accessibility = "Proceed to Checkout")
    public WebElement proceedToCheckoutButton;

    /** Shipping Address kismindaki Edit butonu */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Edit']")
    public WebElement shippingAddressEditButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Add New Address']")
    public WebElement addNewAddressButton;

    // ===== ADRES FORMU ELEMENTLERI =====

    @AndroidFindBy(xpath = "//android.widget.EditText[@index='0']")
    public WebElement fullNameInput;

    @AndroidFindBy(xpath = "//android.widget.EditText[@index='1']")
    public WebElement addressEmailInput;

    /** Telefon alan kodu butonu - tiklama yapinca dropdown acilir */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='+1201']")
    public WebElement phoneCountryCodeButton;

    /** Telefon numarasi input alani (3. EditText - dropdown'dan sonraki) */
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View/android.widget.EditText[3]")
    public WebElement phoneNumberInput;

    /** Country dropdown - tiklayinca acilir */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Country']")
    public WebElement countryDropdown;

    /** State dropdown - tiklayinca acilir */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='State']")
    public WebElement stateDropdown;

    /** City dropdown - tiklayinca acilir */
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='City']")
    public WebElement cityDropdown;

    /** Zip code input - 4. EditText */
    @AndroidFindBy(xpath = "//android.widget.EditText[@index='3']")
    public WebElement zipCodeInput;

    /** Street address input - 5. EditText */
    @AndroidFindBy(xpath = "//android.widget.EditText[@index='4']")
    public WebElement streetAddressInput;

    // ===== KAYITLI ADRES SECIMI =====

    /**
     * Adres listesinde kayitli adres karti.
     * Tural Seyidzade adi ve Radhuspladsen 1 sokagini iceren adres.
     */
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Tural Seyidzade') and contains(@content-desc, 'Radhuspladsen 1')]")
    public WebElement savedAddressCard;

    // ===== ODEME ELEMENTLERI =====

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Save & Pay']")
    public WebElement savePayButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Stripe']")
    public WebElement stripeOption;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Confirm Order']")
    public WebElement confirmOrderButton;
}