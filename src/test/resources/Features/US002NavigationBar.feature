@NavigationBARTests
Feature: US002 - Bir kullanici olarak site ici islemlerini kolaylikla yapabilmek icin ana sayfa altbarında kolay linklerin bulunmasını istiyorum

  Background: Kullanici uygulamayi acar
    * Kullanici test ortamini olusturur
    Given Kullanıcı ana sayfada olduğunu doğrular eğer ana sayfada değilse ana sayfaya yönlendirir

  @US002_TC01_Visibility
  Scenario: Alt bardaki kolay linklerin görünürlük kontrolü
    Then Kullanici alt barda "Home" butonunun görünür olduğunu doğrular
    And Kullanici alt barda "Category" butonunun görünür olduğunu doğrular
    And Kullanici alt barda "Cart" butonunun görünür olduğunu doğrular
    And Kullanici alt barda "Wishlist" butonunun görünür olduğunu doğrular
    And Kullanici alt barda "Profile" butonunun görünür olduğunu doğrular

  @US002_TC02_Redirection
  Scenario Outline: Alt bardaki kolay linklerin ilgili sayfaya yönlendirme kontrolü
    When Kullanici alt bardaki "<buton>" butonuna tıklar
    Then Kullanici "<sayfa>" sayfasına yönlendirildiğini doğrular

    Examples:
      | buton    | sayfa    |
      | Home     | Home     |
      | Category | Category |
      | Cart     | Cart     |
      | Wishlist | Wishlist |
      | Profile  | Profile  |

    #    Yonlendirme kontrolu kayitli kullanicilar icin

  @US002_TC02_RegisteredRedirection
  Scenario: Alt bardaki kolay linklerin kayitli kullanicilar icin sirali yonlendirme kontrolu
    Given Kullanici alt bardaki "Profile" butonuna tıklar
    And Kullanici profile sayfasindaki Sign In butonuna tiklar
    And Kullanici sisteme e-posta ile giris yapar
    When Kayitli kullanici alt bardaki "Home" butonuna tıklar
    Then Kayitli kullanici "Home" sayfasına yönlendirildiğini doğrular
    When Kayitli kullanici alt bardaki "Category" butonuna tıklar
    Then Kayitli kullanici "Category" sayfasına yönlendirildiğini doğrular
    When Kayitli kullanici alt bardaki "Cart" butonuna tıklar
    Then Kayitli kullanici "Cart" sayfasına yönlendirildiğini doğrular
    When Kayitli kullanici alt bardaki "Wishlist" butonuna tıklar
    Then Kayitli kullanici "Wishlist" sayfasına yönlendirildiğini doğrular
    When Kayitli kullanici alt bardaki "Profile" butonuna tıklar
    Then Kayitli kullanici "Profile" sayfasına yönlendirildiğini doğrular

    And Kullanici cikis yapar

  @US002_TC03_SearchBox
  Scenario: Arama kutusunun görünürlük ve arama fonksiyonu kontrolü
    Then Kullanici üst barda arama kutusunun görünür olduğunu doğrular
    And Kullanıcı arama tuşuna tıklar
    Then Kullanıcı arama kutusunun görünür olduğunu doğrular
    When Kullanici arama kutusuna "shoes" ürün adı yazar ve aratır
    Then Arama sonuçlarının listelendiğini doğrular


