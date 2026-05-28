
Feature: Kayıtlı bir kullanici olarak şifremi unuttugumda şifre değiştirme işlemi yapabilmek istiyorum


  Background: User opens the app
    * User makes driver adjustments.
   @011V2
  Scenario: Forgot password test
    * User clicks the button with description "Profile".
    * User clicks the button with description "Sign In".
    * User clicks the button with description "Forgot Password".
    * Verifies that the text "Forgot Password" is displayed on the screen.
    * Verifies that the text "Back to sign in" is displayed on the screen.
    * User enters phone number "9988776656" into the phone number textbox.
    * User clicks the button with description "Get OTP".
    * User enters "Wise12345*" into both the New Password and Confirm Password textboxes.
    * User clicks the button with description "Submit".
    * User clicks the button with description "Profile".
    * Verifies that the username "İlkin" is displayed on the screen.
    * Driver turns off.
  #@006