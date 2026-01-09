package Pages.UPM.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static Report.ReportManager.clickSkip;

public class InvestmentFundsPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InvestmentFundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///
    public static final By InvestmentFunds_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_pill");
    public static final By InvFundsSubscribe_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_button_if");
    public static final By StartTrade_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_start_trade");
    public static final By PortfolioName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/-");
    public static final By InvstNext_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/next");
    public static final By InvstSubmit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    public static final By goToHome_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    public static final By Target =AppiumBy.accessibilityId("com.alrajhicapital:id/home_if_portfolio_card_0_portfolio_name");
    public static final By addAdditionalPortfolios_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_portfolios_button");
    public static final By investmentFundOption_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_1");
    public static final By additionalPortfolioName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/asset_new_portfolio_name_input");
    public static final By successText = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    public static final By newPortfolio_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_portfolios_button");
    public static final By AddCash_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/pressable_item");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By scrollHPortfolios = By.xpath("(//android.widget.HorizontalScrollView)[3]");


    /// Actions ///
    @Step("subscribe in Investment Funds")
    public InvestmentFundsPage SubscribeInInvestmentFunds() throws InterruptedException {
        Thread.sleep(1000);
        clickSkip();
        driver.element().verifyThat(InvestmentFunds_Btn).exists().perform();
        driver.element().click(InvestmentFunds_Btn);
        Thread.sleep(1000);
//            driver.element().touch().swipeElementIntoView(scrollV, InvFundsSubscribe_Btn, TouchActions.SwipeDirection.DOWN);
//            driver.element().touch().swipeElementIntoView(scrollHPortfolios, newPortfolio_Btn, TouchActions.SwipeDirection.LEFT);
        ReportManager.LogResult("micPass", "Click on Investment Funds Link", "Investment Funds Link Clicked Successfully");
        Thread.sleep(1000);
        driver.element().verifyThat(InvFundsSubscribe_Btn).exists().perform();
        driver.element().click(InvFundsSubscribe_Btn);
//            driver.element().click(InvFundsSubscribe_Btn);
        ReportManager.LogResult("micPass", "Click on Investment Funds Subscribe button", "Investment Funds Subscribe btn clicked successfully");
        driver.element().click(StartTrade_Btn);
        ReportManager.LogResult("micPass", "Click on Start Trade btn", "Start Trade btn Clicked Successfully");
        driver.element().click(PortfolioName_IN);
        driver.element().type(PortfolioName_IN, "AutoInvestment");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
        driver.element().verifyThat(InvstNext_Btn).exists().perform();
        driver.element().click(InvstNext_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
        driver.element().click(InvstSubmit_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Submit btn", "Submit btn clicked Successfully");
        Thread.sleep(2000);
        driver.element().click(goToHome_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Go to home btn", "Go to home btn clicked Successfully");
//            } else {
//                ReportManager.LogResult("micFail", "There is a error", "Error");
//            }

//            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(535, 2078)).perform();
//            BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Create Additional portfolio in Investment Funds Market")
    public InvestmentFundsPage CreatePortfolioInInvestmentFunds() throws InterruptedException {
            clickSkip();
            Thread.sleep(1000);
            driver.element().verifyThat(InvestmentFunds_Btn).exists().perform();
            driver.element().click(InvestmentFunds_Btn);
//            driver.element().touch().swipeElementIntoView(scrollV, AddCash_Btn, TouchActions.SwipeDirection.DOWN);
//            Thread.sleep(1000);
//            driver.element().touch().swipeElementIntoView(scrollHPortfolios, newPortfolio_Btn, TouchActions.SwipeDirection.LEFT);
            Thread.sleep(1000);
            driver.element().verifyThat(addAdditionalPortfolios_Btn).exists().perform();
            driver.touch().tap(addAdditionalPortfolios_Btn);
            Report.ReportManager.LogResult("micPass", "Swipe to add portfolio btn", "swiped done Successfully");
            Report.ReportManager.LogResult("micPass", "Click on add Portfolio", "Add Portfolio clicked Successfully");
            driver.element().verifyThat(investmentFundOption_Btn).exists().perform();
            driver.element().click(investmentFundOption_Btn);
            Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
            driver.element().click(additionalPortfolioName_IN).type(additionalPortfolioName_IN, "AdditionalPortfolio");
            utils.clickOnReturnKey(driver);
            Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
            driver.element().click(InvstNext_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
            driver.element().verifyThat(successText).exists().perform();
            Report.ReportManager.LogResult("micPass", "Verify the success message", "success message verified Successfully");
            driver.element().click(goToHome_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Go to home btn", "Go to home btn clicked Successfully");

        return this;
    }

}
