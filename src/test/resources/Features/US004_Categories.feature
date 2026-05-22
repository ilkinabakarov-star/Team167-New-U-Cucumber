# language: tr
# US_004: Bir kullanici olarak anasayfada categories basligi altinda kategorileri
#         gorup istedigim kategoriden urun secebilmek istiyorum.
# Acceptance Criteria: Anasayfada Categories basligi altinda tum kategoriler gorunur olmali.

@US004
Özellik: Anasayfa Categories Bolumu Testi

  Arka plan: Kullanici uygulamayi acar
    * US004 - Kullanici sürücü ayarlarini yapar

  @US004 @smoke
  Senaryo: TC01 - Categories butonu tiklanir ve tum kategorilerin gorunur oldugu dogrulanir
    Diyelim ki US004 - Kullanici Categories butonuna tiklar
    O zaman US004 - Kullanici Categories basligi altindaki tum kategorilerin gorunur oldugunu dogrular
    Ve US004 - Kullanici surucuyu kapatir

  @US004 @regression
  Senaryo: TC02 - Categories sayfasindan urun secimi ve detay sayfasi dogrulamasi
    Diyelim ki US004 - Kullanici Categories butonuna tiklar
    O zaman US004 - Kullanici Categories basligi altindaki tum kategorilerin gorunur oldugunu dogrular
    Ve US004 - Kullanici "Toys" kategorisini secer
    O zaman US004 - Kullanici secilen kategoriye ait urunlerin listelendigini dogrular
    Ve US004 - Kullanici secilen kategoriden "45cm Anime POKEMON Pikachu Large Stuffed Dolls Soft Plush Animal Toy Gift" urununu secer
    O zaman US004 - Kullanici secilen urune ait detay sayfasinin goruntulendigini dogrular
    Ve US004 - Kullanici surucuyu kapatir
