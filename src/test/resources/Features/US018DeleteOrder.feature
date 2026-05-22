
@deleteOrder
  Feature: QueryCart kullanicsi siparis gecmisini inceler
@deleteOrder2
    Scenario: QueryCart kullanicisi olusturdugu siparisi iptal eder
      * History kullanicisi test ortamini olusturur
      * History kullanicisi "Profile" yazan butona tiklar
      * History kullanicisi "1671666766" ve "Query.2026!" degerleri ile giris yapar
      * History kullanicisi "Profile" yazan butona tiklar
      * History kullanicisi "Order History" yazan butona tiklar
      * History kullanicisi "[64,586][1376,1372]" bounds degerlerine sahip buttona tiklar
      * History kullanicisi ekrani "Cancel Order" yazili butona kaydirir ve tiklar
      * History kullanicisi OrderHistory sayfasina doner
      * History kullanicisi anaSayfaya doner alisVeris islemlerine devam eder

