Feature: US_012 Urun Detay Sayfasinda Detayli Bilgilere Ulasma

  # User Story:
  # Bir kullanici olarak sayfada sectigim urun ile ilgili
  # detayli bilgilere ulasabilmek istiyorum.
  #
  # Acceptance Criteria:
  #   AC1 - Ana sayfadan secilen urun sayfasina gecilebilmeli
  #   AC2 - Urun sayfasina gecildiginde Details, Videos, Review, Shipping & Return
  #         basliklari gorunur ve aktif olmali
  #   AC3 - Details butonuna tiklandiginda Product Details basligi ve urune ait
  #         bilgiler goruntulenmeli
  #   AC4 - Videos butonuna tiklandiginda Product Videos basligi ve urune ait
  #         videolar goruntulenmeli
  #   AC5 - Review butonuna tiklandiginda Review basligi ve urune ait
  #         degerlendirmeler goruntulenmeli
  #   AC6 - Shipping & Return butonuna tiklandiginda kargo ve iade kosullari
  #         goruntulenmeli
  #
  # Priority: Medium
  # Author  : Tural

  Background: Kullanici uygulamayi acar
    * Kullanici sürücü ayarlarini yapar

  @US012 @ProductDetails
  Scenario: Urun detay sayfasindaki Details, Videos, Review ve Shipping & Return sekmelerinin calistigi dogrulanir
    # AC1 - Email login + urun sayfasina geciliyor
    Given Kullanici email "tural.team167@querycart.com" ve password "Query.0513" ile sisteme giris yapar
    When  Kullanici Category sayfasindan Men kategorisinden "Adidas Ultraboost 21 Sneakers" urununu secer
    Then  Kullanici urun detay sayfasinin acildigini dogrular

    # AC2 - Basliklarin gorunurlugu ve aktifligi
    Then  Kullanici urun sayfasinda Details, Videos, Review ve Shipping Return basliklarinin gorunur ve aktif oldugunu dogrular

    # AC3 - Details butonu
    When  Kullanici Details butonuna tiklar
    Then  Kullanici Details icerigi goruntulendigini dogrular

    # AC4 - Videos butonu
    When  Kullanici Videos butonuna tiklar
    Then  Kullanici Videos icerigi goruntulendigini dogrular

    # AC5 - Review butonu
    When  Kullanici Review butonuna tiklar
    Then  Kullanici Review icerigi goruntulendigini dogrular

    # AC6 - Shipping & Return butonu
    When  Kullanici Shipping Return butonuna tiklar
    Then  Kullanici Shipping Return icerigi goruntulendigini dogrular

    # Cleanup
    And   Kullanici surucuyu kapatir
