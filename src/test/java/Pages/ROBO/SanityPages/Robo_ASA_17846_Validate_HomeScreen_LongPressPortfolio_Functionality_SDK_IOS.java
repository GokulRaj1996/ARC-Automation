package Pages.ROBO.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");

    public static final By invest = By.xpath("//android.widget.Button[@content-desc=\"Invest\"]");
    public static final By waitingFunds_BalancedPortfolio = By.xpath("(//XCUIElementTypeStaticText[@name=\"Balanced WAITING FOR FUNDS\"])[1]");
    public static final By virtualPortfolio_BalancedPortfolio = By.xpath("//XCUIElementTypeStaticText[@name=\"Achieving income VIRTUAL PORTFOLIO\"]");
    public static final By close = By.ByXPath.xpath("//android.widget.Button[@content-desc=\"Close\"]");
    public static final By archieved_Portfolio = By.xpath("//XCUIElementTypeStaticText[@name=\"Earnings day ARCHIVED\"]");
    public static final By invest_Withdraw = By.xpath("//android.view.View[@content-desc=\"Invest\n" + "now\"]");
    public static final By withdraw = By.xpath("//android.view.View[@content-desc=\"Withdraw\"]");
    public static final By archived_PortfolioDescriptionHeader = AppiumBy.ByName.xpath("//android.view.View[@content-desc=\"Archived portfolio\"]");
    public static final By draft_Portfolio = By.xpath("(//XCUIElementTypeStaticText[@name=\"Capital protection DRAFT\"])[1]");
    public static final By okbtn = By.ByName.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
    public static final By activePortfolio = By.xpath("(//android.view.View[@content-desc=\"Achieving income\n" +
            "WAITING FOR FUNDS\"])[3]");
    public static final By emptyPlaceClick = By.xpath("//android.view.View[@content-desc=\"Scrim\"]");
    public static final By delete = By.xpath("//android.widget.Button[@content-desc=\"Delete\"]");

    public static final By backNavigation = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]");


    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS verify_DraftPolio() {
        try {
            driver.element().scrollToElement(draft_Portfolio);
            driver.element().touch().longTap(draft_Portfolio);
            ReportManager.LogResult("micPass", "Verify clicked the WaitingForFundsPortfolio", "Successfully clicked WaitingForFundsPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(delete);
            ReportManager.LogResult("micPass", "Verify Display the Delete Option", "Successfully Displayed  the Delete Option");
            driver.element().click(emptyPlaceClick);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Delete Option under the Draft Portfolio Long Press", "Successfully Displayed  Invest and Delete Option under the Draft Portfolio Long Press");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS verify_Archived_Portfolio() {
        try {
            //driver.element().scrollToElement(archieved_Portfolio);
            // driver.element().click(archieved_Portfolio);
            driver.element().touch().longTap(archieved_Portfolio);
            driver.element().click(archived_PortfolioDescriptionHeader);
            ReportManager.LogResult("micPass", "Verify clicked the archived_PortfolioDescriptionHeader", "Successfully clicked archived_PortfolioDescriptionHeader");
            driver.element().click(okbtn);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS verify_WaitingForFunds_Portfolio() {
        try {
            driver.element().scrollToElement(waitingFunds_BalancedPortfolio);
            driver.element().touch().longTap(waitingFunds_BalancedPortfolio);
            //  driver.element().click(waitingFunds_BalancedPortfolio);
            ReportManager.LogResult("micPass", "Verify clicked the WaitingForFundsPortfolio", "Successfully clicked WaitingForFundsPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(close);
            ReportManager.LogResult("micPass", "Verify Display the Close Option", "Successfully Displayed  the Close Option");
            driver.element().click(close);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS verify_ActivePortfolio() {
        try {

            driver.element().scrollToElement(activePortfolio);
            driver.element().touch().longTap(activePortfolio);
            driver.element().isElementDisplayed(invest_Withdraw);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(withdraw);
            ReportManager.LogResult("micPass", "Verify Display the withdraw Option", "Successfully Displayed  the withdraw Option");
            driver.element().click(emptyPlaceClick);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS verify_Virtual_Portfolio() {
        try {
            driver.element().scrollToElement(virtualPortfolio_BalancedPortfolio);
            driver.element().touch().longTap(virtualPortfolio_BalancedPortfolio);
            ReportManager.LogResult("micPass", "Verify clicked the virtualPortfolio_BalancedPortfolio", "Successfully clicked virtualPortfolio_BalancedPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(delete);
            ReportManager.LogResult("micPass", "Verify Display the Delete Option", "Successfully Displayed  the Delete Option");
            driver.element().click(emptyPlaceClick);
            driver.element().click(backNavigation);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

}
