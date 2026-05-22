package page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.ReusableMethods;

import java.time.Duration;

import static org.junit.Assert.assertTrue;
import static utilities.Driver.getAppiumDriver;

/**
 * US_001 - Home Page Access
 * Bir kullanici olarak site ana sayfasina erisim saglayabilmek istiyorum.
 * AC: App acildiginda ana sayfa erisilebilir olmalidir.
 *
 * Strateji: Ana sayfa acildiginda alt navigasyon barda bulunan
 *           "Profile" ve "Category" butonlari goruntuleniyor ise
 *           ana sayfa basariyla yuklenmis kabul edilir.
 *
 * Locator referansi: US024Page.java (Tural tarafindan tanimlanmis locator'lar)
 */
public class HomePage {

    public HomePage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver(), Duration.ofSeconds(15)), this);
    }

    // ===== ALT NAVIGASYON BAR ELEMENTLERI =====
    // Locator'lar US024Page.java referans alinarak tanimlanmistir

    /** Alt navigasyon bardaki Profile butonu */
    @AndroidFindBy(accessibility = "Profile")
    public WebElement profileNavIcon;

    /** Alt navigasyon bardaki Category butonu */
    @AndroidFindBy(accessibility = "Category")
    public WebElement categoryNavIcon;

    // ===== ANA SAYFA DOGRULAMA METODLARI =====

    /**
     * Ana sayfanin basariyla yuklendigini dogrular.
     * Alt nav bardaki Profile ve Category butonlari goruntuleniyorsa
     * ana sayfa erisimi saglanmis demektir.
     */
    public void verifyHomePageLoaded() {
        ReusableMethods.wait(3);
        assertTrue("Ana sayfa yuklenemedi: Profile alt navigasyon butonu goruntulenemedi!",
                profileNavIcon.isDisplayed());
        assertTrue("Ana sayfa yuklenemedi: Category alt navigasyon butonu goruntulenemedi!",
                categoryNavIcon.isDisplayed());
    }

    public void verifyProfileNavIsDisplayed() {
        assertTrue("Profile alt navigasyon butonu goruntulenemedi!", profileNavIcon.isDisplayed());
    }

    public void verifyCategoryNavIsDisplayed() {
        assertTrue("Category alt navigasyon butonu goruntulenemedi!", categoryNavIcon.isDisplayed());
    }

    public void verifyProfileNavIsClickable() {
        assertTrue("Profile alt navigasyon butonu goruntulenemedi!", profileNavIcon.isDisplayed());
        assertTrue("Profile alt navigasyon butonu tiklanabilir degil!", profileNavIcon.isEnabled());
    }

    public void verifyCategoryNavIsClickable() {
        assertTrue("Category alt navigasyon butonu goruntulenemedi!", categoryNavIcon.isDisplayed());
        assertTrue("Category alt navigasyon butonu tiklanabilir degil!", categoryNavIcon.isEnabled());
    }
}
