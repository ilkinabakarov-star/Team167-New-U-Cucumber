package stepDefinitions;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.ReusableMethods;
import utils.LoggerHelper;
import static page.HistoryPage.*;
import static utilities.Driver.getAppiumDriver;
import static utilities.OptionsMet.clickButtonByDescription;


public class US020_HistorySteps {

     public static AndroidDriver driver = (AndroidDriver) getAppiumDriver();
    // private AndroidDriver driver;
    LoggerHelper logger = new LoggerHelper();
    public static final String oldPaswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]" ;
    public static final String newPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]";
    public static final String comfirmPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]";
    @Given("Kullanici test ortami olusturur")
    public void kullanici_test_ortami_olusturur() {

        getAppiumDriver();
        ReusableMethods.wait(5);
        logger.info("Kullanici test ortami olusturur");

    }

    @Given("Kullanici uzerinde {string} yazan butona tiklar")
    public void kullanici_uzerinde_yazan_butona_tiklar(String buttonName) {

        //driver = (AndroidDriver) Driver.getAppiumDriver();
        // todo buttonIsmi belli ise tiklama
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("Kullanici uzerinde " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("Kullanici phoneBox kutusuna {string} ile tanımlı telefon numarasini girer")
    public void kullanici_phone_box_kutusuna_ile_tanımlı_telefon_numarasini_girer(String phoneNumber) {

        ReusableMethods.wait(3);
        WebElement phoneBox = getAppiumDriver().findElement(By.xpath(phoneBoxXpath));
        phoneBox.click();
        phoneBox.clear();
        phoneBox.sendKeys(phoneNumber);
        logger.info("Kullanici phoneBox kutusuna " + phoneNumber + " ile tanımlı telefon numarasini girer");

    }

    @Given("Kullanici passwordBox kutusuna {string} degerini girer")
    public void kullanici_password_box_kutusuna_degerini_girer(String password) {

        Actions actions = new Actions(getAppiumDriver());
        actions.sendKeys(Keys.TAB).perform();
        actions.sendKeys(password).perform();
        ReusableMethods.wait(1);
        actions.sendKeys(Keys.TAB).perform();
        logger.info("Kullanici passwordBox kutusuna " + password + " degerini girer");

    }

    @Given("Kullanici {string} yazan butona tiklar")
    public void kullanici_yazan_butona_tiklar(String buttonName) {

        ReusableMethods.wait(3);
        WebElement signInButton = getAppiumDriver().findElement(By.xpath("(//android.view.View[@content-desc=\"Sign In\"])[2]"));
        signInButton.click();
        logger.info("Kullanici " + buttonName + " yazan butona tiklar");

    }

    @When("Kullanici {string} ve {string} degerleri ile giris yapar")
    public void kullaniciVeDegerleriIleGirisYapar(String phoneNumber, String password ) {

        loginWithPhoneNumber(phoneNumber, password);
        logger.info("Kullanici " + phoneNumber + " ve " + password + " degerleri ile giris yapar");

    }

    @Given("History kullanicisi {string} yazan butona tiklar")
    public void history_kullanicisi_yazan_butona_tiklar(String buttonName) {

        // todo profileButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("History kullanicisi {string} yazan butana tiklar")
    public void history_kullanicisi_yazan_butana_tiklar(String buttonName) {

        // todo changePasswordButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " yazan butona tiklar");

    }

    @Given("History kullanicisi oldPasswordBox kutusuna eski sifreyi girer")
    public void history_kullanicisi_old_password_box_kutusuna_eski_sifreyi_girer() {

        // todo oldPasswordBox
        ReusableMethods.wait(3);
       // String oldPaswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]";
        WebElement oldPasswordBox = getAppiumDriver().findElement(By.xpath(oldPaswordBoxXpath));
        oldPasswordBox.click();
        oldPasswordBox.clear();
        oldPasswordBox.sendKeys("Query.2026!");
    }

    @Given("History kullancisi newPasswordBox kutusuna yeni sifreyi girer")
    public void history_kullancisi_new_password_box_kutusuna_yeni_sifreyi_girer() {

        // todo newPasswordBox
        ReusableMethods.wait(3);
        // String newPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]";
        WebElement newPasswordBox = getAppiumDriver().findElement(By.xpath(newPasswordBoxXpath));
        newPasswordBox.click();
        newPasswordBox.clear();
        newPasswordBox.sendKeys("Query.2027!");
        logger.info("History kullancisi newPasswordBox kutusuna yeni sifreyi girer");

    }

    @Given("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer")
    public void history_kullanicisi_comfirm_password_box_kutusuna_yeni_sifreyi_girer() {

        // todo comfirmPasswordBox
        ReusableMethods.wait(3);
        // String comfirmPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]";
        WebElement comfirmPasswordBox = getAppiumDriver().findElement(By.xpath(comfirmPasswordBoxXpath));
        comfirmPasswordBox.click();
        comfirmPasswordBox.clear();
        comfirmPasswordBox.sendKeys("Query.2027!");
        logger.info("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer");

    }

    @Given("History kullanicisi {string} butonuna tiklar")
    public void history_kullanicisi_butonuna_tiklar(String buttonName) {

        // todo saveChangesButton
        ReusableMethods.wait(3);
        clickButtonByDescription(buttonName);
        logger.info("History kullanicisi " + " " + buttonName + " butonuna tiklar");


    }


    @When("History kullanicisi oldPaswordBox kutusuna {string} degerini girer")
    public void historyKullanicisiOldPaswordBoxKutusunaDegeriniGirer(String oldPassword) {

        // todo oldPasswordBox
        ReusableMethods.wait(3);
        // String oldPaswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]";
        WebElement oldPasswordBox = getAppiumDriver().findElement(By.xpath(oldPaswordBoxXpath));
        oldPasswordBox.click();
        oldPasswordBox.clear();
        oldPasswordBox.sendKeys(oldPassword);



    }

    @When("History kullancisi newPasswordBox kutusuna {string} degerini girer")
    public void historyKullancisiNewPasswordBoxKutusunaDegeriniGirer(String newPassword) {

        // todo newPasswordBox
        ReusableMethods.wait(3);
        // String newPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]";
        WebElement newPasswordBox = getAppiumDriver().findElement(By.xpath(newPasswordBoxXpath));
        newPasswordBox.click();
        newPasswordBox.clear();
        newPasswordBox.sendKeys(newPassword);
        logger.info("History kullancisi newPasswordBox kutusuna yeni sifreyi girer");

    }

    @When("History kullanicisi comfirmPaswordBox kutusuna {string} degerini girer")
    public void historyKullanicisiComfirmPaswordBoxKutusunaDegeriniGirer(String newPassword) {

        // todo comfirmPasswordBox
        ReusableMethods.wait(3);
        // String comfirmPasswordBoxXpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]";
        WebElement comfirmPasswordBox = getAppiumDriver().findElement(By.xpath(comfirmPasswordBoxXpath));
        comfirmPasswordBox.click();
        comfirmPasswordBox.clear();
        comfirmPasswordBox.sendKeys(newPassword);
        logger.info("History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer");
    }
}
