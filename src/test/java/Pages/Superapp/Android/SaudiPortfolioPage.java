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
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.time.Duration;
import java.util.Random;


public class SaudiPortfolioPage {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SaudiPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///
    private final By arbAccountsCard = By.id("com.alrajhicapital:id/source_card_arb_account");
    private final By firstArbAccount = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/transfer_option_0\"])[1]");
    private final By saudiPortfoliosCard = By.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By newPortfolio_ABTN = AppiumBy.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");

    public static final By threeDotBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");

    private By saudiPortfolioList(int index) {
        return By.id("com.alrajhicapital:id/home_sm_portfolio_card_" + String.valueOf(index));

    }

    private By downLoadOptionList(int index) {
        return AppiumBy.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    public final By sm_Portfoilo1 = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0");

    public final By gotItBtn = By.xpath("//android.widget.TextView[@text='Got it!']");
    public final By downloadPortfolioDetails = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_6");
    public final By addHoldingsToWatchList = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_2");
    public final By tradableRights = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_4");
    public final By createWatchList = By.id("com.alrajhicapital:id/add_stocks_select_watchlist_sheet_create_watchlist_button");
    public final By watchListNameInput = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    public final By addNewWatchListNameBtn = By.id("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button");
    public final By stock_1030 = By.id("com.alrajhicapital:id/edit_stock_row_update_starRIBL");
    public final By stock_1040 = By.id("com.alrajhicapital:id/edit_stock_row_update_starBJAZ");
    public final By addToWatchListBtn = By.id("com.alrajhicapital:id/add_stocks_to_watchlist_button");
    String WatchListName = "AutoTestWatchList0" + Integer.toString(new Random().nextInt(10));
    public final By exceedLimitFeedback = By.id("com.alrajhicapital:id/feedback_sheet_title");

    public static final By skipButton = By.id("com.alrajhicapital:id/skip");

    public final By discoverTab = By.xpath("//android.widget.TextView[@text='Discover']");

    //  public final By myPortfolios = By.xpath("//android.widget.TextView[@text='My Portfolios']");

    public final By myPortfolios = By.id("com.alrajhicapital:id/sm_my_portfolios");

    public final By portfolio = By.id("com.alrajhicapital:id/home_portfolio_card_view_0");

    public final By sharePortfolioDetail = By.xpath("//android.widget.TextView[@text='Share Portfolio Details']");

    public final By excelFile = By.xpath("//android.widget.TextView[@text='Excel File']");

    public final By saudiMarketTab = By.id("com.alrajhicapital:id/sm_pill");
    public final By doneBtn = By.id("com.alrajhicapital:id/add_stocks_to_watchlist_button");
    public final By newNamePortfolio = AppiumBy.id("com.alrajhicapital:id/view_item");
    public final By renamePortfolio = By.xpath("//android.widget.TextView[@text='Rename Portfolio']");

    public final By scroll = By.xpath("//android.widget.ScrollView");
    public final By sell = By.xpath("(//android.widget.TextView[@text='Sell'])[1]");
    public final By buy = By.xpath("(//android.widget.TextView[@text='Buy'])[1]");
    public final By basket = By.xpath(("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade_pad_basket_button\"])[1]"));
    public final By reporting = By.id("com.alrajhicapital:id/reporting");
    public static final By sM_Portfolio = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0");
    public static final By infoIcon = By.id("com.alrajhicapital:id/info_icon");
    private final static By addCash = By.id("com.alrajhicapital:id/button_0");
    private final static By applyFinance = By.id("com.alrajhicapital:id/button_2");
    private final static By transfer = By.id("com.alrajhicapital:id/button_1");
    private final static By more = By.id("com.alrajhicapital:id/button_3");
   private final static By cancelBtn=By.id("com.alrajhicapital:id/btn_cancel");

    private final By showDetails_SM = By.id("com.alrajhicapital:id/sm_portfolio_summary_card__view_more_less_button_text");
    private final By totalPortfolioAmount = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"318,893.51\"]");
    private final By totalCash = By.id("com.alrajhicapital:id/portfolio_summary_card_value_1");
    private final By marketValue = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"245,978.04\"]");

    private final By totalPortfolios_trader = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"48,888.30\"]");
    private final By marketValue_trader = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"8.58 ﷼\"]");
    private final By totalCash_trader = By.xpath("(//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\"])[12]");
    private final By sharesConcentration = By.id("com.alrajhicapital:id/lms_shares_pdf_press");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");


    /// actions///

    @Step("select saudi portfolio")
    public SaudiPortfolioPage selectSaudiPortfolio(int index) throws InterruptedException {
        utils.MoveToByCoordinates(driver, 908, 1682, 932, 259);
        //driver.element().verifyThat(saudiPortfoliosCard).exists().perform();
        driver.touch().tap(saudiPortfolioList(index));
        return this;
    }

    @Step("Click on add cash button")
    public SaudiPortfolioPage clickOnAddCashBtnIOS() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(89, 440)).perform();
        return this;
    }

    @Step("click on  discover tab")
    public SaudiPortfolioPage clickOnDiscoverTab() {
        driver.touch().tap(discoverTab);
        Report.ReportManager.LogResult("micPass", "click on discover tab", "discover tab clicked Successfully");
        return this;
    }

    @Step("click on  Reporting tab")
    public SaudiPortfolioPage clickOnReporting() {
        driver.touch().tap(reporting);
        Report.ReportManager.LogResult("micPass", "click on Reporting", "Reporting clicked Successfully");
        return this;
    }

    @Step("click on  rename portfolio")
    public SaudiPortfolioPage clickOnRenamePortfolio() {
        driver.touch().tap(renamePortfolio);
        Report.ReportManager.LogResult("micPass", "click on rename portfolio", "rename portfolio clicked Successfully");
        return this;
    }

    @Step("click and Enter new name")
    public SaudiPortfolioPage clickOnNewNamePortfolio() {
        driver.touch().tap(newNamePortfolio);
        Report.ReportManager.LogResult("micPass", "click on new name portfolio", "new name portfolio clicked Successfully");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("@Abc").perform();
        return this;
    }

    @Step("click on saudi market tab")
    public SaudiPortfolioPage clickOnSaudiMarketTab() {
        driver.touch().tap(saudiMarketTab);
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on Excel file")
    public SaudiPortfolioPage clickOnExcelFile() {
        driver.touch().tap(excelFile);
        Report.ReportManager.LogResult("micPass", "click on excel file", "Excel file clicked Successfully");
        return this;
    }

    @Step("click on share portfolio details")
    public SaudiPortfolioPage clickOnSharePortfolioDetails() {
        driver.touch().tap(sharePortfolioDetail);
        Report.ReportManager.LogResult("micPass", "click on discover tashare portfolio details", "share portfolio details clicked Successfully");
        return this;
    }

    @Step("click on  My Portfolio tab")
    public SaudiPortfolioPage clickOnMyPortfolios() {
        //  driver.touch().tap(gotItBtn);
        driver.touch().tap(myPortfolios);
        Report.ReportManager.LogResult("micPass", "click on my portfolios", "My portfolios clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("click on Got it btn")
    public SaudiPortfolioPage clickOnGotItBtn() {
        driver.touch().tap(gotItBtn);
        Report.ReportManager.LogResult("micPass", "click on Got it btn", "My portfolios clicked Successfully");
        return this;
    }

    @Step("click on Portfolio card")
    public SaudiPortfolioPage clickOnPortfolio() {
        // driver.element().scrollToElement(portfolio);
      /*  int endPoint = 865;
        int width = 284;
        int startPoint = 1415;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

*/
        driver.touch().tap(portfolio);
        Report.ReportManager.LogResult("micPass", "click on portfolio", "portfolio clicked Successfully");
        return this;
    }

    @Step("Click on transfer button")
    public SaudiPortfolioPage clickOnTransferBtnIOS() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(340, 440)).perform();
        return this;
    }

    @Step("Click on withdraw button")
    public SaudiPortfolioPage clickOnWithdrawBtnIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(220, 480))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
        return this;
    }

    @Step("select ARB Account")
    public SaudiPortfolioPage selectArbAccountsCard() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard);
        Report.ReportManager.LogResult("micPass", "select ARB accounts Card", "ARB Accounts Card selected Successfully");
        return this;
    }

    @Step("select ARB Account")
    public SaudiPortfolioPage selectArbAccount() {
        driver.touch().tap(firstArbAccount);
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("click on three dot button")
    public SaudiPortfolioPage clickOnThreeDotBtn() {
        //driver.touch().tap(threeDotBtn);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(973, 135)).perform();
        Report.ReportManager.LogResult("micPass", "click on three dot button", "three dot button clicked Successfully");
        return this;
    }

    public SaudiPortfolioPage clcikthreeDotbutton() {
        try {
            driver.element().click(threeDotBtn);
            BaseTest.executionStatus = "Success";
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage selectDownloadOption(int index) {
        try {
            driver.element().verifyThat(downloadPortfolioDetails).exists().perform();
            driver.touch().tap(downloadPortfolioDetails).tap(downLoadOptionList(index));
            ReportManager.LogResult("micPass", "click Download Portfolio Link And Select Download option", "Clicked Portfolio Download option and selected the downlaod option Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage selectPortfolio() {
        try {
            driver.element().click(sm_Portfoilo1);
            ReportManager.LogResult("micPass", "Click Saudi Market Portfolio", "Clicked Saudi Market Portfolio");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage selectAddHoldingsWatchList() {
        try {
            driver.element().click(addHoldingsToWatchList);
            ReportManager.LogResult("micPass", "click addHoldingsToWatchList", "Clicked addHoldingsToWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage clickCreateANewWatchList() {
        try {
            driver.element().click(createWatchList);
            ReportManager.LogResult("micPass", "click createWatchList", "Clicked createWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage selectTradableRights() {
        try {
            driver.element().click(tradableRights);
            ReportManager.LogResult("micPass", "click addHoldingsToWatchList", "Clicked addHoldingsToWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage enterWatchListName() {
        try {
            driver.element().click(watchListNameInput);
            driver.element().type(watchListNameInput, WatchListName);
            ReportManager.LogResult("micPass", "Enter Watch List name", "Entered Watch List Name Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage clickAddWatchListBtn() {
        try {
            driver.element().click(addNewWatchListNameBtn);
            ReportManager.LogResult("micPass", "click addNewWatchListNameBtn", "Clicked addNewWatchListNameBtn Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage clickAddStocksToWatchList() {
        try {
            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(543, 2071)).perform();
            ReportManager.LogResult("micPass", "click Add Stock to Watch List ", "Clicked Add Stock to Watch List  Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage selectStock_WatchList() {
        try {
            driver.element().click(stock_1030);
            Thread.sleep(2000);
            driver.element().click(stock_1040);
            ReportManager.LogResult("micPass", "Select Stock to Watch List", "Selected Watch List Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage click_AddToWatchListBtn() {
        try {
            driver.element().click(addToWatchListBtn);
            ReportManager.LogResult("micPass", "Click Add Watch List Btn", "Clicked WatchList Button Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiPortfolioPage click_DoneBtn() {
        try {
            driver.element().click(doneBtn);
            ReportManager.LogResult("micPass", "Click Done Btn", "Clicked Done Button Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    public SaudiPortfolioPage verify_NoOfWatchListCreated() {
        try {
            final By watchlist = By.xpath("//android.view.ViewGroup[@index=\"4\"]");
            for (int i = 0; i <= 5; i++) {
                System.out.println("Current i Value - " + i);
                Thread.sleep(5000);
                Boolean elementStatus = null;
                try {
                    /*clcikthreeDotbutton();
                    selectAddHoldingsWatchList();
                    driver.element().click(createWatchList);
                    driver.element().click(watchListNameInput);
                    driver.element().type(watchListNameInput, WatchListName);
                    driver.element().click(addNewWatchListNameBtn);
                    new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(533, 1927)).perform();
                    Thread.sleep(5000);*/
                    elementStatus = driver.element().isElementDisplayed(exceedLimitFeedback);
                    System.out.println(elementStatus);
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatus = true;
                }
                if (!elementStatus) {
                    clcikthreeDotbutton();
                    selectAddHoldingsWatchList();
                    driver.element().click(createWatchList);
                    driver.element().click(watchListNameInput);
                    driver.element().type(watchListNameInput, WatchListName);
                    driver.element().click(addNewWatchListNameBtn);
                    new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(533, 1927)).perform();
                } else {
                    String errorMessage = null;
                    errorMessage = driver.getDriver().findElement(exceedLimitFeedback).getText();
                    Assert.assertEquals(errorMessage, "Exceed max number of items");
                    ReportManager.LogResult("micPass", "Verify the No watch List Created", "Verified the 5 watch list only Able to create");
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Add Stocks To Watch List")
    public SaudiPortfolioPage clickOnAddStocksToWatchList() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(543, 2085)).perform();

        return this;
    }

    @Step("Click On Sell Button")
    public SaudiPortfolioPage clickSellBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scroll, sell, TouchActions.SwipeDirection.UP);
        driver.element().click(sell);
        Thread.sleep(5000);
        driver.element().touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Click on Sell Button", "Clicked Sell Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on new portfolio button")
    public SaudiPortfolioPage clickOnNewPortfolioUPM() throws InterruptedException {

        driver.element().verifyThat(newPortfolio_ABTN).exists().perform();
        driver.element().click(newPortfolio_ABTN);

        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "Clicked Successfully");
        return this;
    }

    @Step("Select Sauid Market First Portfolio")
    public SaudiPortfolioPage SM_selectPortfolio() {
        driver.element().click(sM_Portfolio);
        Report.ReportManager.LogResult("micPass", "Select Saudi Portfolio", "Selected Saudi Portfolio Successful");
        return this;
    }

    @Step("Verify Saudi Market Portfolio")
    public SaudiPortfolioPage verifySaudiMarketPortfolioDetails() {
        try {
            driver.verifyThat().element(addCash).exists().perform();
            ReportManager.LogResult("micPass", "Verify_DisplayTheAddCash", "Displayed Successfull");
            driver.verifyThat().element(transfer).exists().perform();
            ReportManager.LogResult("micPass", "Verify_DisplayTheTransferButton", "Displayed Successfull");
            driver.verifyThat().element(applyFinance).exists().perform();
            ReportManager.LogResult("micPass", "Verify_DisplayTheAddCash", "Displayed Successfull");
            driver.verifyThat().element(more).exists().perform();
            driver.element().click(more);
            driver.element().click(cancelBtn);
            new TopBar(driver).clickOnBackBtn();
            ReportManager.LogResult("micPass", "Verify_DisplayTheTransferButton", "Displayed Successfull");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySaudiMarketPortfolioDetails", "Error on verifySaudiMarketPortfolioDetails ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click on Show Details Btn")
    public SaudiPortfolioPage clickOnShowDetails() {
        driver.element().verifyThat(showDetails_SM).exists().perform();
        driver.element().click(showDetails_SM);
        ReportManager.LogResult("micPass", "Click on Show Details Btn", "Clicked successfully");
        return this;
    }

    @Step("Verify Portfolio value")
    public SaudiPortfolioPage totalPortfolioCalculation() {
        driver.element().verifyThat(totalPortfolioAmount).exists().perform();
        String totalPortfolioText = driver.element().getText(totalPortfolioAmount);
        String totalCashText = driver.element().getText(totalCash);
        String marketValueText = driver.element().getText(marketValue);

        double totalPortfolio = Double.parseDouble(totalPortfolioText.replaceAll("[^\\d.]", ""));
        double totalCash = Double.parseDouble(totalCashText.replaceAll("[^\\d.]", ""));
        double marketValue = Double.parseDouble(marketValueText.replaceAll("[^\\d.]", ""));

        double expectedTotalPortfolio = totalCash + marketValue;

        junit.framework.Assert.assertEquals("Values do not match!", totalPortfolio, expectedTotalPortfolio, 0.01);

        ReportManager.LogResult("micPass", "Verify total amount calculation", "Verified successfully");
        return this;
    }

    @Step("Verify Portfolio value Trader Mode")
    public SaudiPortfolioPage totalPortfolioCalculationTrader() {
        driver.element().verifyThat(totalPortfolios_trader).exists().perform();
        String totalPortfolioText = driver.element().getText(totalPortfolios_trader);
        String totalCashText = driver.element().getText(totalCash_trader);
        String marketValueText = driver.element().getText(marketValue_trader);

        double totalPortfolio = Double.parseDouble(totalPortfolioText.replaceAll("[^\\d.]", ""));
        double totalCash = Double.parseDouble(totalCashText.replaceAll("[^\\d.]", ""));
        double marketValue = Double.parseDouble(marketValueText.replaceAll("[^\\d.]", ""));

        double expectedTotalPortfolio = totalCash + marketValue;

        junit.framework.Assert.assertEquals("Values do not match!", totalPortfolio, expectedTotalPortfolio, 0.01);

        ReportManager.LogResult("micPass", "Verify total amount calculation", "Verified successfully");
        return this;
    }

    @Step("verify Shares Concentration Btn")
    public SaudiPortfolioPage verifySharesConcentrationBtn() {
        driver.touch().performTouchAction().swipeElementIntoView(scrollView, sharesConcentration, TouchActions.SwipeDirection.DOWN);
        driver.element().verifyThat(sharesConcentration).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify Shares Concentration Btn", "Verified Successfully");
        return this;
    }
}
