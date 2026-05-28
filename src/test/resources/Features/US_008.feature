

Feature: Kayıtlı bir kullanici olarak şifremi unuttugumda şifre değiştirme işlemi yapabilmek istiyorum


  Background: Pozitiv test
    * User makes driver adjustments.
  #@008V1
  @011V2
  Scenario: Forgot password test
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * User clicks tap coordinates 69, 1193 Remember me Checkbox.
    * User clicks the button with description "Forgot Password".
    * Verifies that the text "Forgot Password" is displayed on the screen.
    * Verifies that the text "Back to sign in" is displayed on the screen.
    * User clicks the button with description "Back to sign in".
    * Verifies that the text "Sign Up" is displayed on the screen.
    * User clicks the button with description "Sign Up".
    * Driver turns off.



    #@008V2
    @011V2
  Scenario: Negativ test
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * As a user muss be wrong "phone" phone and wrong "password" password Login.
    * Verifies that the text "Sign In" is displayed on the screen.
    * Driver turns off.


  #@008V3
  @011V22
  Scenario: Pozitiv test Manager
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * User clicks tap coordinates 835, 744.
    * As a user muss be "email" phone and "password" password Login..
    * User clicks tap coordinates 69, 1198 Remember me Checkbox.
    * User clicks the button with description "Profile".
    * Verifies that the username "Ilkin Abakorov" is displayed on the screen.
    * Driver turns off.


  #@008V4
  @011V2
  Scenario: Pozitiv test User
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * As a user muss be "phoneNumber" phone and "password" password Login.
    * User clicks tap coordinates 69, 1193 Remember me Checkbox.
    * User clicks the button with description "Profile".
    * Verifies that the username "İlkin" is displayed on the screen.
    * Driver turns off.











