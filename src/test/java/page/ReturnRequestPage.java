package page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import utilities.ReusableMethods;

import java.time.Duration;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static utilities.Driver.getAppiumDriver;

public class ReturnRequestPage {

    public ReturnRequestPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }
    public static AndroidDriver driver = (AndroidDriver) getAppiumDriver();


    // LOCATOR'LAR
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView[1]/android.view.View")
    public static WebElement returnRequestOtherButton;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    public static WebElement returnNoteBox;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Request Return\"])[2]")
    public static WebElement RequestReturnButton;








    /**
     * Bir elementin "bounds" değerlerinin merkezine tıklar.
     * Metodu kullanmak için AppiumDriver örneğini ve bounds dizesini vermeniz gerekir.
     * Bu metod, modern Appium sürümleriyle uyumlu W3C Actions API'sini kullanır.
     *
     * @param driver AppiumDriver (veya AndroidDriver/IOSDriver) örneği.
     * @param bounds "[x1,y1][x2,y2]" formatındaki bounds dizesi.
     * @example ClickUtils.clickOnCenterOfBounds(driver, "[112,725][188,801]");
     */
    public static void clickOnCenterOfBounds(AppiumDriver driver, String bounds) {
        // "[112,725][188,801]" formatını ayrıştırmak için bir regex deseni
        Pattern pattern = Pattern.compile("\\[(\\d+),(\\d+)\\]\\[(\\d+),(\\d+)\\]");
        Matcher matcher = pattern.matcher(bounds);

        if (matcher.matches()) {
            // Koordinatları yakala
            int x1 = Integer.parseInt(matcher.group(1));
            int y1 = Integer.parseInt(matcher.group(2));
            int x2 = Integer.parseInt(matcher.group(3));
            int y2 = Integer.parseInt(matcher.group(4));

            // Merkez noktayı hesapla
            int centerX = (x1 + x2) / 2;
            int centerY = (y1 + y2) / 2;

            System.out.println("Hesaplanan merkez koordinatlara tıklanıyor: (" + centerX + ", " + centerY + ")");

            // Modern Appium (W3C Actions) ile tıklama işlemi
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), centerX, centerY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new Pause(finger, Duration.ofMillis(100))); // Tıklama süresi
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(tap));

        } else {
            // Eğer bounds formatı geçersizse hata fırlat
            throw new IllegalArgumentException("Geçersiz bounds formatı. Beklenen format: '[x1,y1][x2,y2]', Gelen: " + bounds);
        }
    }


    /**
     * content-description (accessibilityId) değeri bilinen bir elemente metin gönderir.
     *
     * @param driver AppiumDriver örneği.
     * @param contentDesc Elementin Appium Inspector'da görünen 'content-description' değeri.
     * @param textToSend Elemente gönderilecek metin.
     */
    public static void sendTextToElementByDescription(AppiumDriver driver, String contentDesc, String textToSend) {
        // Elementi accessibilityId stratejisi ile bul
        WebElement textBox = driver.findElement(AppiumBy.accessibilityId(contentDesc));

        // Metni göndermeden önce alanı temizlemek iyi bir pratiktir
        textBox.clear();
        ReusableMethods.wait(1);
        textBox.click();
        ReusableMethods.wait(1);


        // Metni elemente gönder
        textBox.sendKeys(textToSend);

        System.out.println("'" + textToSend + "' metni, '" + contentDesc + "' açıklamalı elemente başarıyla yazıldı.");
    }


    /**
     * Cihaz ekranındaki sanal klavyeyi gizler.
     * Bu metod, Android cihazlar için klavyenin açık olup olmadığını kontrol eder.
     * Açıksa, kapatmak için 'navigate.back()' (Geri tuşu) komutunu kullanır.
     *
     * @param driver AppiumDriver (veya AndroidDriver) örneği.
     */
    public static void hideKeyboard(AppiumDriver driver) {
        try {
            // Bu metot AndroidDriver'a özel işlevler kullanır.
            if (driver instanceof AndroidDriver) {
                AndroidDriver androidDriver = (AndroidDriver) driver;
                if (androidDriver.isKeyboardShown()) {
                    // Klavyeyi kapatmak için en güvenilir yöntemlerden biri Geri tuşuna basmaktır.
                    androidDriver.navigate().back();
                    System.out.println("Klavye 'Geri' tuşu ile başarıyla kapatıldı.");
                } else {
                    System.out.println("Klavye zaten kapalıydı.");
                }
            } else {
                // Android olmayan platformlar için bu metot şu anda bir işlem yapmıyor.
                // Hata veren driver.hideKeyboard() çağrısı kaldırıldı.
                System.out.println("Mevcut sürücü bir AndroidDriver değil. Klavye kapatma işlemi atlandı.");
            }
        } catch (WebDriverException e) {
            // Herhangi bir hata durumunda testin çökmesini engelle
            System.err.println("Klavye kapatılırken bir hata oluştu, ancak test devam ediyor: " + e.getMessage());
        }
    }


    /**
     * content-description (accessibilityId) değeri bilinen bir elemente çift tıklar (double tap).
     *
     * @param driver AppiumDriver örneği.
     * @param contentDesc Çift tıklanacak elementin 'content-description' değeri.
     */
    public static void doubleClickOnElementByDescription(AppiumDriver driver, String contentDesc) {
        System.out.println("'" + contentDesc + "' açıklamalı elemente çift tıklanıyor...");

        // Elementi accessibilityId stratejisi ile bul
        WebElement elementToDoubleClick = driver.findElement(AppiumBy.accessibilityId(contentDesc));

        // Bir sanal parmak oluştur
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // Çift tıklama hareketini bir dizi eylem olarak tanımla
        Sequence doubleTap = new Sequence(finger, 1);

        // 1. Tıklama: Parmağı elementin merkezine taşı, bas ve çek
        doubleTap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), elementToDoubleClick.getLocation().x, elementToDoubleClick.getLocation().y));
        doubleTap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100))); // Kısa basma süresi
        doubleTap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // İki tıklama arasında kısa bir bekleme (bu, çift tıklama olarak algılanması için kritik)
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100)));

        // 2. Tıklama: Tekrar bas ve çek
        doubleTap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100)));
        doubleTap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Oluşturulan çift tıklama hareketini gerçekleştir
        driver.perform(Collections.singletonList(doubleTap));

        System.out.println("'" + contentDesc + "' açıklamalı elemente başarıyla çift tıklandı.");
    }



    /**
     * Belirtilen süre kadar (milisaniye cinsinden) programın akışını duraklatır.
     * Bu, Thread.sleep() metodunun try-catch bloğuyla sarmalanmış ve daha kolay
     * kullanılabilir hale getirilmiş versiyonudur.
     *
     * @param milliseconds Beklenecek süre (milisaniye).
     * @example WaitUtils.waitFor(500); // Yarım saniye bekler
     */
    public static void waitFor(int milliseconds) {
        try {
            System.out.println(milliseconds + " milisaniye bekleniyor...");
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            // Bu, bekleme işlemi başka bir thread tarafından kesintiye uğratıldığında olur.
            // Bu durumu korumak ve testin neden başarısız olduğunu anlamak için loglamak iyidir.
            Thread.currentThread().interrupt();
            throw new RuntimeException("Bekleme işlemi kesintiye uğradı", e);
        }
    }

    public static void swipeButtonByDescription(String description) {
        AndroidDriver driver = (AndroidDriver) getAppiumDriver();
        int maxScroll = 10;
        int count = 0;
        while (count < maxScroll) {
            try {
                WebElement button = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"" + description + "\")"));
                if (button.isDisplayed()) {
                    System.out.println(button +" bulundu!");
                    break;
                }
            } catch (Exception e) {
                // Buton görünmüyorsa scroll yap
                scrollDown();
                count++;
            }
        }
        if (count == maxScroll) {
            throw new RuntimeException("Add To Cart butonu bulunamadı!");
        }
    }

    public static void scrollDown() {
        AndroidDriver driver = (AndroidDriver) getAppiumDriver();
        try {
            int screenWidth = driver.manage().window().getSize().getWidth();
            int screenHeight = driver.manage().window().getSize().getHeight();
            int left = screenWidth / 4;
            int top = screenHeight / 4;
            int width = screenWidth / 2;
            int height = screenHeight / 2;

            java.util.Map<String, Object> params = new java.util.HashMap<>();
            params.put("left", left);
            params.put("top", top);
            params.put("width", width);
            params.put("height", height);
            params.put("direction", "down");
            params.put("percent", 0.7);
            driver.executeScript("mobile: scrollGesture", params);
        } catch (Exception e) {
            System.out.println("Yeni scrollDown fonksiyonu hata: " + e.getMessage());
        }
    }


















}
