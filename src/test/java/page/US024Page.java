package page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.time.Duration;

/**
 * US024 - Odeme Sayfasi Page Object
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

    @AndroidFindBy(accessibility = "White")
    public WebElement whiteColorOption;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Add To Cart']")
    public WebElement addToCartButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@bounds='[1393,2289][1568,2464]']")
    public WebElement cartIcon;

    // ===== CHECKOUT ELEMENTLERI =====
    @AndroidFindBy(accessibility = "Proceed to Checkout")
    public WebElement proceedToCheckoutButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Edit']")
    public WebElement shippingAddressEditButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Add New Address']")
    public WebElement addNewAddressButton;

    // ===== ADRES FORMU ELEMENTLERI =====
    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    public WebElement fullNameInput;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    public WebElement addressEmailInput;

    /** Telefon alan kodu butonu (Varsayilan: +1201) */
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='+1201']")
    public WebElement phoneCountryCodeButton;

    /** Telefon numarasi input - Orijinal path ve sıralı alternatif */
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View/android.widget.EditText[3]")
    public WebElement phoneNumberInput;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    public WebElement phoneNumberInputFallback;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Country']")
    public WebElement countryDropdown;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='State']")
    public WebElement stateDropdown;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='City']")
    public WebElement cityDropdown;

    /** Zip code input - Sıralı veya alternatif indeks yapıları */
    @AndroidFindBy(xpath = "//android.widget.EditText[@index='3']")
    public WebElement zipCodeInput;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[4]")
    public WebElement zipCodeInputFallback;

    /** Street address input - Sıralı veya alternatif indeks yapıları */
    @AndroidFindBy(xpath = "//android.widget.EditText[@index='4']")
    public WebElement streetAddressInput;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[5]")
    public WebElement streetAddressInputFallback;

    // ===== KAYITLI ADRES SECIMI =====
    /** Tural Seyidzade adi ve Radhuspladsen 1 sokagini iceren adres karti */
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Tural Seyidzade') and contains(@content-desc, 'Radhuspladsen 1')]")
    public WebElement profileAddressCard;

    // ===== ODEME ELEMENTLERI =====
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Save & Pay']")
    public WebElement savePayButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Stripe']")
    public WebElement stripeOption;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Confirm Order']")
    public WebElement confirmOrderButton;

    /** Stripe Kart Numarasi Giriş Alani */
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='root']/android.view.View/android.view.View/android.view.View[2]")
    public WebElement cardNumberInput;
}