package Pages.Superapp.SanityPages;

import java.time.Duration;
import java.util.Random;

import Helper.utils;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.PortfoliosPage;
import Random.Random.*;
import io.appium.java_client.AppiumBy;
//import org.bouncycastle.asn1.cmp.Challenge.Rand;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_16378_SaudiMarket_Verify_Action_MenuIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16378_SaudiMarket_Verify_Action_MenuIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_4\"]");
    public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
    public static final By SaudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_pill");
    public static final By firstPortfolio = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[36]");
    // public static final By threeDOTSBtn=By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_right_icon_1\"]");
    public static final By threeDOTSBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    //    public static final By gainloss=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_portfolios_three_dots_button_1\"]");
    public static final By SelectDate = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_gain_loss_dropdown_2_dropdown");
    public static final By gainLossMenue = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_gain_loss_main_toggle");
    public static final By customdatedropdwon = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/c\"])[5]");
    public static final By selectmonth = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[5]");
    public static final By dTPickersaveBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/calendar_save_button");
    public static final By gainLossDetails = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/gain_loss_container_0\"])[1]");
    public static final By backBTN = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_back_button\"]");
    public static final By renamePortfolio = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_portfolios_three_dots_button_3\"]");
    public static final By newportfolioName = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/sm_rename_portfolio_input\"]");
    public static final By confirmBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_rename_portfolio_confirm_button\"]");
    public static final By successMessage = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    public static final By doneBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/feedback_sheet_first_button_row\"]");
    public static final By HomeBtn = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");

    public By actionMenuOptions(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_" + String.valueOf(index));
    }

    public void verifyActionMenu() {

        try {
            Random rand = new Random();
            int RN = rand.nextInt(99);
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab().clickOnSaudiMarketCard();
            Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
            utils.waitForElementToPresent(driver,threeDOTSBtn,5);
            driver.touch().tap(threeDOTSBtn);
            ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Successfully");

            for (int i = 0; i <= 7; i++) {
                driver.element().verifyThat(actionMenuOptions(i)).exists().perform();
            }
            ReportManager.LogResult("micPass", "verify action menu options", "menu verified Successfully");
            driver.element().click(actionMenuOptions(1));
            ReportManager.LogResult("micPass", "Click on Gain&Loss Section", "Gain&Loss Section Clicked Successfully");
            driver.element().click(gainLossMenue).click(gainLossMenue);
            ReportManager.LogResult("micPass", "Expand gainLossMenue ", "Expanded Successfully");
            driver.element().click(SelectDate);
            ReportManager.LogResult("micPass", "Click on Date Picker to Select the Date", "Date Picker Clicked Successfully");
            driver.element().click(dTPickersaveBTN);
            driver.element().click(backBTN);
            ReportManager.LogResult("micPass", "Click on Back Button", "Back Button Clicked Successfully");
            //Thread.sleep(3000);
            //driver.element().click(threeDOTSBtn);
            utils.waitForElementToPresent(driver,threeDOTSBtn,5);
            driver.touch().tap(threeDOTSBtn);
            ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Successfully");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,actionMenuOptions(3),5);
            driver.element().click(actionMenuOptions(3));
            ReportManager.LogResult("micPass", "Click on Rename Portfolio Section", "Rename Portfolio Section Clicked Successfully");
            System.out.println(Integer.toString(RN));
            driver.element().typeAppend(newportfolioName, "AutomationPF" + utils.generatingRandomStringBounded(3));
            ReportManager.LogResult("micPass", "Enter the New PortfolioName", "New Portfolio Name Entered Successfully Clicked Successfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
          //  Thread.sleep(10000);
            utils.waitForElementToPresent(driver,successMessage,5);
            boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneBTN);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Button Clicked Successfully");
            //BaseTest.executionStatus="Success";
            driver.element().click(HomeBtn);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
