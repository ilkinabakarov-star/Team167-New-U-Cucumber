
  Feature: Dashboard üzerinden şifre değiştirme işlemi.


    @US020_ChangePasword
    Scenario: POZTIVE --> LoginTest
      * Kullanici test ortami olusturur
      * Kullanici "1661676667" ve "Query.2026!" degerleri ile giris yapar
      * History kullanicisi "Profile" yazan butona tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPaswordBox kutusuna "Query.2026!" degerini girer
      * History kullancisi newPasswordBox kutusuna "Query.2027!" degerini girer
      * History kullanicisi comfirmPaswordBox kutusuna "Query.2027!" degerini girer
      * History kullanicisi "Save Changes" butonuna tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPaswordBox kutusuna "Query.2027" degerini girer
      * History kullancisi newPasswordBox kutusuna "Query.2026!" degerini girer
      * History kullanicisi comfirmPaswordBox kutusuna "Query.2026!" degerini girer
      * History kullanicisi "Save Changes" butonuna tiklar



    @preConditionChangePassword
    Scenario: POZOTIVE --> Login Test
      1661676667, Query.2026!, hedef sifre Query.2027!
      * Kullanici test ortami olusturur
      * Kullanici uzerinde "Profile" yazan butona tiklar
      * Kullanici uzerinde "Sign In" yazan butona tiklar
      * Kullanici phoneBox kutusuna "1661676667" ile tanımlı telefon numarasini girer
      * Kullanici passwordBox kutusuna "Query.2026!" degerini girer
      * Kullanici "Sign In" yazan butona tiklar



    @preCondition5ChangePassword
    Scenario: POZTIVE --> LoginTest
      * Kullanici test ortami olusturur
      * Kullanici "1661676667" ve "Query.2026!" degerleri ile giris yapar
      * History kullanicisi "Profile" yazan butona tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPaswordBox kutusuna "Query.2026!" degerini girer
      * History kullancisi newPasswordBox kutusuna "Query.2027!" degerini girer
      * History kullanicisi comfirmPaswordBox kutusuna "Query.2027!" degerini girer
      * History kullanicisi "Save Changes" butonuna tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPaswordBox kutusuna "Query.2027" degerini girer
      * History kullancisi newPasswordBox kutusuna "Query.2026!" degerini girer
      * History kullanicisi comfirmPaswordBox kutusuna "Query.2026!" degerini girer
      * History kullanicisi "Save Changes" butonuna tiklar


    @preCondition2ChangePassword
    Scenario: POZTIVE --> LoginTest
      * Kullanici test ortami olusturur
      * Kullanici "1661676667" ve "Query.2026!" degerleri ile giris yapar
      * History kullanicisi "Profile" yazan butona tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPasswordBox kutusuna eski sifreyi girer
      * History kullancisi newPasswordBox kutusuna yeni sifreyi girer
      * History kullanicisi comfirmPasswordBox kutusuna yeni sifreyi girer
      * History kullanicisi "Save Changes" butonuna tiklar
      * History kullanicisi "Change Password" yazan butana tiklar
      * History kullanicisi oldPaswordBox kutusuna "Query.2027" degerini girer
      * History kullancisi newPasswordBox kutusuna "Query.2026" degerini girer
      * History kullanicisi comfirmPaswordBox kutusuna "Query.2026!" degerini girer
      * History kullanicisi "Save Changes" butonuna tiklar



    @preCondition3ChangePassword
    Scenario Outline: POZOTIVE --> Login Test
    1661676667, Query.2026!, hedef sifre Query.2027!
      * Kullanici test ortami olusturur
      * Kullanici uzerinde "Profile" yazan butona tiklar
      * Kullanici uzerinde "Sign In" yazan butona tiklar
      * Kullanici phoneBox kutusuna "<phoneNumber>" ile tanımlı telefon numarasini girer
      * Kullanici passwordBox kutusuna "<password>" degerini girer
      * Kullanici "Sign In" yazan butona tiklar
      Examples:
        | phoneNumber | password    |
        | 1661676667  | Query.2026!|


    @preCondition4ChangePassword
    Scenario Outline: POZTIVE --> LoginTest
      * Kullanici test ortami olusturur
      * Kullanici "<phoneNumber>" ve "<password>" degerleri ile giris yapar
      Examples:
        | phoneNumber | password    |
        | 1661676667  | Query.2026! |
