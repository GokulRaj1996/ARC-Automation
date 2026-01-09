package Pages.Superapp.SanityPages;

import Helper.utils;
import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;


public class ASA_12565_IB_CashTransfer {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_12565_IB_CashTransfer(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By internationalBrokerage = By.xpath("(//android.widget.TextView[@text='International Brokerage'])[2]");

    public static final By cashTransfer = By.xpath("//android.widget.TextView[@text='Cash Transfer']");

    public static final By internalTransfer = By.xpath("//android.widget.TextView[@text='Internal Transfer']");

    public static final By burgerMenu = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_drawer\"]");
    public static final By cashOutNavigationBtn = By.xpath("//android.widget.TextView[@text='Cash Out']");
    public static final By addCashNavigationBtn = By.xpath("//android.widget.TextView[@text='Add Cash']");
    //public static final By internalTransferPageHead=By.xpath("//android.widget.TextView[@text='Internal Transfer']");
    public static final By aRBAccount = By.xpath("//android.widget.TextView[@text='ARB Accounts']");
    public static final By addCards = By.xpath("//android.widget.TextView[@text='Bank Cards']");
    public static final By backNavigation = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_back_button\"]");

    public void verifyIBCashTransfer() {
        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            driver.element().click(burgerMenu);
            ReportManager.LogResult("micPass", "Click on burger menu", "Burger menu Clicked Successfully");
            Thread.sleep(3000);
            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver, internationalBrokerage, 5);
            driver.element().click(internationalBrokerage);
            ReportManager.LogResult("micPass", "Click on international brokerage", "International Brokerage Clicked Successfully");
            Thread.sleep(5000);
            int endPoint2 = 1500;
            int width2 = 700;
            int startPoint2 = 2000;
            Thread.sleep(3000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width2, startPoint2)).waitAction().moveTo(PointOption.point(width2, endPoint2)).release().perform();
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver, cashTransfer, 5);
            driver.element().click(cashTransfer);
            ReportManager.LogResult("micPass", "Click on cash transfer", "Cash Transfer Clicked Successfully");
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, internationalBrokerage, 5);
            driver.element().click(internalTransfer);
            ReportManager.LogResult("micPass", "Click on internal transfer", "Internal Transfer Clicked Successfully");

             BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    public ASA_12565_IB_CashTransfer clickCashTransferUnderIB() throws InterruptedException {
        driver.element().click(cashTransfer);
        return this;
    }

    public ASA_12565_IB_CashTransfer verifyCashTransferOptions() {
        try {
            if (driver.element().isElementDisplayed(internalTransfer) && driver.element().isElementDisplayed(addCashNavigationBtn)
                    && driver.element().isElementDisplayed(cashOutNavigationBtn)) {
                Report.ReportManager.LogResult("micPass", "Verify Cash Transfer Options present or not", "Verified Cash Transfer Options present Successful");
            } else {
                Report.ReportManager.LogResult("micPass", "Verify Cash Transfer Options present or not", " Cash Transfer Options are Missing one or Two options ");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;

    }

    public ASA_12565_IB_CashTransfer swipeToIB() {
        try {
            String eleSelector = "new UiSelector().text(\"Explore Stocks\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public ASA_12565_IB_CashTransfer verifyInternalTransferPage() {
        try {
            driver.element().click(internalTransfer);
            if (driver.element().isElementDisplayed(internalTransfer)) {
                Report.ReportManager.LogResult("micaPass", "Verify the Internal Transfer page", "Successfully verified the Land on Internal Transfer");
            }
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify the Internal Transfer page", "The Internal transfer Page not displayed");
        }
        return this;
    }

    public ASA_12565_IB_CashTransfer verifyCashOut() {
        try {
            driver.element().click(cashOutNavigationBtn);
            if (driver.element().isElementDisplayed(cashOutNavigationBtn)) {
                Report.ReportManager.LogResult("micPass", "Verify the Cashout Page", "Successfull Verified Cashout Page");
            }
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify the Cashout Page", "Cashout Page Not displayed");
        }
        return this;
    }

    public ASA_12565_IB_CashTransfer verifyAddCashPage() {
        try {
            driver.element().click(addCashNavigationBtn);
            driver.element().click(aRBAccount);
            if (driver.element().isElementDisplayed(addCashNavigationBtn)) {
                Report.ReportManager.LogResult("micPass", "Verify the Add cash Page", "Successfull verfied Add Cash Page");
            }
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify the Add cash Page", "Add Cash Page not Displayed");
            e.printStackTrace();
        }
        return this;
    }

    public ASA_12565_IB_CashTransfer clickBackNavigation() {
        driver.element().click(backNavigation);
        return this;
    }

}
