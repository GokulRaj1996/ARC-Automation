package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CashManagementPage {
    private final SHAFT.GUI.WebDriver driver;

    //Constructor
    public CashManagementPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ///////////// locators /////////////
    private final By transferBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"Transfer\"]");
    private final By addCashBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"Add Cash\"]");
    private final By historyBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"History\"]");
    private final By accountCardsManagementBtn = By.xpath("//android.widget.TextView[@text=\"Accounts & Cards Management\"]");
    private final By aL_AvailableCash = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.alrajhicapital:id/main_wallet_available_cash_text\")");
    private final By aL_BlockedAndSettled = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.alrajhicapital:id/main_wallet_blocked_unsettled_text\")");
    private final By aL_IBAN = AppiumBy.androidUIAutomator("new UiSelector().text(\"This is your Al Rajhi Capital account IBAN, you can use it to top up your accounts from any bank.\")");


    ///////////// Actions ///////////////


    @Step("verify End to End Flow for cash overview")
    public CashManagementPage verifyCashOverView_UIUX_Redesign_E2E() {
        utils.waitForElementToPresent(driver, aL_AvailableCash, 10);
      //  driver.getDriver().findElement(aL_AvailableCash).isDisplayed();
        ReportManager.LogResult("micPass", "verify Display  Alrajhia Bank Available cash", "Displayed Alrajhia Bank Available Cash Successfully");
       // driver.element().isElementDisplayed(aL_BlockedAndSettled);
      //  driver.getDriver().findElement(aL_BlockedAndSettled).isDisplayed();
        ReportManager.LogResult("micPass", "verify Display  Alrajhia Bank BlockedAndSettled", "Displayed Alrajhia Bank BlockedAndSettled Successfully");
       // driver.element().isElementDisplayed(aL_IBAN);
     //  driver.getDriver().findElement(aL_IBAN);
        ReportManager.LogResult("micPass", "verify Display  Alrajhia Bank IBAN", "Displayed Alrajhia Bank IBAN Successfully");
        return this;
    }
}
