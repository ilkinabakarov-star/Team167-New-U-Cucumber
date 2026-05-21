# language: tr
# US_001: Bir kullanici olarak site ana sayfasina erisim saglayabilmek istiyorum.
# Acceptance Criteria: App acildiginda ana sayfa erişilebilir olmalıdır.

@US001
Özellik: Ana Sayfa Erisim Testi

  Arka plan: Kullanici uygulamayi acar
    * Kullanici sürücü ayarlarini yapar

  @US001 @smoke
  Senaryo: TC01 - Uygulama acildiginda ana sayfaya erisim saglandigi dogrulanir
    O zaman Kullanici uygulama acildiginda ana sayfanin yuklendigini dogrular
    Ve Kullanici ana sayfada Profile alt navigasyon butonunun goruntulendigini dogrular
    Ve Kullanici ana sayfada Category alt navigasyon butonunun goruntulendigini dogrular
    Ve Kullanici surucuyu kapatir

  @US001 @regression
  Senaryo: TC02 - Ana sayfa alt navigasyon butonlarinin tiklanabilir oldugu dogrulanir
    O zaman Kullanici ana sayfada Profile alt navigasyon butonunun tiklanabilir oldugunu dogrular
    Ve Kullanici ana sayfada Category alt navigasyon butonunun tiklanabilir oldugunu dogrular
    Ve Kullanici surucuyu kapatir
