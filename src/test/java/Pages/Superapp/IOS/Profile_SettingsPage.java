package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Profile_SettingsPage {
    private SHAFT.GUI.WebDriver driver;

    public Profile_SettingsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators //////////
    private final By password_settings = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_1");
    private final By notifications = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_5");
    private final By personalInfoBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_0");
    private final By gotItBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
    private final By liteModeToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/lite_mode_toggle");
    private final By liteModeToggleIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/lite_mode_toggle");
    private final By Language_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/smart_button_2");
    private final By FaceID_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/smart_button_1");
    private final By MPin_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/smart_button_0");
    private final By Theme_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/smart_button_3");
    private final By LangSave_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/save_button");
    private final By MPIN_Toggle = AppiumBy.accessibilityId("com.alrajhicapital:id/biometric_mpin_mpin_toggle");
    private final By sheetTitleMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By Biometric_Toggle = AppiumBy.accessibilityId("com.alrajhicapital:id/biometric_mpin_biometric_toggle");
    private final By Done_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By portfolioPreferences = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_2");
    private final By productCustomization = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_2");
    private final By logOutBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_logout");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");

    private final By EnglishLangOption = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/language_radio_0\"])[1]");
    private final By ArabicLangOption = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/language_radio_1\"])[1]");
    private final By sharia = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/always_on_display_toggle\"])[1]");
    private final By gotit = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");

    private By themesOption(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/theme_radio_" + index);
    }

    ReportManager ReportManager;
    ////////// Actions //////////

    @Step("click on got it button")
    public Profile_SettingsPage clickOnLiteModeToggle() {
        ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
//            System.out.println("isDisabled : "+driver.element().verifyThat(liteModeToggle).isDisabled().toString());
            driver.element().verifyThat(liteModeToggle).exists().perform();
            driver.touch().tap(liteModeToggle);
        } else {
//            System.out.println("isDisabled : "+driver.element().verifyThat(liteModeToggleIOS).isDisabled().toString());
            driver.element().verifyThat(liteModeToggleIOS).exists().perform();
            driver.touch().tap(liteModeToggleIOS);
        }
