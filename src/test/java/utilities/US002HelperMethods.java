package utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;

public class US002HelperMethods {

    /**
     * Testin çalıştığı cihazın ekran boyutlarını otomatik alır.
     * Gönderilen X ve Y piksel değerlerini o cihazın maksimum boyutlarına oranlayarak
     * tıklama işlemini gerçekleştirir.
     *
     * @author Samet/Revetis
     * @param driver   Aktif AndroidDriver nesnesi (Cihaz ekran boyutunu okumak için kullanılır)
     * @param inputX   O anki cihaz ekranında tıklanmak istenen ham X pikseli
     * @param inputY   O anki cihaz ekranında tıklanmak istenen ham Y pikseli
     */
    public static void clickByDynamicRatio(AndroidDriver driver, int inputX, int inputY) {
        // 1. Testin o an koşturulduğu cihazın ekran genişliğini ve yüksekliğini piksel olarak alır.
        // Bu sayede farklı ekran boyutlarına sahip cihazlarda dinamik sınır tespiti yapılır.
        int currentWidth = driver.manage().window().getSize().getWidth();
        int currentHeight = driver.manage().window().getSize().getHeight();

        // 2. Girilen X ve Y değerlerini, cihazın mevcut maksimum boyutlarına bölerek anlık oranı hesaplar.
        // Double cast işlemi, bölme sonucunun küsuratlı (0.31 gibi) doğru hesaplanmasını sağlar.
        double dynamicWidthRatio = (double) inputX / currentWidth;
        double dynamicHeightRatio = (double) inputY / currentHeight;

        // 3. Hesaplanan bu anlık oranları, cihazın boyutlarıyla tekrar işleyerek
        // clickGesture mekanizmasının güvenle basabileceği nihai koordinatları netleştirir.
        int finalX = (int) (currentWidth * dynamicWidthRatio);
        int finalY = (int) (currentHeight * dynamicHeightRatio);

        // 4. Android sürücüsüne ham komutu göndererek hedef noktaya tıklama aksiyonunu tetikler.
        driver.executeScript("mobile: clickGesture", ImmutableMap.of(
                "x", finalX,
                "y", finalY
        ));
    }
}
