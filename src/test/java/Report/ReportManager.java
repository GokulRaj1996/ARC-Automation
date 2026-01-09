package Report;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

import Helper.utils;
import Pages.Superapp.Android.TopBar;
import io.appium.java_client.AppiumBy;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.shaft.driver.SHAFT;

import Helper.ExcelReader;
import Tests.BaseTest;

public class ReportManager extends BaseTest {
    //    public static SHAFT.GUI.WebDriver driver;
    public static String ReportNamelocal;
    public static File file;
    public static FileWriter fileWriter;

    public ReportManager(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
        // TODO Auto-generated constructor stub
    }

    public static void clickContinue() throws Exception {

        final By continueButton = By.xpath("//android.widget.Button[@content-desc=\"Continue\"]");
        final By continueButton_IOS = AppiumBy.accessibilityId("Continue");
        for (int i = 0; i < 50; i++) {
            System.out.println("Current i Value - " + i);
            Thread.sleep(5000);
            Boolean elementStatus = null;
            if (device.equalsIgnoreCase("Android")) {
                try {
                    utils.waitForElementToPresent(driver, continueButton, 10);
                    elementStatus = driver.getDriver().findElement(continueButton).isDisplayed();
                    System.out.println(elementStatus);
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatus = false;
                }
                if (elementStatus) {
                    driver.element().click(continueButton);
                } else {
                    break;
                }
            } else {
                System.out.println("Entered into IOS Continue");
                try {
                    utils.waitForElementToPresent(driver, continueButton_IOS, 10);
                    elementStatus = driver.getDriver().findElement(continueButton_IOS).isDisplayed();
                    System.out.println(elementStatus);
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatus = false;
                }
                if (elementStatus) {
                    driver.element().click(continueButton_IOS);
                } else {
                    break;
                }

            }
        }
    }

    public static void clickOk() throws Exception {

        final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
        System.out.println("insideClickok");
        Boolean elementStatus = null;
        try {
            utils.waitForElementToPresent(driver, okBTN, 5);
            elementStatus = driver.getDriver().findElement(okBTN).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(okBTN);
        }
    }

    public static void navigatetoHome() throws Exception {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
            final By backBtn = By.id("com.alrajhicapital:id/app_bar_back_button");
            final By set_Env = By.id("com.alrajhicapital:id/login_environment_sit");
            final By reLogin = By.id("//android.widget.TextView[@text=\"Re-login\"]");
            Boolean elementStatusBack = null;
            Boolean elementStatusHome = null;
            Boolean elementStatusSITLogin = null;
            Boolean elementStatusReLogin = null;
//            new TouchAction((PerformsTouchActions) driver.getDriver())
//                    .tap(PointOption.point(535, 2074)).perform();
            utils.tapByLocation(driver, 535, 2074);
            driver.getDriver().navigate().back();
            for (int i = 0; i < 15; i++) {
                System.out.println("Current i Value - " + i);
                Thread.sleep(5000);
                try {
                    elementStatusHome = driver.getDriver().findElement(HomeBtn).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusHome = false;
                }
                try {
                    elementStatusBack = driver.getDriver().findElement(backBtn).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusBack = false;
                }

                try {
                    elementStatusSITLogin = driver.getDriver().findElement(set_Env).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusSITLogin = false;
                }
                if (elementStatusBack) {
                    driver.element().click(backBtn);
                    System.out.println("Clicked on Back");

                } else if (elementStatusSITLogin) {
//				driver.element().click(set_Env);
                    System.out.println("Back to Login");
                    break;
                } else if (elementStatusHome) {
                    driver.element().click(HomeBtn);
                    System.out.println("Clicked on Home");
                    break;
                } else {
                    driver.getDriver().navigate().back();
                    System.out.println("Clicked Navigate Back");
                }

            }

        } else if (BaseTest.device.equalsIgnoreCase("IOS")) {
            System.out.println("Inside-IOSnavigateHome");
            final By closeMark = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
            final By closeBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_lms_stepper_close_button");
            final By continueBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
            final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
            final By surveyCloseBtn = By.id("com.alrajhicapital:id/close_survey_button");
            final By backBtn = By.name("com.alrajhicapital:id/app_bar_back_button");
            final By HomeBtn = By.name("com.alrajhicapital:id/homepage_tab_0");
            final By reLoginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
            final By backBtnIB = By.name("com.alrajhicapital:id/a");
            final By usernameInput = By.id("com.alrajhicapital:id/login_username_input");
            final By switchToLogin = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
            final By okBtn = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
            final By cancelBtn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"cancel_button\"]");
            final By watchListCancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_options_sheet_cancel_button");
            // to be break when the login button for Login Testcases
            final By loginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");


