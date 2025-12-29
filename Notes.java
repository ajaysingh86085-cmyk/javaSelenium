package keyboardActions;

public class Notes {

}//Question: How to perform Keyboard Actions in Selenium?
//We can perform keyboard actions in selenium by 2 Ways:
// 1.keys Enum :
//              Keys is a enum which is present inside org.selenium.Keys.
//              In keys enum we are having static method i.e:
//	            Keyboard keys except alphabets like TAB,ENTER,ALT etc.
//	            We can uses this keys enum inside sendKeys() method only.
//	            We cannot deal with alphabets in keys enum.
// 2.Robot class :
//               Robot class is present inside java.awt package.
//                 1.keysPress(int keycode):
//                                          It is used to press the key.
//                 2.keyRelease(int keycode):
//                                            It is used to release the key.

//    Basic Selenium Topics:
//                        1. Introduction of Automation
//                        2. Introduction of Selenium
//                        3. Selenium Components.
//                        4. Selenium.WebDriver Architecture
//                        5. Selenium.WebDriverArchitecture With Respect to java
//                        6. WebDriver Methods.
//                        7. Basic HTML.
//                        8. Locators.
//                        9. TakesScreenshot
//                       10. Handling DropDown
//                       11. Mouse Actions.
//                       12. JavaScript Executor.
//                       13. Window Handling.
//                       14. Keyboard handling.
//                       15. WebElement Methods.
//                       16. Popup
//                       17. Iframes.