package page;

import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import javax.sound.midi.InvalidMidiDataException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static utilities.Driver.getAppiumDriver;

/**
 * US_004 - Categories Page Object
 *
 * Bir kullanici olarak anasayfada categories basligi altinda kategorileri
 * gorup istedigim kategoriden urun secebilmek istiyorum.
 *
 * AC: Anasayfada Categories basligi altinda tum kategoriler gorunur olmali.
 *
 * NOT: Bu class US_004 icin tamamen izole edilmis bir Page Object'tir.
 *      QueryCardPage veya ReusableMethods icindeki kategori method'larina
 *      bagimli degildir. Tum mantik bu class icinde.
 */
public class US004Page {

    public US004Page() {
        PageFactory.initElements(
                new AppiumFieldDecorator(getAppiumDriver(), Duration.ofSeconds(15)),
                this
        );
    }

    // ===== ANA SAYFA / ALT NAVIGASYON ELEMENTLERI =====

    /** Alt navigasyon bar - Categories butonu */
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Categories\")")
    public WebElement categoriesNavButton;

    // ===== CATEGORIES SAYFASI ELEMENTLERI =====

    /** Categories sayfasinda urun listesi acildiginda gosterilen baslik */
    @AndroidFindBy(xpath = "(//android.view.View)[6]")
    public WebElement categoryPageTitle;

    // ===== URUN DETAY SAYFASI ELEMENTLERI =====

    /** Urun detay sayfasinda urun adinin gosterildigi element */
    @AndroidFindBy(xpath = "(//android.view.View)[10]")
    public WebElement productDetailName;

    // ===== BEKLENEN KATEGORI LISTESI (AC referansi) =====

    /**
     * AC'ye gore anasayfada gorunmesi gereken tum kategoriler.
     * Bu liste mevcut projedeki test verilerinden alinmistir.
     */
    public static final List<String> EXPECTED_CATEGORIES = List.of(
            "Men", "Men Clothing", "Men T-Shirt", "Men Shorts",
            "Men Coat", "Men Suit", "Men Shoes", "Men Sneakers",
            "Men Classic Shoes", "Men Boots", "Men Casual Shoes",
            "Men Accessories", "Men Bags", "Men Socks", "Men Watch",
            "Women", "Women Clothing", "Woman Dresses - Skirts",
            "Woman T-shirt", "Woman Trousers", "Woman Coat",
            "Women Shoes", "Women Casual Shoes", "Women Classic Shoes",
            "Women's Boots", "Women Sneakers", "Women Accessories",
            "Women Bags", "Women Watch", "Women Jewelry",
            "Juniors", "Juniors Clothing", "Girl Clothes",
            "Juniors Sleepwear", "Boy Clothes", "Baby Clothes",
            "Juniors Shoes", "Girl Shoes", "Boy Shoes",
            "Juniors Accessories", "Juniors Bags", "Juniors Hat & Beres",
            "Toys"
    );

    // ===== AKSIYON METHODLARI =====

    /**
     * Alt nav bardaki Categories butonuna tiklar.
     * Ana sayfa yuklenmis ve Categories butonu gorunur olmali.
     */
    public void clickCategoriesNavButton() {
        sleep(2);
        assertTrue("Categories butonu goruntulenemedi!", categoriesNavButton.isDisplayed());
        assertTrue("Categories butonu tiklanabilir degil!", categoriesNavButton.isEnabled());
        categoriesNavButton.click();
        sleep(2);
    }

    /**
     * Tum kategorileri swipe ederek toplar ve liste olarak doner.
     * Listenin sonuna ulasildiginda durur.
     */
    public List<String> collectAllVisibleCategories() throws InvalidMidiDataException {
        List<String> collected = new ArrayList<>();
        boolean reachedEnd = false;

        while (!reachedEnd) {
            List<WebElement> visibleCategories = getAppiumDriver().findElements(
                    By.xpath("(//android.view.View)[11]//android.view.View")
            );

            for (WebElement category : visibleCategories) {
                String name = category.getAttribute("content-desc");
                if (name != null && !name.equals("null") && !name.trim().isEmpty()) {
                    if (!collected.contains(name)) {
                        collected.add(name);
                    }
                }
            }

            // Saga dogru kaydir (sonraki kategorileri gormek icin)
            swipe(1188, 1162, 0, 1162);
            sleep(1);

            // Son gorulen kategori, listede son eklenen ile ayniysa bittik
            List<WebElement> nowVisible = getAppiumDriver().findElements(
                    By.xpath("(//android.view.View)[11]//android.view.View")
            );

            if (nowVisible.isEmpty() || collected.isEmpty()) {
                break;
            }

            String lastNowVisible = nowVisible.get(nowVisible.size() - 1).getAttribute("content-desc");
            String lastCollected = collected.get(collected.size() - 1);

            if (lastNowVisible != null && lastNowVisible.equals(lastCollected)) {
                reachedEnd = true;
            }
        }
        return collected;
    }

    /**
     * Toplanmis kategori listesini beklenen liste ile sirali olarak karsilastirir.
     */
    public void verifyAllCategoriesAreVisible(List<String> actualCategories) {
        assertTrue("Hicbir kategori bulunamadi!", !actualCategories.isEmpty());

        for (int i = 0; i < actualCategories.size() && i < EXPECTED_CATEGORIES.size(); i++) {
            assertEquals(
                    "Kategori sirasi/adi uyusmuyor (index " + i + ")",
                    EXPECTED_CATEGORIES.get(i),
                    actualCategories.get(i)
            );
        }
    }

    /**
     * Belirli bir kategoriyi (ornek: "Toys") bulup tiklar.
     * Eger kategori gorunmuyorsa saga/sola swipe ederek arar.
     */
    public void selectCategory(String categoryName) throws InvalidMidiDataException {
        boolean found = false;
        boolean reachedEnd = false;
        List<String> seen = new ArrayList<>();

        while (!found) {
            List<WebElement> visibleCategories = getAppiumDriver().findElements(
                    By.xpath("(//android.view.View)[11]//android.view.View")
            );

            for (WebElement category : visibleCategories) {
                String name = category.getAttribute("content-desc");
                if (name != null && !name.equals("null") && !name.trim().isEmpty()) {
                    if (!seen.contains(name)) {
                        seen.add(name);
                    }
                    if (name.equals(categoryName)) {
                        category.click();
                        found = true;
                        sleep(2);
                        return;
                    }
                }
            }

            if (reachedEnd) {
                // Tum liste tarandi, kategori bulunamadi
                throw new AssertionError("Kategori bulunamadi: " + categoryName);
            }

            String beforeSwipe = visibleCategories.isEmpty() ? "" :
                    visibleCategories.get(visibleCategories.size() - 1).getAttribute("content-desc");

            swipe(1188, 1162, 0, 1162);
            sleep(1);

            List<WebElement> afterSwipe = getAppiumDriver().findElements(
                    By.xpath("(//android.view.View)[11]//android.view.View")
            );
            String afterLast = afterSwipe.isEmpty() ? "" :
                    afterSwipe.get(afterSwipe.size() - 1).getAttribute("content-desc");

            if (beforeSwipe.equals(afterLast)) {
                reachedEnd = true;
            }
        }
    }

    /**
     * Secilen kategori sayfasinin (urun listesi) basliginin dogru oldugunu kontrol eder.
     */
    public void verifyCategoryPageDisplayed(String expectedCategoryName) {
        sleep(2);
        assertTrue("Kategori sayfa basligi goruntulenemedi!", categoryPageTitle.isDisplayed());
        String actualTitle = categoryPageTitle.getAttribute("content-desc");
        assertEquals(
                "Kategori sayfa basligi beklenenle uyusmuyor!",
                expectedCategoryName,
                actualTitle
        );
    }

    /**
     * Listede istenen urunu bulup tiklar (UiScrollable + descriptionContains kullanir).
     */
    public void selectProduct(String productNamePart) {
        getAppiumDriver().findElement(
                MobileBy.AndroidUIAutomator(
                        "new UiScrollable(new UiSelector()).scrollIntoView(" +
                                "new UiSelector().descriptionContains(\"" + productNamePart + "\"));"
                )
        ).click();
        sleep(2);
    }

    /**
     * Urun detay sayfasinin acildigini ve dogru urunun gosterildigini dogrular.
     */
    public void verifyProductDetailDisplayed(String expectedProductNamePart) {
        sleep(2);

        if (productDetailName == null) {
            throw new AssertionError("Urun detay elementi bulunamadi!");
        }

        String actualContentDesc = productDetailName.getAttribute("content-desc");

        if (actualContentDesc == null) {
            throw new AssertionError("Urun detay elementinin content-desc attribute'u null!");
        }

        assertTrue(
                "Urun detay sayfasi yanlis urunu gosteriyor. Beklenen: " +
                        expectedProductNamePart + " | Gerçek: " + actualContentDesc,
                actualContentDesc.contains(expectedProductNamePart)
        );
    }

    // ===== YARDIMCI METHODLAR (Bu class'a izole, baska class'a bagimli degil) =====

    /** Verilen kordinatlardan kaydirma yapar */
    private void swipe(int startX, int startY, int endX, int endY) throws InvalidMidiDataException {
        org.openqa.selenium.interactions.PointerInput finger =
                new org.openqa.selenium.interactions.PointerInput(
                        org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger"
                );

        org.openqa.selenium.interactions.Sequence swipeSeq =
                new org.openqa.selenium.interactions.Sequence(finger, 0);

        swipeSeq.addAction(finger.createPointerMove(
                Duration.ofMillis(0),
                org.openqa.selenium.interactions.PointerInput.Origin.viewport(),
                startX, startY
        ));
        swipeSeq.addAction(finger.createPointerDown(
                org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()
        ));
        swipeSeq.addAction(finger.createPointerMove(
                Duration.ofMillis(1000),
                org.openqa.selenium.interactions.PointerInput.Origin.viewport(),
                endX, endY
        ));
        swipeSeq.addAction(finger.createPointerUp(
                org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()
        ));

        getAppiumDriver().perform(java.util.Arrays.asList(swipeSeq));
    }

    /** Saniye cinsinden bekleme */
    private void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
