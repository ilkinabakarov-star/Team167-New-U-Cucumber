package stepDefinitions;

import io.cucumber.java.en.Given;
import org.openqa.selenium.interactions.Actions;
import page.QueryCardPage;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import static utilities.Driver.getAppiumDriver;
import static utilities.Driver.quitAppiumDriver;

public class Stepdefinition_US_006_008_011 extends OptionsMet {

    QueryCardPage card=new QueryCardPage();
    Actions actions = new Actions(getAppiumDriver());


    static String categoryName;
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


}
