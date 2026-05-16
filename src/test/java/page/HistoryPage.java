package page;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import utilities.ReusableMethods;
import utils.LoggerHelper;

import java.time.Duration;

import static utilities.Driver.getAppiumDriver;
import static utilities.OptionsMet.clickButtonByDescription;

public class HistoryPage {

    static LoggerHelper logger = new  LoggerHelper();

    public static final String phoneBoxXpath= "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]";
    public static final String signInButtonXpath= "(//android.view.View[@content-desc=\"Sign In\"])[2]";

    public HistoryPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver(), Duration.ofSeconds(15)), this);
    }
    public static AndroidDriver driver= (AndroidDriver) getAppiumDriver();

    // //android.widget.FrameLayout[@resource-id="android:id/content"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]
    // (//android.view.View[@content-desc="Sign In"])[2]

    public static void loginWithPhoneNumber(String phoneNumber, String password){


        // PROFİLE BUTONU
        ReusableMethods.wait(3);
        // todo buttonIsmi belli ise tiklama
        String buttonName = "Profile";
        clickButtonByDescription(buttonName);
        logger.info("Kullanici uzerinde " + " " + buttonName + "yazan butona tiklar");


        // SignInButton
        ReusableMethods.wait(3);
        // todo buttonIsmi belli ise tiklama
        String buttonName2 = "Sign In";
        clickButtonByDescription(buttonName2);
        logger.info("Kullanici uzerinde " + " " + buttonName2 + "yazan butona tiklar");

        ReusableMethods.wait(3);

        // //android.widget.FrameLayout[@resource-id="android:id/content"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]
        WebElement phoneBox = getAppiumDriver().findElement(By.xpath(phoneBoxXpath));
        phoneBox.click();
        phoneBox.clear();
        phoneBox.sendKeys(phoneNumber);
        logger.info("Kullanici phoneBox kutusuna " + phoneNumber + "ile tanımlı telefon numarasini girer");

        Actions actions = new Actions(getAppiumDriver());
        actions.sendKeys(Keys.TAB).perform();
        actions.sendKeys(password).perform();
        ReusableMethods.wait(1);
        actions.sendKeys(Keys.TAB).perform();

        logger.info("Kullanici passwordBox kutusuna " + password + "degerini girer");


        ReusableMethods.wait(3);
        WebElement signInButton = getAppiumDriver().findElement(By.xpath("(//android.view.View[@content-desc=\"Sign In\"])[2]"));
        signInButton.click();
        logger.info("Kullanici " + buttonName + "yazan butona tiklar");












    }







































}
