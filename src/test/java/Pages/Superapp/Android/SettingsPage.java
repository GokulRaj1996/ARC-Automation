package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class SettingsPage {
    SHAFT.GUI.WebDriver driver;

    public SettingsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators //////////

    private final By applyBtn = By.id("com.alrajhicapital:id/theme_apply_button");
    private final By themes = By.id("com.alrajhicapital:id/smart_button_3");
    private final By darkTheme = By.xpath("//android.widget.TextView[@text='Dark']");
    private final By editBtn = By.xpath("//android.widget.TextView[@text='Edit']");
    private final By profileBtn = By.id("com.alrajhicapital:id/avatar_press");
    private final By profileBtnIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    private final By password_settings = By.id("com.alrajhicapital:id/settings_accordions_0_1");
    private final By notifications = By.id("com.alrajhicapital:id/settings_accordions_0_5");
    private final By personalInfoBtn = By.xpath("//android.widget.TextView[@text='Personal Information']");
    private final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
    private final By liteModeToggle = AppiumBy.id("com.alrajhicapital:id/lite_mode_toggle");
    private final By liteModeToggleIOS = By.id("com.alrajhicapital:id/lite_mode_toggle");
    private final By product_Preference_IF = By.id("com.alrajhicapital:id/ product_preference_if");
    private final By product_Preference_IB = By.id("com.alrajhicapital:id/ product_preference_ib");
    private final By product_Preference_ALRajhi = By.id("com.alrajhicapital:id/ product_preference_ib");
    private final By saudiPortfolio_Preference = By.id("com.alrajhicapital:id/prefered_product_0");
    private final By investmentPortfolio_Preference = By.id("com.alrajhicapital:id/prefered_product_1");
    private final By portfolio_Preference = By.id("com.alrajhicapital:id/settings_accordions_0_2");
    public static final By shariaCompliantList = By.xpath("(//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/always_on_display_toggle'])[1]");
    public static final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");
    private final By selectedProducts = By.id("com.alrajhicapital:id/selectedProduct");

    private final By shariaComliantList_List = By.xpath("//android.widget.TextView[contains(@text,'Dear client')]");
    public static final By backBtn=By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By shariaListSettings = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Sharia List Settings']");
    ReportManager ReportManager;
    ////////// Actions //////////

    @Step("click on got it button")
    public SettingsPage clickOnLiteModeToggle() throws InterruptedException {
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
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on lite mode toggle button", "lite mode button clicked Successfully");
        return this;
    }

    @Step("click On toggle button by coordinates")
    public SettingsPage clickOnToggleBtn() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(910, 1303))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                .tap(PointOption.point(910, 1303))
                .perform();
        Report.ReportManager.LogResult("micPass", "tap on toggle btn", "button tapped successfully");
        return this;
    }

    @Step("click on got it button")
    public SettingsPage clickOnGotItBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(gotItBtn);
        //  Thread.sleep(5000);
        Report.ReportManager.LogResult("micPass", "click on got it button", "button clicked Successfully");
        return this;
    }

    @Step("click on PortfolioPreference button")
    public SettingsPage clickOnPortfolioPreference() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(portfolio_Preference);
        //  Thread.sleep(5000);
        Report.ReportManager.LogResult("micPass", "click on Portfolio Preference button", "Portfolio Preference clicked Successfully");
        return this;
    }

    @Step("verify that personal info exists")
    public SettingsPage verifyOnPersonalInfo() {
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(personalInfoBtn).exists();
        Report.ReportManager.LogResult("micPass", "verify on personal info card", "personal info verified Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("verify that Portfolio Preference")
    public SettingsPage verifyOnPortfolio_Preference() {
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(saudiPortfolio_Preference).exists();
        Report.ReportManager.LogResult("micPass", "verify on saudi Portfolio preference", "saudi Portpolio preference verified Successfully");
        driver.verifyThat().element(investmentPortfolio_Preference).exists();
        Report.ReportManager.LogResult("micPass", "verify on investment Portfolio preference", "investment Portpolio preference verified Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on password")
    public SettingsPage clickOnPassword() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(password_settings).exists().perform();
        driver.element().click(password_settings);
        Report.ReportManager.LogResult("micPass", "Click on password_settings", "password_settings Clicked Successfully");

        return this;
    }

    @Step("Click on notification")
    public SettingsPage clickOnNotification() {
        driver.element().click(notifications);
        Report.ReportManager.LogResult("micPass", "Click on notification", "notification Clicked Successfully");

        return this;
    }


    @Step("Click on personal information")
    public SettingsPage clickOnPersonalInformation() throws InterruptedException {
        driver.element().click(personalInfoBtn);
        Report.ReportManager.LogResult("micPass", "Click on personal information", "personal information Clicked Successfully");
        Thread.sleep(2000);
        return this;
    }


    @Step("Click on profile button")
    public SettingsPage clickOnProfileBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(profileBtn).exists().perform();
            driver.touch().tap(profileBtn);
        } else {
            driver.element().verifyThat(profileBtnIOS).exists().perform();
            driver.touch().tap(profileBtnIOS);
        }

        ReportManager.LogResult("micPass", "Click on profile btn", "profile btn Clicked Successfully");
        ReportManager.clickGotit();
        Thread.sleep(2000);
        return this;
    }

    @Step("Click on edit button")
    public SettingsPage clickOnEditBtn() {
        driver.element().click(editBtn);
        Report.ReportManager.LogResult("micPass", "Click on edit btn", "edit btn Clicked Successfully");

        return this;
    }

    @Step("Click on theme button")
    public SettingsPage clickOnThemeBtn() {
        driver.element().click(themes);
        Report.ReportManager.LogResult("micPass", "Click on theme btn", "theme btn Clicked Successfully");

        return this;
    }

    @Step("Click on Dark theme button")
    public SettingsPage clickOnDarkTheme() {
        driver.element().click(darkTheme);
        Report.ReportManager.LogResult("micPass", "Click on dark theme btn", "Dark theme btn Clicked Successfully");

        return this;
    }

    @Step("Click on lite mode button")
    public SettingsPage clickOnLiteModeBtn() {
        driver.element().click(liteModeToggle);
        driver.element().verifyThat(liteModeToggle).exists().perform();
        Report.ReportManager.LogResult("micPass", "Click on lite mode button", "lite mode button Clicked Successfully");

        return this;
    }

    @Step("Click on apply button")
    public SettingsPage clickOnApplyBtn() {
        driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Click on apply btn", "apply btn Clicked Successfully");

        return this;
    }

    @Step("Clikc on InvestMent Fund Product Custmoization Toggle")
    public SettingsPage ClickOnIFToggle() {
        driver.element().click(product_Preference_IF);
        Report.ReportManager.LogResult("micPass", "Click_On_IF_Toggle", "Click_On_IF_Toggle Successful");
        return this;
    }

    @Step("Clikc on IB Product Custmoization Toggle")
    public SettingsPage ClickOnIBToggle() {
        driver.element().click(product_Preference_IB);
        Report.ReportManager.LogResult("micPass", "Click_On_product_Preference_IB_Toggle", "Click_On_product_Preference_IB_Toggle Successful");
        return this;
    }

    @Step("Clikc on Al Rajhi Mashorah Product Custmoization Toggle")
    public SettingsPage ClickOnAlRajhiMashorahToggle() {
        driver.element().click(product_Preference_IB);
        Report.ReportManager.LogResult("micPass", "Click_On_product_Preference_IB_Toggle", "Click_On_product_Preference_IB_Toggle Successful");
        return this;
    }

    public SettingsPage clickOnTradersModeToggle_Enable() throws InterruptedException {
        final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");
        Boolean elestatus = null;
        try {
            System.out.println("Entered into Try Catch Block");
            utils.waitForElementToPresent(driver, productDropDown, 20);
            elestatus = driver.getDriver().findElement(productDropDown).isDisplayed();

        } catch (Exception e) {
            //TODO: To handle Catch Block
        }
        System.out.println("It is TradersMode Page:" + elestatus);
        if (elestatus) {
            clickOnProfileBtn();
            clickOnLiteModeToggle();
            Report.ReportManager.LogResult("micPass", "Enable TradersMode", "TradersMode Enabled Successfully");
        }

        return this;
    }

    public SettingsPage ClickOnTradersModeToggle_Disable() throws InterruptedException {

        Boolean elestatus = null;
        try {
            elestatus = driver.getDriver().findElement(selectedProducts).isDisplayed();
            System.out.println("Is its TradersMode:" + elestatus);
        } catch (Exception e) {
            //TODO: To handle Catch Block
        }
        if (elestatus) {
            clickOnProfileBtn();
            clickOnLiteModeToggle();
            Report.ReportManager.LogResult("micPass", "Disable TradersMode", "TradersMode Disabled Successfully");
        }

        return this;
    }

    @Step("verify that Display Sharia Compliant List")
    public SettingsPage verifyOnShariaCompliantList() {
        ReportManager = new ReportManager(driver);
        driver.touch().swipeElementIntoView("Only Shariah Compliant List", TouchActions.SwipeMovement.VERTICAL);
        driver.verifyThat().element(shariaCompliantList).exists();
        Report.ReportManager.LogResult("micPass", "verifyOnShariaCompliantList", "verifyOnShariaCompliantList verified Successfully");
      driver.element().click(backBtn);
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("verify that Display Sharia Compliant List")
    public SettingsPage verifyOnShariaCompliantList_Information() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.touch().swipeElementIntoView("Only Shariah Compliant List", TouchActions.SwipeMovement.VERTICAL);

        driver.verifyThat().element(shariaCompliantList).exists().perform();
        ReportManager.LogResult("micPass", "verifyOnShariaCompliantList", "verifyOnShariaCompliantList verified Successfully");
        driver.element().click(shariaCompliantList);
        driver.verifyThat().element(shariaComliantList_List).exists().perform();
        ReportManager.LogResult("micPass", "verifyOnShariaCompliantList_Information", "verifyOnShariaCompliantList_Information verified Successfully");
        Report.ReportManager.clickGotit();
        driver.element().click(shariaCompliantList);
        driver.element().click(backBtn);
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Enable the Sharia Compliant List")
    public SettingsPage enableShariaCompliantList() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(shariaCompliantList).exists().perform();
        driver.touch().tap(shariaCompliantList);
        Report.ReportManager.LogResult("micPass", "enableShariaCompliantList", "Enable the Sharia Compliant List");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("click on Sharia List Settings")
    public SettingsPage clickOnShariaListSettings() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(shariaListSettings);
        Report.ReportManager.LogResult("micPass", "click on Sharia List Settings", "Sharia List Settings clicked Successfully");
        return this;
    }
}