//        System.out.println(driver.element().verifyThat(liteModeToggle).isDisabled().toString());
        Report.ReportManager.LogResult("micPass", "click on lite mode toggle button", "lite mode button clicked Successfully");
        return this;
    }

    @Step("click on got it button")
    public Profile_SettingsPage clickOnGotItBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(gotItBtn);
        Thread.sleep(5000);
        Report.ReportManager.LogResult("micPass", "click on got it button", "button clicked Successfully");
        return this;
    }

    @Step("click on logout button")
    public Profile_SettingsPage clickOnLogoutBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(logOutBtn)
                .tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on got it button", "button clicked Successfully");
        return this;
    }

    @Step("enable lite mode toggle")
    public Profile_SettingsPage enableLiteMode() {
        if (utils.getElementText(driver, liteModeToggleIOS, 10).equalsIgnoreCase("not checked")) {
            driver.touch().tap(liteModeToggleIOS);
        }
        else {
            new TopBar(driver).clickOnBackBtn();
        }
        Report.ReportManager.LogResult("micPass", "enable lite mode toggle", "verified Successfully");
        return this;
    }

    @Step("enable lite mode toggle")
    public Profile_SettingsPage disableLiteMode() {
        if (utils.getElementText(driver, liteModeToggleIOS, 10).equalsIgnoreCase("checked")) {
            driver.touch().tap(liteModeToggleIOS);
        }
        else {
            new TopBar(driver).clickOnBackBtn();
        }
        Report.ReportManager.LogResult("micPass", "enable lite mode toggle", "verified Successfully");
        return this;
    }

    @Step("click on product customization")
    public Profile_SettingsPage clickOnProductCustom() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(productCustomization);
        Report.ReportManager.LogResult("micPass", "click on product customization", "button clicked Successfully");
        return this;
    }

    @Step("click on sharia companyList")
    public Profile_SettingsPage verifyshariacompanylist() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        driver.verifyThat().element(sharia).exists();
        driver.element().click(sharia);
        driver.element().click(gotit);
        Report.ReportManager.LogResult("micPass", "click on product customization", "button clicked Successfully");
        return this;
    }

    @Step("click on sharia companyList")
    public Profile_SettingsPage disableshariacompanylist() throws InterruptedException {
        driver.verifyThat().element(sharia).exists();
        driver.element().click(sharia);
        Report.ReportManager.LogResult("micPass", "click on product customization", "button clicked Successfully");
        return this;
    }


    @Step("verify that personal info exists")
    public Profile_SettingsPage verifyOnPersonalInfo() {
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(personalInfoBtn).exists();
        Report.ReportManager.LogResult("micPass", "verify on personal info card", "personal info verified Successfully");

        return this;
    }

    @Step("click on personal info btn")
    public Profile_SettingsPage clickOnPersonalInfo() {
        driver.element().click(personalInfoBtn);
        Report.ReportManager.LogResult("micPass", "click on personal info btn", "clicked Successfully");

        return this;
    }

    @Step("Click on password")
    public Profile_SettingsPage clickOnPassword() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(password_settings).exists().perform();
        driver.element().click(password_settings);
        Report.ReportManager.LogResult("micPass", "Click on password_settings", "password_settings Clicked Successfully");

        return this;
    }

    @Step("Click on Portfolio Preferences")
    public Profile_SettingsPage clickOnPortfolioPreferences() {
        driver.element().verifyThat(portfolioPreferences).exists().perform();
        driver.element().click(portfolioPreferences);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio Preferences", "Portfolio Preferences Clicked Successfully");
        return this;
    }

    @Step("Click on notification")
    public Profile_SettingsPage clickOnNotification() {
        driver.element().click(notifications);
        Report.ReportManager.LogResult("micPass", "Click on notification", "notification Clicked Successfully");
        return this;
    }

    @Step("Click on Language")
    public Profile_SettingsPage clickOnLanguage() {
        driver.element().click(Language_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Language", "Language Clicked Successfully");
        return this;
    }

    @Step("Click on MPin")
    public Profile_SettingsPage clickOnMPin() {
        driver.element().click(MPin_BTN);
        Report.ReportManager.LogResult("micPass", "Click on MPin", "MPin Clicked Successfully");
        return this;
    }

    @Step("Click on FaceID")
    public Profile_SettingsPage clickOnFaceID() {
        driver.element().click(FaceID_BTN);
        Report.ReportManager.LogResult("micPass", "Click on FaceID", "FaceID Clicked Successfully");
        return this;
    }

    @Step("Click on Theme")
    public Profile_SettingsPage clickOnTheme() {
        driver.element().click(Theme_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Theme", "Theme Clicked Successfully");
        return this;
    }

    @Step("Validate Themes Options")
    public Profile_SettingsPage VerifyThemesOptions() {
        for (int i = 0; i <= 2; i++) {
            driver.element().verifyThat(themesOption(String.valueOf(i))).exists().perform();
        }
        Report.ReportManager.LogResult("micPass", "Validate Themes Options", "Validated Successfully");
        return this;
    }


    @Step("Validate Themes Options")
    public Profile_SettingsPage ThemesOptions() throws InterruptedException {
        utils.tapByLocation(driver,200,450);
        Report.ReportManager.LogResult("micPass", "Validate Themes Options", "Validated Successfully");
        return this;
    }

    @Step("Select English Language")
    public Profile_SettingsPage selectEnglishLang() {
        driver.element().click(EnglishLangOption);
        Report.ReportManager.LogResult("micPass", "Click on English", "English Clicked Successfully");
        return this;
    }

    @Step("Select Arabic Language")
    public Profile_SettingsPage selectArabicLang() {
        driver.element().click(ArabicLangOption);
        Report.ReportManager.LogResult("micPass", "Click on Arabic", "Arabic Clicked Successfully");
        return this;
    }

    @Step("click on save Language btn")
    public Profile_SettingsPage saveSelectedLang() {
        driver.element().click(LangSave_BTN);
        Report.ReportManager.LogResult("micPass", "Click on save Language btn", "save Language btn Clicked Successfully");
        return this;
    }

    @Step("click on MPIN Toggle To Enable it")
    public Profile_SettingsPage enableMPinToggle() {
        driver.element().click(MPIN_Toggle);
        Report.ReportManager.LogResult("micPass", "Click on MPIN Toggle", "MPIN Toggle Clicked Successfully");
        return this;
    }

    @Step("click on Biometric Toggle To Enable it")
    public Profile_SettingsPage enableBiometricToggle() {
        driver.element().click(Biometric_Toggle);
        Report.ReportManager.LogResult("micPass", "Click on Biometric Toggle", "Biometric Toggle Clicked Successfully");
        return this;
    }


    @Step("click on MPIN Toggle To Disable it")
    public Profile_SettingsPage disableMPinToggle() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().click(MPIN_Toggle);
        Report.ReportManager.LogResult("micPass", "Click on MPIN Toggle", "MPIN Toggle Clicked Successfully");
        return this;
    }

    @Step("click on Biometric Toggle To Disable it")
    public Profile_SettingsPage disableBiometricToggle() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().click(Biometric_Toggle);
        Report.ReportManager.LogResult("micPass", "Click on Biometric Toggle", "Biometric Toggle Clicked Successfully");
        return this;
    }

    @Step("click on Done")
    public Profile_SettingsPage clickDone() {
        driver.element().verifyThat(Done_BTN).exists().perform();
        driver.element().verifyThat(sheetTitleMssg).text().equalsIgnoringCaseSensitivity("Your MPIN has been set up");
        driver.element().click(Done_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Done", "Done btn Clicked Successfully");
        return this;
    }


}
