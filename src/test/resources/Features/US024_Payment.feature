Feature: US_024 Odeme Sayfasi ve Siparis Tamamlama

  # User Story:
  # Kayitli bir kullanici olarak kontrollerini sagladigim siparislerimin
  # odemesini gerceklestirebilecegim bir odeme sayfasi olmasini istiyorum.
  #
  # Acceptance Criteria:
  #   AC1 - Payment Information sayfasinda Select Payment Method menu basligi
  #         altinda odeme yontemi secilmeli
  #   AC2 - Stripe Method'da card bilgi formu doldurulup odeme yapilabilmeli
  #   AC3 - Confirm Order butonu gorunur ve aktif olmali
  #   AC4 - Siparisin tamamlandigi mesaji goruntulenmeli (sonradan eklenecek)
  #   AC5 - Siparis detaylari ve fatura goruntulenebilmeli (sonradan eklenecek)
  #   AC6 - Alisverise devam edilebilmeli (sonradan eklenecek)
  #
  # Priority: Highest
  # Author  : Tural

  Background: Kullanici uygulamayi acar
    * Kullanici sürücü ayarlarini yapar

  @US024 @Payment
  Scenario: Kullanici giris yaptiktan sonra urunu sepete ekler, adres ekler ve odeme adimlarini tamamlar
    # === LOGIN ===
    Given Kullanici US024 icin email "tural.team167@querycart.com" ve sifre "Query.0513" ile sisteme giris yapar

    # === URUN SECIMI VE SEPETE EKLEME ===
    When  Kullanici US024 icin Category sayfasindan Men kategorisinden "Adidas Ultraboost 21 Sneakers" urununu secer
    And   Kullanici White renk secimi yapar
    And   Kullanici sayfayi asagi kaydirip urunu sepete ekler
    And   Kullanici sepet ikonuna tiklayarak sepete gider

    # === CHECKOUT VE ADRES YONETIMI ===
    When  Kullanici Proceed to Checkout butonuna tiklar
    And   Kullanici Shipping Address kismindaki Edit butonuna tiklar
    And   Kullanici Add New Address butonuna tiklar

    # === ADRES FORMU DOLDURMA ===
    When  Kullanici adres formundaki Full Name alanina "Tural Seyidzade" yazar
    And   Kullanici adres formundaki Email alanina "tural.team167@querycart.com" yazar
    And   Kullanici telefon alan kodunu "+1" olarak secer
    And   Kullanici telefon numarasi alanina "5000000000" yazar
    And   Kullanici Country dropdown'undan "Denmark" secer
    And   Kullanici State dropdown'undan "Capital Region of Denmark" secer
    And   Kullanici City dropdown'undan "Copenhagen" secer
    And   Kullanici Zip Code alanina "12345" yazar
    And   Kullanici Street Address alanina "Radhuspladsen 1, 1550 Kobenhavn" yazar

    # === ADRES KAYDI VE SECIMI ===
    And   Kullanici geri donerek kayitli adresi secer

    # === ODEME ADIMLARI (AC1, AC3) ===
    And   Kullanici Save and Pay butonuna tiklar
    And   Kullanici odeme yontemi olarak Stripe secer
    Then  Kullanici Confirm Order butonunun gorunur ve aktif oldugunu dogrular
    And   Kullanici Confirm Order butonuna tiklar

    # === KART NUMARASI VE SONRASI - YAKINDA EKLENECEK ===
    # AC2 - Stripe kart formu doldurma
    # AC4 - Siparis tamamlandi mesaji
    # AC5 - Siparis detaylari
    # AC6 - Alisverise devam butonu

    And   Kullanici surucuyu kapatir
