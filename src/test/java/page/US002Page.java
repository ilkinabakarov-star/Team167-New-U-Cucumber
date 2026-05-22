package page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;

import static utilities.Driver.getAppiumDriver;

public class US002Page {

    public US002Page() {
        PageFactory.initElements(
                new AppiumFieldDecorator(Driver.getAppiumDriver(), Duration.ofSeconds(2)),
                this
        );
    }
    public static AndroidDriver driver = (AndroidDriver) getAppiumDriver();


    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Home']/parent::android.view.View")
    public WebElement altBarNavigationList;

    public WebElement getAltBarNavigation(String name){
        return altBarNavigationList.findElement(AppiumBy.xpath(".//android.widget.ImageView[@content-desc='" + name + "']"));
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ScrollView\").childSelector(new UiSelector().className(\"android.view.View\").instance(0))")
    public WebElement slider;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sing In To See Your Info\")")
    public WebElement signInTextInSignInPage;

    @AndroidFindBy(accessibility = "Men")
    public WebElement menCategoryInCategoryPage;

    @AndroidFindBy(accessibility = "Shopping Cart")
    public WebElement shoppingCartTextInCart;

    @AndroidFindBy(accessibility = "Wishlist")
    public WebElement wishlistTextInWishlist;

    @AndroidFindBy(accessibility = "My Account")
    public WebElement myAccountButtonInProfilePage;


    @AndroidFindBy(xpath = "//android.widget.ScrollView/preceding-sibling::android.view.View//android.widget.ImageView[@clickable='true'][last()]")
    public WebElement searchButtonInTopbar;

    public WebElement getSearchBox() {
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(15));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.className("android.widget.EditText")
        ));
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Success\n Logged Out Successfully.\")")
    public WebElement loggedOutNotification;

    @AndroidFindBy(className = "android.widget.EditText")
    public WebElement searchBoxInSearchSection;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc, 'Products Found')]")
    public WebElement searchResultCountInSearchResultPage;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(17)")
    public WebElement cartButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ScrollView\")")
    public WebElement mainPageScrollView;

    @AndroidFindBy(accessibility = "Sign In")
    public WebElement signInButtonInProfilePage;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"*Use Email Instead\")")
    public WebElement useEmailButtonInSignInPage;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    public WebElement emailInputInSignInPage;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    public WebElement passwordInputInSignInPage;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\").instance(1)")
    public WebElement signInButtonInSignInPage;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Logout\"]")
    public WebElement logoutButtonInProfilePage;




}