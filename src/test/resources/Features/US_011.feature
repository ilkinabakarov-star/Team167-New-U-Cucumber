

Feature: Kayıtlı bir kullanıcı olarak sitede favori listesi oluşturabilmek istiyorum


  Background: User opens the app
    * User makes driver adjustments.
  @011
  #@011V2
  Scenario: Pozitiv test Manager
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * User clicks tap coordinates 835, 744.
    * As a user muss be "email" phone and "password" password Login..
    * User clicks the button with description "Profile".
    * Verifies that the username "Ilkin Abakorov" is displayed on the screen.
    * User verifies the "Wishlist" button is viewable and clickable.



  @011V2
  Scenario: Secilen urunler wishlist /favorite butonundan wishlist listesine eklenebilmelidir.
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * User clicks tap coordinates 835, 744.
    * As a user muss be "email" phone and "password" password Login..
    * User clicks the button with itemName "Flower Print Foil T-shirt" and "0 (0  Reviews)" and "$65.00" added WishList.
    * User clicks the button with itemName "Floral Print Midi Dress" and "5.0 (1  Reviews)" and "$100.00" added WishList.
    * User swipe to screen coordinates 484, 2019, 515, 510.
    * User clicks the button with itemName "Quilted Puffer Jacket" and "0 (0  Reviews)" and "$120.00" added WishList.
    * User clicks the button with itemName "Adidas Ultraboost 21 Sneakers" and "0 (0  Reviews)" and "$180.00" added WishList.
    * User swipe to screen coordinates 484, 2019, 515, 510.
    * User clicks the button with itemName "Nike Air Force 1 Sneakers" and "0 (0  Reviews)" and "$120.00" added WishList.
    * User verifies the "Wishlist" button is viewable and clickable.
    * wishlist should contain products.
    * Toaster is displayed
    * Driver turns off



















