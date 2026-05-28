package stepDefinitions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileCommand;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.cucumber.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.QueryCardPage;
import page.WishListPage;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;
import java.time.Duration;
import java.util.Map;

import static org.junit.Assert.assertTrue;
import static page.WishListPage.rememberMeCheckBox;
import static page.WishListPage.rememberMeCheckBoxx;
import static utilities.Driver.getAppiumDriver;
import static utilities.Driver.quitAppiumDriver;

public class Stepdefinition_US_006_008_011 extends OptionsMet {

    QueryCardPage card=new QueryCardPage();
    Actions actions = new Actions(getAppiumDriver());
    AndroidDriver driver= (AndroidDriver) getAppiumDriver();
    WishListPage wishListPage = new WishListPage();




    static String popularBrandName;
    static String productName;

    @Given("User makes driver adjustments.")
    public void user_makes_driver_adjustments() {
        getAppiumDriver();
    }


    @Given("User clicks the button with description {string}.")
    public void user_clicks_the_button_with_description(String description) {
        ReusableMethods.wait(6);
        clickButtonByDescription(description);

    }



    @Given("User clicks tap coordinates {int}, {int} Remember me Checkbox.")
    public void user_clicks_tap_coordinates_(Integer x, Integer y) {
        ReusableMethods.wait(1);
        OptionsMet.touchDown(x, y);
        ReusableMethods.wait(1);
       // WishListPage.signInLoginButton.click();
        //driver.navigate().back();
    }
    @Given("User clicks tap Remember me Checkbox.")
    public void user_clicks_tap_coordinates_remember_me_checkbox() {


        rememberMeCheckBox.click();


    }


    @Given("Verifies that the text {string} is displayed on the screen.")
    public void verifies_that_the_text_is_displayed_on_the_screen(String name) {
        ReusableMethods.wait(1);
        VerifyElementText(name);
    }

    @Given("User enters phone number {string} into the phone number textbox.")
    public void user_enters_phone_number_into_the_phone_number_textbox(String phone) {
        ReusableMethods.wait(1);
        card.ForgetPasswordPhoneBox(phone);
    }

    @Given("User enters {string} into both the New Password and Confirm Password textboxes.")
    public void user_enters_into_both_the_new_password_and_confirm_password_textboxes(String newPassword) {
        ReusableMethods.wait(1);
        card.NewPassword(newPassword);
    }

    @Given("Verifies that the username {string} is displayed on the screen.")
    public void verifies_that_the_username_is_displayed_on_the_screen(String username) {
        ReusableMethods.wait(2);
        VerifyElementText(username);
    }

    @Given("Driver turns off.")
    public void driver_turns_off() {
        quitAppiumDriver();

    }

    @Given("As a user muss be wrong {string} phone and wrong {string} password Login.")
    public void as_a_user_muss_be_phone_and_password_login(String email, String password) {
        wishListPage.hataliLogin(email, password);

    }

    @Given("As a user muss be {string} phone and {string} password Login..")
    public void as_a_user_muss_be_email_and_password_login(String email, String password) {
        wishListPage.Login(email, password);

    }

    @Given("User clicks tap coordinates {int}, {int}.")
    public void user_clicks_tap_coordinates(Integer x, Integer y) {
        ReusableMethods.wait(1);
        OptionsMet.touchDown(x, y);
        ReusableMethods.wait(1);

    }

    @Given("As a user muss be {string} phone and {string} password Login.")
    public void as_a_user_muss_be_phone_and_password_login_(String phoneNumber, String password) {
        wishListPage.phoneNumberSendTextBox(phoneNumber, password);

    }

    @Given("User verifies the {string} button is viewable and clickable.")
    public void user_verifies_the_button_is_viewable_and_clickable(String text) {

        // OptionsMet.viewAndClick(text);
        AndroidDriver driver = (AndroidDriver) getAppiumDriver();
        WebElement button = driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiSelector().description(\"" + text + "\")"));

        assertTrue(button.isDisplayed());
        assertTrue(button.isEnabled());
        button.click();

    }

    /***US 11   **/
    @Given("User clicks the button with itemName {string} and {string} and {string} added WishList.")
    public void user_clicks_the_button_with_item_name_and_and_added_wish_list(String itemName, String reviews, String price) {
        xPathElementClick(itemName, reviews, price);
    }

    @Given("User swipe to screen coordinates {int}, {int}, {int}, {int}.")
    public void user_swipe_to_screen_coordinates(Integer x, Integer y, Integer endX, Integer endY) throws InvalidMidiDataException {
        ReusableMethods.wait(2);
        OptionsMet.swipe(x, y, endX, endY);
        ReusableMethods.wait(2);
    }

    @Given("wishlist should contain products.")
    public void wishlistShouldContainProducts() {


            WebElement productCount = driver.findElement(
                    By.xpath("//android.view.View[contains(@content-desc,'Products Found')]")
            );

            String text = productCount.getAttribute("content-desc");

            System.out.println(text);

            // "(5 Products Found)" -> 5
            String numberOnly = text.replaceAll("[^0-9]", "");

            int count = Integer.parseInt(numberOnly);

             assertTrue("Wishlist boşdur!",count > 0);
        }


}