            Boolean elementStatusBack = null;
            Boolean elementStatusHome = null;
            Boolean elementStatusNotnow = null;
            Boolean elementStatusBackIB = null;
            Boolean switchToLoginStatus = null;
            Boolean elementStatusrelogin = null;
            Boolean elementStatusCloseMark = null;
            Boolean elementCloseSurvey = null;
            Boolean elementOkBTN = null;
            Boolean elementStatusCloseBTN = null;
            Boolean elementStatusLoginBTN = null;
//            new TouchAction((PerformsTouchActions) driver.getDriver())
//                    .tap(PointOption.point(200, 850)).perform();
//            System.out.println("Clicked by coordinates to the screen bottom");
            for (int i = 0; i < 15; i++) {
                System.out.println("Current i Value - " + i);
                Thread.sleep(5000);
//                utils.tapOnElement(driver, cancelBtn);
//                utils.tapOnElement(driver, watchListCancelBtn);
                try {
                    elementCloseSurvey = driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
                } catch (Exception e) {
                    elementCloseSurvey = false;
                }
                if (elementCloseSurvey) {
                    driver.element().click(surveyCloseBtn);
                    System.out.println("Clicked on Close Survey");
                    continue;
                }
                try {
                    elementOkBTN = driver.getDriver().findElement(okBtn).isDisplayed();

                } catch (Exception e) {
                    elementOkBTN = false;
                }
                try {
                    elementStatusCloseBTN = driver.getDriver().findElement(closeBTN).isDisplayed();

                } catch (Exception e) {
                    elementStatusCloseBTN = false;
                }
                try {
                    elementStatusNotnow = driver.getDriver().findElement(NotNow).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusNotnow = false;
                }
                if (elementStatusNotnow) {
                    driver.element().click(NotNow);
                    System.out.println("Clicked on NotNow");
                    continue;
                }
                try {
                    elementStatusrelogin = driver.getDriver().findElement(reLoginBtn).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusrelogin = false;
                }

                try {
                    elementStatusBackIB = driver.getDriver().findElement(backBtnIB).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusBackIB = false;
                }

                try {
                    elementStatusHome = driver.getDriver().findElement(HomeBtn).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusHome = false;
                }
                try {
                    elementStatusCloseMark = driver.getDriver().findElement(closeMark).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusCloseMark = false;
                }
                try {
                    elementStatusBack = driver.getDriver().findElement(backBtn).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatusBack = false;
                }
                try {
                    // Switch to login button for login testcases
                    switchToLoginStatus = driver.getDriver().findElement(switchToLogin).isDisplayed();
                } catch (Exception e) {
                    // TODO: handle exception
                    switchToLoginStatus = false;
                }

                try {
                    elementStatusLoginBTN = driver.getDriver().findElement(loginBtn).isDisplayed();
                } catch (Exception e) {
                    elementStatusLoginBTN = false;
                }
                if (elementStatusrelogin) {
                    break;
                }
                if (elementStatusCloseBTN) {
                    // Murabaha close btn
                    driver.element().click(closeBTN);
                    System.out.println("Clicked on x Btn");
                    Boolean continueStatus = null;

                    try {
                        // continue btn after close murabha btn
                        continueStatus = driver.getDriver().findElement(continueBTN).isDisplayed();
                    } catch (Exception e) {
                        continueStatus = false;
                    }

                    if (continueStatus) {
                        driver.element().click(continueBTN);
                        System.out.println("Clicked on x Btn");
                    }

                } else if (elementStatusBackIB) {
                    driver.element().click(backBtnIB);
                    System.out.println("Clicked on BackIB");
                } else if (elementStatusBack) {
                    driver.element().click(backBtn);
                    System.out.println("Clicked on Back");
                } else if (elementCloseSurvey) {
                    driver.element().click(surveyCloseBtn);
                    System.out.println("Clicked on Close Survey");
                } else if (elementOkBTN) {
                    driver.element().click(okBtn);
                    System.out.println("Clicked on ok button");
                } else if (elementStatusHome) {
                    driver.element().click(HomeBtn);
                    System.out.println("Clicked on Home");
                    break;
                } else if (switchToLoginStatus) {
                    driver.element().click(switchToLogin);
                    System.out.println("Clicked on Switch To Login");
                    break;
                } else if (elementStatusCloseMark) {
                    driver.element().click(closeMark);
                    System.out.println("Clicked on Close Mark");
                    break;
                } else if (elementStatusLoginBTN) {
                    System.out.println("Login button is Exist");
                    break;
                }
//                else {
//                    new TouchAction((PerformsTouchActions) driver.getDriver())
//                            .tap(PointOption.point(200, 850)).perform();
//                    System.out.println("Clicked by coordinates to the screen bottom "+i);
//                }

            }
        }
    }

    public static void newNavigateToHome() throws Exception {
        Instant start = Instant.now();
        System.out.println("Inside navigate home");
        final By HomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
        final By HomeBtn_android = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
        final By backBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
        final By backBtn_android = AppiumBy.id("com.alrajhicapital:id/app_bar_back_button");
        final By switchToLogin = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
        final By switchToLogin_android = AppiumBy.id("com.alrajhicapital:id/mpin_login_switch_user");
        final By closeMark = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
        final By closeMark_android = AppiumBy.id("com.alrajhicapital:id/app_bar_right_icon_0");
        final By closeLmsKycBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_lms_stepper_close_button");
        final By closeLmsKycBTN_android = AppiumBy.id("com.alrajhicapital:id/kyc_lms_stepper_close_button");
        final By continueLmsKycBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
        final By continueLmsKycBTN_android = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
        final By surveyCloseBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/close_survey_button");
        final By surveyCloseBtn_android = By.id("com.alrajhicapital:id/close_survey_button");
        final By notNowBtn = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
        final By reLoginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
        final By reLoginBtn_android = AppiumBy.id("com.alrajhicapital:id/feedback_secondary_button_one");
        final By loginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");
        final By loginBtn_android = AppiumBy.id("com.alrajhicapital:id/login_login_button");
        final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
        final By okBtn_android = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
        final By backBtnIB = By.name("com.alrajhicapital:id/a");
        final By cancelBtn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"cancel_button\"]");
        final By watchListCancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_options_sheet_cancel_button");
        final By usernameInput = By.id("com.alrajhicapital:id/login_username_input");
        final By XBtn = AppiumBy.id("com.alrajhicapital:id/kyc_lms_stepper_close_button");
        final By yesExitBtn = AppiumBy.id("com.alrajhicapital:id/yes");
        final By allProducts = By.id("com.alrajhicapital:id/selected_product_0");
        final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");
        // to be break when the login button fot Login Testcases
        boolean locatorFound = false;
        Boolean backBtnStatus = null;
        Boolean homeBtnStatus = null;
        Boolean closeSurveyStatus = null;
        Boolean closeLMSBtnStatus = null;
        Boolean switchToLoginStatus = null;
        Boolean closeBtnStatus = null;
        Boolean notNowStatus = null;
        Boolean loginBtnStatus = null;
        Boolean reloginBtnStatus = null;
        Boolean okBtnStatus = null;
        Boolean elementStatusBackIB = null;
        Boolean XBtnStatus = null;
        Boolean continueLmsKycBTNStatus = null;
        Boolean yesExitBtnStatus = null;
        Boolean productTypeDropDown_Default = null;
        for (int i = 0; i < 8; i++) {
            System.out.println("Current i Value - " + i);
            Thread.sleep(5000);
            if (device.equalsIgnoreCase("Android")) {
                for (int b = 0; b < 8; b++) {
                    try {
                        XBtnStatus = driver.getDriver().findElement(XBtn).isDisplayed();
                    } catch (Exception e) {
                        XBtnStatus = false;
                    }
                    if (XBtnStatus) {
                        driver.element().click(XBtn);
                        try {
                            yesExitBtnStatus = driver.getDriver().findElement(yesExitBtn).isDisplayed();
                        } catch (Exception e) {
                            yesExitBtnStatus = false;
                        }
                        if (yesExitBtnStatus) {
                            driver.element().click(yesExitBtn);
                        }
                    }
                    try {
                        homeBtnStatus = driver.getDriver().findElement(HomeBtn_android).isDisplayed();
                    } catch (Exception e) {
                        homeBtnStatus = false;
                    }
                    try {
                        loginBtnStatus = driver.getDriver().findElement(loginBtn_android).isDisplayed();
                    } catch (Exception e) {
                        loginBtnStatus = false;
                    }
                    if (homeBtnStatus) {
                        System.out.println("Landing On Home");
                        break;
                    } else if (loginBtnStatus) {
                        System.out.println("Landing On Login");
                        break;
                    } else {
                        driver.getDriver().navigate().back();
                        System.out.println("Clicked Navigate Back");
                    }
                }
                System.out.println("Entered into verify and Select All Products");
                new TopBar(driver).checkDDLDefaultValue();
                break;

               /* driver.touch().tap(productDropDown);
                driver.touch().tap(allProducts);
                System.out.println("Selected All Products");
                break;*/
            }
           try {
                // check if on home -> break the loop
                try {
                    if (BaseTest.device.equalsIgnoreCase("iOS")) {
                        if (utils.waitForElementToPresentBoolean(driver, HomeBtn, 1)) {
                            driver.touch().tap(HomeBtn);
                            System.out.println("on Home");
                            break;
                        }
//                        homeBtnStatus = driver.getDriver().findElement(HomeBtn).isDisplayed();
                    }
//                        homeBtnStatus = driver.getDriver().findElement(HomeBtn_android).isDisplayed();

                } catch (Exception e) {
                    homeBtnStatus = false;
                }
//                if (homeBtnStatus) {
//                    driver.touch().tap(HomeBtn);
//                    System.out.println("on Home");
//                    break;
//                }
                // find and click on close survey twice
                try {
                    if (utils.waitForElementToPresentBoolean(driver, surveyCloseBtn, 1)) {
                        driver.touch().tap(surveyCloseBtn);
                        utils.tapOnElement(driver, surveyCloseBtn, 1);
                        System.out.println("Clicked on survey close");
                    }
//                    closeSurveyStatus = driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
                } catch (Exception e) {
                    closeSurveyStatus = false;
                }
//                if (closeSurveyStatus) {
//                    driver.touch().tap(surveyCloseBtn)
//                            .tap(surveyCloseBtn);
//                    System.out.println("Clicked on survey close");
//                    locatorFound = true;
//                }
                // find and click on not now
                if (utils.waitForElementToPresentBoolean(driver, notNowBtn, 1)) {
                    utils.tapOnElement(driver, notNowBtn, 1);
                    System.out.println("Clicked on not now btn");
                }
//                if (device.equalsIgnoreCase("IOS")) {
//                    try {
//                        notNowStatus = driver.getDriver().findElement(notNowBtn).isDisplayed();
//                    } catch (Exception e) {
//                        notNowStatus = false;
//                    }
//                    if (notNowStatus) {
//                        driver.touch().tap(notNowBtn);
//                        System.out.println("Clicked on not now btn");
//                        locatorFound = true;
//                    }
//                }
                // find and click on back button
                if (utils.waitForElementToPresentBoolean(driver, backBtn, 1)) {
                    utils.tapOnElement(driver, backBtn, 1);
                    System.out.println("click on back button");
                    continue;
                }
//                try {
//                    backBtnStatus = driver.getDriver().findElement(backBtn).isDisplayed();
//                } catch (Exception e) {
//                    backBtnStatus = false;
//                }
//                if (backBtnStatus) {
//                    driver.touch().tap(backBtn);
//                    System.out.println("click on back button");
//                    continue;
//                }
                // find and click on close lms form
//                try {
//                    closeLMSBtnStatus = driver.getDriver().findElement(closeLmsKycBTN).isDisplayed();
//                } catch (Exception e) {
//                    closeLMSBtnStatus = false;
//                }
//                if (closeLMSBtnStatus) {
//                    driver.touch().tap(closeLmsKycBTN);
//                    try {
//                        continueLmsKycBTNStatus = driver.getDriver().findElement(continueLmsKycBTN).isDisplayed();
//                    } catch (Exception e) {
//                        continueLmsKycBTNStatus = false;
//                    }
//                    if (continueLmsKycBTNStatus) {
//                        driver.touch().tap(continueLmsKycBTN);
//                        System.out.println("close LMS form");
//                        break;
//                    }
//                    locatorFound = true;
//                }
                // find and click on global close btn
                // need investigation where to find this button
//                try {
//                    closeBtnStatus = driver.getDriver().findElement(closeMark).isDisplayed();
//                } catch (Exception e) {
//                    closeBtnStatus = false;
//                }
//                if (closeBtnStatus) {
//                    driver.touch().tap(closeMark);
//                    System.out.println("close mark");
//                    break;
//                }
                // find and click on switch to login button on login screen
//                try {
//                    switchToLoginStatus = driver.getDriver().findElement(switchToLogin).isDisplayed();
//                } catch (Exception e) {
//                    switchToLoginStatus = false;
//                }
//                if (switchToLoginStatus) {
//                    driver.touch().tap(switchToLogin);
//                    System.out.println("switch to login");
//                    break;
//                }
                // find and break on re login button
//                try {
//                    reloginBtnStatus = driver.getDriver().findElement(reLoginBtn).isDisplayed();
//                } catch (Exception e) {
//                    reloginBtnStatus = false;
//                }
//                if (reloginBtnStatus) {
//                    driver.touch().tap(reLoginBtn);
//                    System.out.println("relogin button");
//                    break;
//                }
                // find and break on login button
//                try {
//                    loginBtnStatus = driver.getDriver().findElement(loginBtn).isDisplayed();
//                } catch (Exception e) {
//                    loginBtnStatus = false;
//                }
//                if (loginBtnStatus) {
//                    System.out.println("login button");
//                    break;
//                }
                // find and click on ok/re-enter button
                if (utils.waitForElementToPresentBoolean(driver, okBtn, 1)) {
                    utils.tapOnElement(driver, okBtn, 1);
                    System.out.println("ok button");

                }
//                try {
//                    okBtnStatus = driver.getDriver().findElement(okBtn).isDisplayed();
//                } catch (Exception e) {
//                    okBtnStatus = false;
//                }
//                if (okBtnStatus) {
//                    driver.touch().tap(okBtn);
//                    System.out.println("ok button");
//                    continue;
//                }
//                if (!locatorFound) {
//                    break;
//                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("failed to navigate home");
            }

        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public static void clickGotit() throws InterruptedException {
        final By gotitBTN = By.id("com.alrajhicapital:id/Got_it");
        final By gotitBTNIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
        if (device.equalsIgnoreCase("IOS")) {
            utils.tapOnElement(driver, gotitBTNIOS, 5);
        } else {
            utils.tapOnElement(driver, gotitBTN, 5);
        }

    }

    public static void clickOnRemindmeLater() {
        final By expiredIdSkip = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_second_button_column");
        Boolean locatorStatus = null;
        try {
            utils.waitForElementToPresent(driver, expiredIdSkip, 5);
            locatorStatus = driver.getDriver().findElement(expiredIdSkip).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            locatorStatus = false;
        }
        if (locatorStatus) {
            driver.element().click(expiredIdSkip);
        }
    }


    public static void clearInput(By locator) {
        final By selectAll = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Select All\"]");
        Boolean elementStatus = null;
        driver.element().doubleClick(locator);
        try {
            elementStatus = driver.getDriver().findElement(selectAll).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(selectAll);
        }
    }

    public static void clickSkip() {
        // final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");
        final By skipButton = By.id("com.alrajhicapital:id/sheet_skip_button_2");
        final By skipButton1 = By.id("com.alrajhicapital:id/sheet_skip_button_1");
        final By skipButton2_android = AppiumBy.id("com.alrajhicapital:id/skip");
        final By skipButton2 = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
        final By skipButtonIOS2 = AppiumBy.accessibilityId("com.alrajhicapital:id/sheet_skip_button_2");
        final By skipButtonIOS1 = AppiumBy.accessibilityId("com.alrajhicapital:id/sheet_skip_button_1");
        final By cancelBtn_IOS = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_cancel");
        final By cancelBtn_Android = AppiumBy.id("com.alrajhicapital:id/btn_cancel");

        if (device.equalsIgnoreCase("IOS")) {
            try {
                utils.tapOnElement(driver,cancelBtn_IOS,5);
                utils.tapOnElement(driver, skipButtonIOS1, 10);
                utils.tapOnElement(driver, skipButton2, 2);
                utils.tapOnElement(driver, skipButtonIOS2, 2);
            } catch (Exception e) {
                System.out.println("skip buttons not found");
            }
        } else {
            try {
                utils.tapOnElement(driver,cancelBtn_Android,5);
                utils.tapOnElement(driver, skipButton1, 10);
                utils.tapOnElement(driver, skipButton, 1);
                utils.tapOnElement(driver, skipButton2_android, 1);
            } catch (Exception e) {
                System.out.println("skip buttons not found");
            }
        }


    }

    public static void CreateResultFile(String rptName, String scriptname) throws Exception {
        // TODO Auto-generated method stub
        //public String ClassNameINt=this.getClass().getName();
        Instant start = Instant.now();
        try {
            reportName = rptName;
            executionStatus = "None";
            slNo = 0;
            iPassCount = 0;
            iFailCount = 0;
            iSkipCount = 0;
            if (System.getProperty("os.name").contains("Windows")) {
                ReportNamelocal = (".\\" + rptName + ".html");
            } else {
                ReportNamelocal = ("./" + rptName + ".html");

            }
            if (!scriptname.contains("Login")) {
                BaseTest.writeDatainExcel(scriptname, "Fail", ReportNamelocal);
                System.out.println("Scriptname: " + scriptname);
            }

            if (System.getProperty("os.name").contains("Windows")) {
                fileWriter = new FileWriter(System.getProperty("user.dir") + "\\AutomationReports\\" + rptName + ".html");
            } else {
                fileWriter = new FileWriter(System.getProperty("user.dir") + "/AutomationReports/" + rptName + ".html");

            }
            PrintWriter printWriter = new PrintWriter(fileWriter);
            printWriter.print("<html><head><title>Test Script Execution Report</title></head>");
            printWriter.print("<body><table border='1' width='100%' bordercolorlight='#001d64' cellspacing='0' cellpadding='0' bordercolordark='#001d64' bordercolor='#001d64' height='88'>");
            if (System.getProperty("os.name").contains("Windows")) {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'><img src=.\\Logo\\ARCap.png align='Left' height='60' width='80'><img src=.\\Logo\\ejada.png align='Right' height='60' width='80'>AlRajhi Capital Automation Test Script Execution Report</font></b></td></tr>");
            } else {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'><img src=./Logo/ARCap.png align='Left' height='60' width='80'><img src=./Logo/ejada.png align='Right' height='60' width='80'>AlRajhi Capital Automation Test Script Execution Report</font></b></td></tr>");
            }
            //'printWriter.print("<p align='center'><b><font face='Verdana' size='5' color='#FFFFFF' ><img src='Logo\AlRajhi.png' align='Left' height='60' width='80'><img src='Logo\LTI.png' align='Right' height='60' width='80'>DigiCore Phase2 Automation Test Script Execution Report</font></b></td></tr>");
            printWriter.print("<tr><td width='16%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Script Path</font></b></td>");
            printWriter.print("<td width='84%' height='25' colspan='3'><p style='margin-left: 5'><font face='Verdana' size='2'>");
            printWriter.print(System.getProperty("user.dir") + "</font></td></tr>");
            printWriter.print("<tr><td width='16%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Case Name</font></b></td>");
            printWriter.print("<td width='84%' height='25' colspan='3'><font face='Verdana' size='2'>&nbsp;" + scriptname + "</font></td></tr>	");
            printWriter.print("<tr><td width='16%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>APP Name</font></b></td>");
            printWriter.print("<td width='84%' height='25' colspan='3'><font face='Verdana' size='2'>&nbsp;" + "AlRajhi Capital Super App" + "</font></td></tr>	");
            printWriter.print("</table>");
            printWriter.print("<p style='margin-left: 5'>&nbsp; </p>");
            printWriter.print("<table border='1' width='100%' bordercolordark='#001d64' cellspacing='0' cellpadding='0' bordercolorlight='#001d64' bordercolor='#001d64' height='91'>");
            printWriter.print("<tr><td width='5%' align='center' bgcolor='#001d64' height='35'><b>");
            printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>S. No.</font></b></td>");
            printWriter.print("<td width='45%' align='center' bgcolor='#001d64' height='35'><b>");
            //''printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Step Description</font></b></td>");
            printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Test Step Description/Expected Result</font></b></td>");
            printWriter.print("<td width='40%' align='center' bgcolor='#001d64' height='35'><b>");
            //''printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Details</font></b></td>");
            printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Test Step Actual Result</font></b></td>");
            printWriter.print("<td width='10%' bgcolor='#001d64' height='35' align='center'><b>");
            //'printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Status</font></b></td></tr>");
            printWriter.print("<font face='Verdana' size='2' color='#FFFFFF'>Test Step Status</font></b></td></tr>");
            printWriter.close();


        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public static void LogResult(String sStatus, String sTestStep, String sDescription) {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                file = new File(System.getProperty("user.dir") + "\\AutomationReports\\" + reportName + ".html");
            } else {
                file = new File(System.getProperty("user.dir") + "/AutomationReports/" + reportName + ".html");
            }
            FileWriter filewriter = new FileWriter(file, true);
            BufferedWriter bufferwriter = new BufferedWriter(filewriter);
            PrintWriter printwriter = new PrintWriter(bufferwriter);

            if (sStatus == "micGeneral") {
                printwriter.print("<tr><td width='12%' height='25' align='left' colspan='3'><p style='margin-left: 5'><b><font face='Verdana' size='2' color='#000099'> " + sTestStep + " " + sDescription + "</font></b></td></tr>");
                System.exit(0);
            }
            slNo = slNo + 1;
            printwriter.print("<tr><td width='5%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + slNo + "</font></td>");
            printwriter.print("<td width='45%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + sTestStep + "</font></td>");
            printwriter.print("<td width='40%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>");
            //  Replace newline in sDescription to <br>
            String[] arrDesc = sDescription.split("\n");
            for (String desc : arrDesc) {
                printwriter.print(desc + "<br>");
            }
            printwriter.print("</font></td>");
            //screenshotStatus="true";
            if (sStatus == "micPass") {
                if (Objects.equals(screenshotStatus, "true")) {
                    String sImgRelativePath = BaseTest.captureScreenShotMobAndriod(driver, "TestScreenshot");
                    sImgRelativePath = sImgRelativePath.replace("/AutomationReports", "");
                    //System.out.println(sImgRelativePath);
                    printwriter.print("<td width='10%' height='25' align='center'><p style='margin-left: 5'><font face='Verdana' size='2' color='#FFFFFF'><a href='" + sImgRelativePath + "' style='color: green'>PASS </a></font></td></tr>");
                } else {
                    printwriter.print("<td width='10%' height='25' align='center'><p style='margin-left: 5'><b><font face='Verdana' size='2' color='#05A251'> PASS </font></b></td></tr>");
                }
                iPassCount = iPassCount + 1;
            } else if (sStatus == "micFail") {
                //if (screenshotStatus=="true") {
                String sImgRelativePath = BaseTest.captureScreenShotMobAndriod(driver, "TestScreenshot");
                sImgRelativePath = sImgRelativePath.replace("/AutomationReports", "");
                //System.out.println(sImgRelativePath);
                printwriter.print("<td width='10' height='25' align='center'><p style='margin-left: 5'><font face='Verdana' size='2' color='#FF0000'><a href='" + sImgRelativePath + "' style='color: red'>FAIL </a></font></td></tr>");
//				}else {
//					printwriter.print("<td width='10%' height='25' align='center'><p style='margin-left: 5'><font face='Verdana' size='2' color='#FF0000'>FAIL</font></td></tr>");
//				}
                iFailCount = iFailCount + 1;
            }
            printwriter.close();
            bufferwriter.close();
            filewriter.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static void TestCaseExecutiveSummary() {
        Instant start = Instant.now();
        String FullPath;
        try {
            executionSummary = "Created";
            Calendar calender = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-YY HH:mm:ss");
            //String FullPath = System.getProperty("user.dir") + "/Execution_Summary/Execution_Summary_Report.xlsx";
            file = new File(htmlFolderPath + reportName + ".html");
            System.out.println("excelFilePath: " + excelFilePath);
            System.out.println("RuntimeReportFileName: " + RuntimeReportFileName);
            FullPath = excelFolderPath + RuntimeReportFileName + ".xlsx";

            FileWriter filewriter = new FileWriter(file, true);
            BufferedWriter bufferwriter = new BufferedWriter(filewriter);
            PrintWriter printwriter = new PrintWriter(bufferwriter);
            printwriter.print("</table>");
            printwriter.print("<p>&nbsp;</p>");
            printwriter.print("<table border='1' width='52%' bordercolorlight='#001d64' cellspacing='0' cellpadding='0' bordercolordark='#001d64' bordercolor='#001d64' height='88'>");
            printwriter.print("<tr><td width='53%' colspan='2' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='4' color='#FFFFFF'>");
            printwriter.print("Test Script Execution Summary</font></b></td></tr>");
            printwriter.print("<tr><td width='17%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2' color='#05A251'>");
            printwriter.print("Total Test Step Passed</font></b></td>");
            printwriter.print("<td width='36%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'color='#05A251'>&nbsp;" + iPassCount + "</font></td></tr>");
            printwriter.print("<tr> <td width='17%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2' color='#FF0000'>");
            printwriter.print("Total Test Step Failed &amp; Blocked</font></b></td>");
            printwriter.print("<td width='36%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'color='#FF0000'>&nbsp;" + iFailCount + "</font></td></tr>");
            printwriter.print("<tr><td width='17%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>");
            printwriter.print("Start Time</font></b></td>");
            printwriter.print("<td width='36%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + iStartTime + "</font></td></tr>");
            printwriter.print("<tr> <td width='17%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>End Time</font></b></td>");
            printwriter.print("<td width='36%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + formater.format(calender.getTime()) + "</font></td></tr></table>");
            if (iFailCount > 0) {
                executionStatus = "None";
            }
            iPassCount = 0;
            iFailCount = 0;
            iSkipCount = 0;
            System.out.println(reportName);
            if (!reportName.contains("superWebLogin") || !reportName.contains("superAppLogin")) {
                System.out.println("Inside Execution Summary");
//                if(iPassCount == 0 && iFailCount ==0){
//                    executionStatus = "Skip";
//                }
                BaseTest.updateResult(executionStatus);
                System.out.println(executionStatus);
                TCCount = TCCount + 1;
            }
            if (slNo <= 1) {
                ExcelReader.deleteRow(FullPath, "Summary_Report", "Test_Script_Name", "reportName");
            }

            printwriter.close();
            bufferwriter.close();
            filewriter.close();

        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public static void ConsolidatedSummary() throws Exception {
        Instant start = Instant.now();
        //public String ClassNameINt=this.getClass().getName();
        try {
            executionStatus = "None";
            slNo = 1;
            int intTCExecuted = 0;
            int intTCPassCount = 0;
            int intTCFailCount = 0;
            int intTCSkipCount = 0;
            Cell cell2Update;
            String fileName;
            Calendar calander = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-YY HH:mm:ss");
            fileWriter = new FileWriter(htmlFolderPath + "ConsolidatedSuiteSummary.html");
            fileName = htmlFolderPath + "ConsolidatedSuiteSummary.html";

            PrintWriter printWriter = new PrintWriter(fileWriter);
            String strLV_Pre_St;

            printWriter.print("<html><head><title>Test Suite Summary Report</title></head>");
            printWriter.print("<body><div align='right'><center>");
            printWriter.print("<table border='0' cellpadding='0' cellspacing='0'  bordercolor='#001d64' width='100%' height='80'><tr><td width='70%'>");
            printWriter.print("<table border='1' cellpadding='0' cellspacing='0'  bordercolor='#001d64' width='100%' height='60'>");
            if (System.getProperty("os.name").contains("Windows")) {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'>AlRajhi Capital Automation Test Suite Execution Summary Report</font></b></td></tr>");
            } else {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'>AlRajhi Capital Automation Test Suite Execution Summary Report</font></b></td></tr>");
            }
            printWriter.print("</table></center></div>");
            printWriter.print("<table border='1' cellpadding='0' cellspacing='0' bordercolor='#001d64' width='100%' height='89'>");
            printWriter.print("<td width='7%' height='25' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>S. No.</font></b></td>");
            printWriter.print("<td width='20%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Application Name</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Pass Count</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Fail Count</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Skip Count</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Pass %</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Fail %</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Skip %</font></b></td></tr>");

            System.out.println("listOfExcelFiles size: " + listOfExcelFiles.size());
            for (String filePath : listOfExcelFiles) {
                intTCExecuted = 0;
                intTCPassCount = 0;
                intTCFailCount = 0;
                intTCSkipCount = 0;
                System.out.println("filePath: " + filePath);
                excelFilePath = filePath;
                FileInputStream inputStream = new FileInputStream(excelFilePath);
                Workbook workbook = WorkbookFactory.create(inputStream);
                Sheet sheet = workbook.getSheet("Summary_Report");
                int rowCount = sheet.getLastRowNum();
                String sRptFileName;
                if (System.getProperty("os.name").contains("Windows")) {
                    sRptFileName = filePath.substring(filePath.lastIndexOf("\\") + 1, filePath.length() - 5);
                } else {
                    sRptFileName = filePath.substring(filePath.lastIndexOf("/") + 1, filePath.length() - 5);
                }
                System.out.println(rowCount);
                TCCount = rowCount;
                intTCExecuted = TCCount;
                for (int i = 1; i <= TCCount; i++) {
                    cell2Update = sheet.getRow(i).getCell(1);
                    strLV_Pre_St = cell2Update.getStringCellValue();
                    System.out.println("InsideSummary");
                    if (strLV_Pre_St.equalsIgnoreCase("Pass")) {
                        intTCPassCount = intTCPassCount + 1;
                        System.out.println("Pass");
                    } else if (strLV_Pre_St.equalsIgnoreCase("Fail")) {
                        intTCFailCount = intTCFailCount + 1;
                        System.out.println("Fail");
                    } else if (strLV_Pre_St.equalsIgnoreCase("Skip")) {
                        intTCSkipCount = intTCSkipCount + 1;
                        System.out.println("Skip");
                    }

                }
                if (rowCount > 0) {
                    int Total = intTCPassCount + intTCFailCount + intTCSkipCount;
                    BigDecimal bigDecimal = new BigDecimal(Float.toString(((float) intTCPassCount / Total) * 100));
                    bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_EVEN);  // Round to 2 decimal places
                    String PassRate = bigDecimal + "%";
                    bigDecimal = new BigDecimal(Float.toString(((float) intTCFailCount / Total) * 100));
                    bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_EVEN);
                    String FailRate = bigDecimal + "%";
                    bigDecimal = new BigDecimal(Float.toString(((float) intTCSkipCount / Total) * 100));
                    bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_EVEN);
                    String SkipRate = bigDecimal + "%";
                    printWriter.print("<td width='7%' height='25'><p style='margin-center: 5' align='center'><font face='Verdana' size='2'>" + slNo + "</font></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + sRptFileName + "</a></font></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#2C7865'><font color='#2C7865'>&nbsp;" + intTCPassCount + "</font></font></b></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#E72929'><font color='#E72929'>&nbsp;" + intTCFailCount + "</font></font></b></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#FFA500'><font color='#FFA500'>&nbsp;" + intTCSkipCount + "</font></font></b></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#2C7865'><font color='#2C7865'>&nbsp;" + PassRate + "</font></font></b></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#E72929'><font color='#E72929'>&nbsp;" + FailRate + "</font></font></b></td>");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#FFA500'><font color='#FFA500'>&nbsp;" + SkipRate + "</font></font></b></td></tr>");
                    slNo = slNo + 1;
                }

            }
            printWriter.print("</table></body></html>");
            printWriter.close();
            StringBuilder content = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append(System.lineSeparator());  // Append each line with a newline
                }
            } catch (IOException e) {
                e.printStackTrace();  // Handle any errors during reading
            }
            mailBody = content.toString(); // Convert StringBuilder to String
            System.out.println(mailBody);


            System.out.println("File Generated");
        } catch (IOException e) {
            // TODO Auto-generated catch block
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }


    public static void ExecutionSuiteSummary() throws Exception {
        Instant start = Instant.now();
        //public String ClassNameINt=this.getClass().getName();
        try {

            executionStatus = "None";
            slNo = 0;
            int intTCExecuted = 0;
            int intTCPassCount = 0;
            int intTCFailCount = 0;
            int intTCSkipCount = 0;
            int iRowNum = 2;
            Cell cell2Update;
            TCCount = 9;
            //String ReportNamelocal=(System.getProperty("user.dir") + "\\AutomationReports\\"+rptName+".html");
            Calendar calander = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-YY HH:mm:ss");
            if (RuntimeReportFileName.equalsIgnoreCase("Execution_Summary_Report")) {
                htmlFileName = htmlFolderPath + "TestExecutionSuiteSummary.html";
                fileWriter = new FileWriter(htmlFileName);

            } else {
                htmlFileName = htmlFolderPath + "TestExecutionSuiteSummary" + RuntimeReportFileName + ".html";
                fileWriter = new FileWriter(htmlFileName);
            }
            try (FileWriter writer = new FileWriter(txtPath, true)) { // 'true' enables append mode
                writer.write(htmlFileName + System.lineSeparator()); // Write new path to file
                System.out.println("Path added successfully!");
            } catch (IOException e) {
                e.printStackTrace();
            }

            BaseTest.reportName = RuntimeReportFileName;

            PrintWriter printWriter = new PrintWriter(fileWriter);
            String strLV_Pre_St;

            excelFilePath = excelFolderPath + RuntimeReportFileName + ".xlsx";

            java.net.InetAddress localMachine = java.net.InetAddress.getLocalHost();
            FileInputStream inputStream = new FileInputStream(new File(excelFilePath));
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheet("Summary_Report");
            int rowCount = sheet.getLastRowNum();
            System.out.println("rowCount----" + rowCount);
            TCCount = rowCount;
            intTCExecuted = TCCount;
            for (int i = 1; i <= TCCount; i++) {
                cell2Update = sheet.getRow(i).getCell(1);
                strLV_Pre_St = cell2Update.getStringCellValue();
                System.out.println("InsideSummary");
                if (strLV_Pre_St.equalsIgnoreCase("Pass")) {
                    intTCPassCount = intTCPassCount + 1;
                    System.out.println("Pass");
                } else if (strLV_Pre_St.equalsIgnoreCase("Fail")) {
                    intTCFailCount = intTCFailCount + 1;
                    System.out.println("Fail");
                } else if (strLV_Pre_St.equalsIgnoreCase("Skip")) {
                    intTCSkipCount = intTCSkipCount + 1;
                    System.out.println("Skip");

                }

            }

            //WRITE HEADER
            //'Pie Chart'
            printWriter.print("<html><head>  <script type='text/javascript' src='https://www.gstatic.com/charts/loader.js'></script>");
            printWriter.print("<script type='text/javascript'>");
            printWriter.print("  google.charts.load('current', {packages:['corechart']}); ");
            printWriter.print("  google.charts.setOnLoadCallback(drawChart); ");
            printWriter.print("  function drawChart() { ");
            printWriter.print("    var data = google.visualization.arrayToDataTable([ ");
            printWriter.print("      ['Status', 'No.'], ");
            printWriter.print("      ['Pass',     " + intTCPassCount + "],");
            printWriter.print("      ['Fail',      " + intTCFailCount + "], ");
            printWriter.print("      ['Skip',      " + intTCSkipCount + "], ");
            printWriter.print("    ]); ");
            printWriter.print("    var options = { ");
            printWriter.print("      title: 'Test Suite Execution Summary', ");
            printWriter.print("      is3D: false, ");
            printWriter.print("    }; ");
            printWriter.print("    var chart = new google.visualization.PieChart(document.getElementById('piechart_3d')); ");
            printWriter.print("    chart.draw(data, options); }");
            printWriter.print("</script>  <title>Test Suite Summary Report</title></head>");
            printWriter.print("<body><div align='right'><center>");

            //'Outer table'
            printWriter.print("<table border='0' cellpadding='0' cellspacing='0'  bordercolor='#001d64' width='100%' height='116'><tr><td width='70%'>");
            //'Header
            printWriter.print("<table border='1' cellpadding='0' cellspacing='0'  bordercolor='#001d64' width='100%' height='116'>");
            //printWriter.print("<tr><td width='100%' colspan='2' bgcolor='#001d64' height='36'>");
            //printWriter.print("<p align='center'><b><font face='Verdana' size='5' color='#FFFFFF' ><img src="+'Logo\AlRajhi.png' align='Left' height='60' width='80'><img src='Logo\LTI.png' align='Right' height='60' width='80'>DigiCore Phase2 Consolidated Test Execution Summary Report</font></b></td></tr>")
            if (System.getProperty("os.name").contains("Windows")) {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'><img src=.\\Logo\\ARCap.png align='Left' height='60' width='80'><img src=.\\Logo\\ejada.png align='Right' height='60' width='80'>AlRajhi Capital Automation Test Suite Execution Summary Report</font></b></td></tr>");
            } else {
                printWriter.print("<tr><td width='100%' colspan='4' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='5' color='#FFFFFF'><img src=./Logo/ARCap.png align='Left' height='60' width='80'><img src=./Logo/ejada.png align='Right' height='60' width='80'>AlRajhi Capital Automation Test Suite Execution Summary Report</font></b></td></tr>");
            }
            //'Date and Time of Execution
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Execution Date &amp; Time</font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + formater.format(calander.getTime()) + "</font></td></tr>");
            //''''URL
            //''printWriter.print("<tr><td width='19%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test URL</font></b></td>")
            //''printWriter.print("<td width='81%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>"& strURLtoLog &"</font></td></tr>")

            //'User Name
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Executed By</font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + System.getProperty("user.name") + "</font></td></tr>");
            //'Machine Name
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Executed Machine</font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + localMachine.getHostName() + "</font></td></tr>");

            //''Test Case Executed
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Case (s) Executed</font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'>" + intTCExecuted + "</td></tr>");

            //''Test Case PASS
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Case (s)<font color='#05A251'> PASS</font></font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + intTCPassCount + "</font></td></tr>");


            //''Test Case FAIL
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Case (s)<font color='#FF0000'> FAIL</font></font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + intTCFailCount + "</font></td></tr>");

            //''Test Case SKIP
            printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Test Case (s)<font color='#FFA500'> SKIP</font></font></b></td>");
            printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + intTCSkipCount + "</font></td></tr>");

//			//	''Test Case PASS
//			printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Last Run Test Case (s)<font color='#05A251'> PASS</font></font></b></td>")
//			printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" & intPTCPassCount & "</font></td></tr>")
//			
//			
//			//''Test Case FAIL
//			printWriter.print("<tr><td width='30%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Last Run Test Case (s)<font color='#FF0000'> FAIL</font></font></b></td>")
//			printWriter.print("<td width='70%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" & intPTCFailCount & "</font></td></tr>")

            printWriter.print("</table></center></div>");
            printWriter.print("<p style='margin-left: 5'>&nbsp;</p> </td>");

            //'Pie Chart'
            printWriter.print("<td width='30%'><div id='piechart_3d' style='width: 500px; height: 300px;' align='Right'></div> </td></tr></table>");

            //''WRITE TEST SCRIPT STATUS
            printWriter.print("<table border='1' cellpadding='0' cellspacing='0' bordercolor='#001d64' width='100%' height='89'>");
            printWriter.print("<td width='7%' height='25' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>S. No.</font></b></td>");
            printWriter.print("<td width='50%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Test Script Name</font></b></td>");
            printWriter.print("<td width='10%' height='29' align='center' bgcolor='#001d64'><b><font face='Verdana' size='2' color='white'>Execution Status</font></b></td></tr>");

            for (int i = 1; i <= TCCount; i++) {
                cell2Update = sheet.getRow(i).getCell(0);
                String testScript = cell2Update.getStringCellValue();
                cell2Update = sheet.getRow(i).getCell(1);
                String sPTCStatus = cell2Update.getStringCellValue();
                cell2Update = sheet.getRow(i).getCell(2);
                String sRptFileName = cell2Update.getStringCellValue();
                //String sRptFileName=cell2Update.getStringCellValue();
//				String[] arrOfStr = sRptFileName.split("\\");
//				System.out.println(arrOfStr.length);
//				int arrlen=arrOfStr.length;
//				System.out.println(arrOfStr[arrlen-1]);
//				sRptFileName=".\\"+arrOfStr[arrlen-1];
//				System.out.println(sRptFileName);
                //'Sl No
                //int sno=i-1;
                printWriter.print("<td width='7%' height='25'><p style='margin-center: 5' align='center'><font face='Verdana' size='2'>" + i + "</font></td>");
                //' TEST SCRIPT NAME
                //printWriter.print("<td width='50%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>" + testScript + "</font></td>");
                printWriter.print("<td width='10%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2' color='#FA7070'><a href='" + sRptFileName + "' style='color:#0E46A3;'>" + testScript + "</a></font></td>");
                //' STATUS
                if (sPTCStatus.toUpperCase() == "NORUN") {
                    //System.out.println("In side NORUN");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2'>&nbsp; Not Executed </font></b></td></tr>");
                } else if (sPTCStatus.equalsIgnoreCase("Fail")) {
                    //System.out.println("In side FAIL");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#E72929'><font color='#E72929'>&nbsp;" + sPTCStatus + "</font></font></b></td></tr>");
                } else if (sPTCStatus.equalsIgnoreCase("Pass")) {
                    //System.out.println("In side PASS");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#2C7865'><font color='#2C7865'>&nbsp;" + sPTCStatus + "</font></font></b></td></tr>");
                } else if (sPTCStatus.equalsIgnoreCase("Skip")) {
                    //System.out.println("In side Skip");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2' color='#FFA500'><font color='#FFA500'>&nbsp;" + sPTCStatus + "</font></font></b></td></tr>");
                } else {
                    //System.out.println("In side DEFAULT");
                    printWriter.print("<td width='10%' height='25'><p style='margin-center: 5' align='center'><b><font face='Verdana' size='2'>&nbsp;" + sPTCStatus + "</font><b></td></tr>");
                }


            }
            printWriter.print("</table>");
            printWriter.print("<p>&nbsp;</p>");
            printWriter.print("<table border='1' cellpadding='0' cellspacing='0' bordercolor='#001d64' width='36%' align='Left'>");
            //''WRITE START / END TIMES
            //''START TIME
            printWriter.print("<tr><td width='53%' colspan='2' height='28' bgcolor='#001d64'><p align='center'><b><font face='Verdana' size='4' color='#FFFFFF'>");
            printWriter.print("Test Suite Execution Duration</font></b></td></tr>");
            printWriter.print("<tr><td width='40%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Execution Start Time</font></b></td>");
            printWriter.print("<td width='75%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + SStartTime + "</font></td></tr>");

            //''END TIME
            printWriter.print("<tr><td width='40%' height='25'><p style='margin-left: 5'><b><font face='Verdana' size='2'>Execution End Time</font></b></td>");
            printWriter.print("<td width='75%' height='25'><p style='margin-left: 5'><font face='Verdana' size='2'>&nbsp;" + formater.format(calander.getTime()) + "</font></td></tr>");
            printWriter.print("</table></body></html>");
            printWriter.close();

        } catch (IOException e) {
            // TODO Auto-generated catch block
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public static void clickContinueIOS() throws Exception {
        final By continueButton = By.id("Continue");
        for (int i = 0; i < 50; i++) {
            System.out.println("Current i Value - " + i);
            Thread.sleep(5000);
            Boolean elementStatus = null;
            try {
                utils.waitForElementToPresent(driver, continueButton, 10);
                elementStatus = driver.getDriver().findElement(continueButton).isDisplayed();
                System.out.println(elementStatus);
            } catch (Exception e) {
                // TODO: handle exception
                elementStatus = false;
            }
            if (elementStatus) {
                driver.element().click(continueButton);
            } else {
                break;
            }
        }
    }


    public static void closeSurvey() throws Exception {
        final By surveyCloseBtn = AppiumBy.accessibilityId("Not Now");
        //final By surveyCloseBtn = By.xpath("//XCUIElementTypeApplication[@name=\"alrajhi capital\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeScrollView[2]/XCUIElementTypeOther[1]/XCUIElementTypeOther");
        utils.tapOnElement(driver, surveyCloseBtn, 10);
        utils.tapOnElement(driver, surveyCloseBtn, 5);
//        Boolean elementStatus = null;
//        Thread.sleep(7000);
//        for (int i = 0; i < 3; i++) {
//            try {
//                elementStatus = driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
//                //  elementStatus=driver.element().isElementDisplayed(surveyCloseBtn);
//            } catch (Exception e) {
//                // TODO: handle exception
//                elementStatus = false;
//            }
//            // System.out.println("OK Status-"+elementStatus);
//            if (elementStatus) {
//                driver.element().click(surveyCloseBtn);
//            }
//        }

    }

    public static void acceptTila() throws Exception {
        final By privateUse = AppiumBy.accessibilityId("com.alrajhicapital:id/tila_private_use");
        final By acceptBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/accept");
        System.out.println("inside accept TILA");
        utils.tapOnElement(driver, privateUse, 10);
        utils.tapOnElement(driver, acceptBtn, 10);
    }


    public static void clickNotNow() throws Exception {
        final By notNowBtn = AppiumBy.accessibilityId("Not Now");
        utils.waitForElementToPresent(driver, notNowBtn, 5);
        List<WebElement> element = driver.getDriver().findElements(notNowBtn);
        if (!element.isEmpty()) {
            driver.touch().tap(notNowBtn);
        }
        Report.ReportManager.LogResult("micPass", "click on not now button", "btn clicked successfully");

    }

    public static void navigatetoHomeIOS() throws Exception {
        System.out.println("Inside-IOSnavigateHome");
        final By HomeBtn = By.name("com.alrajhicapital:id/homepage_tab_0");
        final By backBtn = By.name("com.alrajhicapital:id/app_bar_back_button");
        final By backBtnIB = By.name("com.alrajhicapital:id/a");
        final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
        final By reLoginIOS = By.id("com.alrajhicapital:id/login_username_input");
        final By switchToLogin = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
        final By closeMark = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");

        Boolean elementStatusBack = null;
        Boolean elementStatusHome = null;
        Boolean elementStatusNotnow = null;
        Boolean elementStatusBackIB = null;
        Boolean switchToLoginStatus = null;
        Boolean elementStatusrelogin = null;
        Boolean elementStatusCloseMark = null;

//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(200, 850)).perform();
        utils.tapByLocation(driver, 200, 850);
        for (int i = 0; i < 15; i++) {
            System.out.println("Current i Value - " + i);
            Thread.sleep(5000);
            try {
                elementStatusNotnow = driver.getDriver().findElement(NotNow).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusNotnow = false;
            }
            try {
                elementStatusrelogin = driver.getDriver().findElement(reLoginIOS).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusrelogin = false;
            }

            try {
                elementStatusBackIB = driver.getDriver().findElement(backBtnIB).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusBackIB = false;
            }

            try {
                elementStatusHome = driver.getDriver().findElement(HomeBtn).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusHome = false;
            }
            try {
                elementStatusCloseMark = driver.getDriver().findElement(closeMark).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusCloseMark = false;
            }


            try {
                elementStatusBack = driver.getDriver().findElement(backBtn).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatusBack = false;
            }
            try {
                switchToLoginStatus = driver.getDriver().findElement(switchToLogin).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                switchToLoginStatus = false;
            }


            if (elementStatusrelogin) {
                break;
            }
            if (elementStatusNotnow) {
                driver.element().click(NotNow);
                System.out.println("Clicked on NotNow");
            } else if (elementStatusBackIB) {
                driver.element().click(backBtnIB);
                System.out.println("Clicked on BackIB");
            } else if (elementStatusBack) {
                driver.element().click(backBtn);
                System.out.println("Clicked on Back");
            } else if (elementStatusHome) {
                driver.element().click(HomeBtn);
                System.out.println("Clicked on Home");
                break;
            } else if (switchToLoginStatus) {
                driver.element().click(switchToLogin);
                System.out.println("Clicked on Switch To Login");
                break;
            } else if (elementStatusCloseMark) {
                driver.element().click(closeMark);
                System.out.println("Clicked on Close Mark");
                break;
            } else {
                utils.tapByLocation(driver, 200, 850);
//                new TouchAction((PerformsTouchActions) driver.getDriver())
//                        .tap(PointOption.point(200, 850)).perform();
            }

        }
    }


}
