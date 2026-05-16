Feature: US_009 Kategoriler Basligi Altinda Tum Kategorilerin Gorunurlugu

  # User Story:
  # Bir kullanici olarak Kategoriler basligi altinda sitede bulunan
  # tum kategorileri gorebilmek istiyorum.
  #
  # Acceptance Criteria:
  #   AC1 - Ana sayfa navbarinda Category ikonu gorunur ve aktif olmali
  #   AC2 - Men, Women, Junior basliklari gorunur ve aktif olmali
  #   AC3 - Filtreleme ikonlari aktif olmalidir
  #
  # Priority: High
  # Author : Tural

  Background: Kullanici uygulamayi acar
    * Kullanici sürücü ayarlarini yapar

  @US009 @TC01 @AC1
  Scenario: TC01 - Ana sayfa navbarinda Category ikonunun gorunur ve aktif oldugu dogrulanir
    Then  Kullanici bottom navbarda "Category" ikonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici surucuyu kapatir

  @US009 @TC02 @AC2
  Scenario: TC02 - Category sayfasinda Men, Women, Juniors basliklarinin gorunur ve aktif oldugu dogrulanir
    Given Kullanici bottom navbardan "Category" ikonuna tiklar
    Then  Kullanici "Men" basliginin gorunur ve aktif oldugunu dogrular
    And   Kullanici "Women" basliginin gorunur ve aktif oldugunu dogrular
    And   Kullanici "Juniors" basliginin gorunur ve aktif oldugunu dogrular
    And   Kullanici surucuyu kapatir

  @US009 @TC03 @AC3
  Scenario: TC03 - Category sayfasinda filtreleme ikonlarinin gorunur ve aktif oldugu dogrulanir
    Given Kullanici bottom navbardan "Category" ikonuna tiklar
    Then  Kullanici filtreleme ikonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici surucuyu kapatir
