package Pages.UPM.Android;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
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
    public static final By InvestmentFunds_Btn = By.id("com.alrajhicapital:id/if_pill");
    public static final By InvFundsSubscribe_Btn = By.id("com.alrajhicapital:id/subscribe_button_if");
    public static final By StartTrade_Btn = By.id("com.alrajhicapital:id/subscribe_start_trade");
    public static final By PortfolioName_IN = By.id("com.alrajhicapital:id/-");
    public static final By InvstNext_Btn = By.id("com.alrajhicapital:id/next");
    public static final By InvstSubmit_Btn = By.id("com.alrajhicapital:id/submit");
    public static final By goToHome_Btn = By.id("com.alrajhicapital:id/feedback_secondary_button_two");
    public static final By Target = By.id("com.alrajhicapital:id/home_if_portfolio_card_0_portfolio_name");
    public static final By addAdditionalPortfolios_Btn = By.id("com.alrajhicapital:id/add_portfolios_button");
    public static final By investmentFundOption_Btn = By.id("com.alrajhicapital:id/select_market_modal_option_0");
    public static final By additionalPortfolioName_IN = By.id("com.alrajhicapital:id/asset_new_portfolio_name_input");
    public static final By successText = By.id("com.alrajhicapital:id/title_text");
    public static final By newPortfolio_Btn = By.id("com.alrajhicapital:id/add_portfolios_button");
    public static final By AddCash_Btn = By.id("com.alrajhicapital:id/pressable_item");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By scrollHPortfolios = By.xpath("(//android.widget.HorizontalScrollView)[3]");


    /// Actions ///
    @Step("subscribe in Investment Funds")
    public InvestmentFundsPage SubscribeInInvestmentFunds() throws InterruptedException {

//            Report.ReportManager.clickSkip();
            utils.tapByLocation(driver,408,1307);
            driver.element().verifyThat(InvestmentFunds_Btn).exists().perform();
            driver.element().click(InvestmentFunds_Btn);
            Thread.sleep(1000);
            boolean InvFundsSubscribStatus ;
            try {
                InvFundsSubscribStatus = driver.getDriver().findElement(InvFundsSubscribe_Btn).isDisplayed();
            }
            catch (Exception e)
            {
                InvFundsSubscribStatus = false;
            }
            if (!InvFundsSubscribStatus) {
                utils.MoveToByCoordinates(driver, 555, 1933, 547, 1394);
            }
//            driver.element().touch().swipeElementIntoView(scrollV, InvFundsSubscribe_Btn, TouchActions.SwipeDirection.DOWN);
//            driver.element().touch().swipeElementIntoView(scrollHPortfolios, newPortfolio_Btn, TouchActions.SwipeDirection.LEFT);
            ReportManager.LogResult("micPass", "Click on Investment Funds Link", "Investment Funds Link Clicked Successfully");
            driver.element().verifyThat(InvFundsSubscribe_Btn).exists().perform();
            driver.element().click(InvFundsSubscribe_Btn);
//            driver.element().click(InvFundsSubscribe_Btn);
            ReportManager.LogResult("micPass", "Click on Investment Funds Subscribe button", "Investment Funds Subscribe btn clicked successfully");
            driver.element().click(StartTrade_Btn);
            ReportManager.LogResult("micPass", "Click on Start Trade btn", "Start Trade btn Clicked Successfully");
            driver.element().click(PortfolioName_IN);
            driver.element().type(PortfolioName_IN, "AutoInvestment");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
            driver.element().verifyThat(InvstNext_Btn).exists().perform();
            driver.element().click(InvstNext_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
            driver.element().click(InvstSubmit_Btn);
            driver.element().verifyThat(successText).text().equalsIgnoringCaseSensitivity("Success");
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

//            clickSkip();
            Thread.sleep(1000);
            driver.element().verifyThat(InvestmentFunds_Btn).exists().perform();
            driver.element().click(InvestmentFunds_Btn);
            utils.MoveToByCoordinates(driver,830,1160,94,1232);
//            driver.element().touch().swipeElementIntoView(scrollV, AddCash_Btn, TouchActions.SwipeDirection.DOWN);
//            Thread.sleep(1000);
//            driver.element().touch().swipeElementIntoView(scrollHPortfolios, newPortfolio_Btn, TouchActions.SwipeDirection.LEFT);
//            Thread.sleep(1000);
            driver.element().verifyThat(addAdditionalPortfolios_Btn).exists().perform();
            driver.touch().tap(addAdditionalPortfolios_Btn);
            Report.ReportManager.LogResult("micPass", "Swipe to add portfolio btn", "swiped done Successfully");
            Report.ReportManager.LogResult("micPass", "Click on add Portfolio", "Add Portfolio clicked Successfully");
         driver.element().verifyThat(investmentFundOption_Btn).exists().perform();
            driver.element().click(investmentFundOption_Btn);
            Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
            driver.element().click(additionalPortfolioName_IN).type(additionalPortfolioName_IN, "AdditionalPortfolio");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
            driver.element().click(InvstNext_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
            driver.element().verifyThat(successText).text().contains("successfully");

            Report.ReportManager.LogResult("micPass", "Verify the success message", "success message verified Successfully");
            driver.element().click(goToHome_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Go to home btn", "Go to home btn clicked Successfully");
        return this;
    }

}
