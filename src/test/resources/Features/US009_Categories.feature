Feature: US_009 Kategoriler Basligi Altinda Tum Kategorilerin Gorunurlugu

  # User Story:
  # Bir kullanici olarak Kategoriler basligi altinda sitede bulunan
  # tum kategorileri gorebilmek istiyorum.
  #
  # Acceptance Criteria:
  #   AC1 - Ana sayfa navbarinda Category ikonu gorunur ve aktif olmali
  #   AC2 - Men, Women, Juniors basliklari gorunur ve aktif olmali
  #   AC3 - Her kategori sayfasinda filtreleme ikonu gorunur ve aktif olmali
  #
  # Priority: High
  # Author : Tural

  Background: Kullanici uygulamayi acar
    * Kullanici sürücü ayarlarini yapar

  @US009 @Categories
  Scenario: Kullanici giris yaptiktan sonra Category sayfasinda tum kategorilerin ve filtreleme ikonlarinin gorunur ve aktif oldugunu dogrular
    # Login
    Given Kullanici email "tural.team167@querycart.com" ve sifre "Query.0513" ile sisteme giris yapar

    # AC1 - Ana sayfa navbarinda Category ikonu
    Then  Kullanici bottom navbarda Category ikonunun gorunur ve aktif oldugunu dogrular

    # Category sayfasini ac
    When  Kullanici bottom navbardan Category ikonuna tiklar

    # AC2 - Men, Women, Juniors basliklari gorunur ve aktif
    Then  Kullanici Men, Women ve Juniors basliklarinin gorunur ve aktif oldugunu dogrular

    # AC3 - Men kategorisi: Filtre ikonu kontrolu
    When  Kullanici "Men" kategorisine tiklar
    Then  Kullanici acilan sayfada filtreleme ikonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici filtreleme ikonuna tiklar
    And   Kullanici geri tusu ile filtre panelinden cikar
    And   Kullanici geri tusu ile kategori ana sayfasina doner

    # AC3 - Women kategorisi: Filtre ikonu kontrolu
    When  Kullanici "Women" kategorisine tiklar
    Then  Kullanici acilan sayfada filtreleme ikonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici filtreleme ikonuna tiklar
    And   Kullanici geri tusu ile filtre panelinden cikar
    And   Kullanici geri tusu ile kategori ana sayfasina doner

    # AC3 - Juniors kategorisi: Filtre ikonu kontrolu
    When  Kullanici "Juniors" kategorisine tiklar
    Then  Kullanici acilan sayfada filtreleme ikonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici filtreleme ikonuna tiklar
    And   Kullanici geri tusu ile filtre panelinden cikar
    And   Kullanici geri tusu ile kategori ana sayfasina doner

    # Cleanup
    And   Kullanici surucuyu kapatir
