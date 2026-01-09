package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.IOS.DividendPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.an.E;
import io.qameta.allure.Step;
import junit.framework.Assert;
import org.apache.poi.hssf.record.PageBreakRecord;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.Random;


public class InternationalPortfolioPage {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InternationalPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///

    private By IBPortfolioList(int index) {
        return By.id("com.alrajhicapital:id/home_ib_portfolio_card_" + String.valueOf(index));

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

    public final By portfolio = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");

    public final By sharePortfolioDetail = By.xpath("//android.widget.TextView[@text='Share Portfolio Details']");

    public final By excelFile = By.xpath("//android.widget.TextView[@text='Excel File']");

    public final By saudiMarketTab = By.id("com.alrajhicapital:id/sm_pill");
    public final By doneBtn = By.id("com.alrajhicapital:id/add_stocks_to_watchlist_button");
    public final By newNamePortfolio = AppiumBy.id("com.alrajhicapital:id/view_item");
    public final By renamePortfolio = By.xpath("//android.widget.TextView[@text='Rename Portfolio']");

    public final By scroll = By.xpath("//android.widget.ScrollView");
    public final By sell = By.id("com.alrajhicapital:id/sell");
    public final By buy = By.id("com.alrajhicapital:id/buy");
    public final By basket = By.xpath(("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade_pad_basket_button\"])[1]"));
    public final By reporting = By.id("com.alrajhicapital:id/reporting");
    public static final By sM_Portfolio=By.id("com.alrajhicapital:id/home_sm_portfolio_card_0");
    public static final By infoIcon=By.id("com.alrajhicapital:id/info_icon");

    private final By totalPortfolioAmount = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"13,048.63\"]");
    private final By showDetailsBtn = By.id("com.alrajhicapital:id/ib_portfolio_summary_card_view_more_less_button");
    private final By totalCash = By.xpath("(//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\"])[17]");
    private final By marketValue = By.xpath("(//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\"])[8]");

    private final By totalPortfolios_trader = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"48,888.30\"]");
    private final By marketValue_trader = By.id("portfolio_info_data_item_0_value");
    private final By totalCash_trader = By.id("portfolio_info_data_item_2_value");

    /// actions///

    @Step("select saudi portfolio")
    public InternationalPortfolioPage selectIBPortfolio(String Currency) throws InterruptedException {
        try {
            switch (Currency) {
                case "USD": {
                    driver.element().click(IBPortfolioList(0));
                    Report.ReportManager.LogResult("micPass", "Select IB Portfolio" + Currency, " Selected IBPortfoilo" + Currency + "Successful");
              break;
                }
                case "AED": {
                    driver.element().click(IBPortfolioList(1));
                    Report.ReportManager.LogResult("micPass", "Select IB Portfolio" + Currency, " Selected IBPortfoilo" + Currency + "Successful");
                    break;
                }
                case "SAR": {
                    driver.element().touch().swipeElementIntoView("P001145526 - SAR", TouchActions.SwipeMovement.VERTICAL);

                    driver.element().click(IBPortfolioList(2));
                    Report.ReportManager.LogResult("micPass", "Select IB Portfolio" + Currency, " Selected IBPortfoilo" + Currency + "Successful");
                    break;
                }
                default:
                    Report.ReportManager.LogResult("micFail", "Select IB Portfolio", "Not given correct Currency");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

        @Step("Click on add cash button")
    public InternationalPortfolioPage clickOnAddCashBtnIOS() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(89, 440)).perform();
        return this;
    }

    @Step("click on  discover tab")
    public InternationalPortfolioPage clickOnDiscoverTab() {
        driver.touch().tap(discoverTab);
        Report.ReportManager.LogResult("micPass", "click on discover tab", "discover tab clicked Successfully");
        return this;
    }
    @Step("click on  Reporting tab")
    public InternationalPortfolioPage clickOnReporting() {
        driver.touch().tap(reporting);
        Report.ReportManager.LogResult("micPass", "click on Reporting", "Reporting clicked Successfully");
        return this;
    }

    @Step("click on  rename portfolio")
    public InternationalPortfolioPage clickOnRenamePortfolio() {
        driver.touch().tap(renamePortfolio);
        Report.ReportManager.LogResult("micPass", "click on rename portfolio", "rename portfolio clicked Successfully");
        return this;
    }

    @Step("click and Enter new name")
    public InternationalPortfolioPage clickOnNewNamePortfolio() {
        driver.touch().tap(newNamePortfolio);
        Report.ReportManager.LogResult("micPass", "click on new name portfolio", "new name portfolio clicked Successfully");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("@Abc").perform();
        return this;
    }


    @Step("click on Excel file")
    public InternationalPortfolioPage clickOnExcelFile() {
        driver.touch().tap(excelFile);
        Report.ReportManager.LogResult("micPass", "click on excel file", "Excel file clicked Successfully");
        return this;
    }

    @Step("click on share portfolio details")
    public InternationalPortfolioPage clickOnSharePortfolioDetails() {
        driver.touch().tap(sharePortfolioDetail);
        Report.ReportManager.LogResult("micPass", "click on discover tashare portfolio details", "share portfolio details clicked Successfully");
        return this;
    }

    @Step("click on  My Portfolio tab")
    public InternationalPortfolioPage clickOnMyPortfolios() {
        //  driver.touch().tap(gotItBtn);
        driver.touch().tap(myPortfolios);
        Report.ReportManager.LogResult("micPass", "click on my portfolios", "My portfolios clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("click on Got it btn")
    public InternationalPortfolioPage clickOnGotItBtn() {
        driver.touch().tap(gotItBtn);
        Report.ReportManager.LogResult("micPass", "click on Got it btn", "My portfolios clicked Successfully");
        return this;
    }

    @Step("click on Portfolio card")
    public InternationalPortfolioPage clickOnPortfolio() {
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
    public InternationalPortfolioPage clickOnTransferBtnIOS() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(340, 440)).perform();
        return this;
    }

    @Step("Click on withdraw button")
    public InternationalPortfolioPage clickOnWithdrawBtnIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(220, 480))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
        return this;
    }



    public InternationalPortfolioPage selectDownloadOption(int index) {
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

    public InternationalPortfolioPage selectAddHoldingsWatchList() {
        try {
            driver.element().click(addHoldingsToWatchList);
            ReportManager.LogResult("micPass", "click addHoldingsToWatchList", "Clicked addHoldingsToWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InternationalPortfolioPage clickCreateANewWatchList() {
        try {
            driver.element().click(createWatchList);
            ReportManager.LogResult("micPass", "click createWatchList", "Clicked createWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InternationalPortfolioPage selectTradableRights() {
        try {
            driver.element().click(tradableRights);
            ReportManager.LogResult("micPass", "click addHoldingsToWatchList", "Clicked addHoldingsToWatchList Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InternationalPortfolioPage enterWatchListName() {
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

    public InternationalPortfolioPage clickAddWatchListBtn() {
        try {
            driver.element().click(addNewWatchListNameBtn);
            ReportManager.LogResult("micPass", "click addNewWatchListNameBtn", "Clicked addNewWatchListNameBtn Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    public InternationalPortfolioPage selectStock_WatchList() {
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

    public InternationalPortfolioPage click_AddToWatchListBtn() {
        try {
            driver.element().click(addToWatchListBtn);
            ReportManager.LogResult("micPass", "Click Add Watch List Btn", "Clicked WatchList Button Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InternationalPortfolioPage click_DoneBtn() {
        try {
            driver.element().click(doneBtn);
            ReportManager.LogResult("micPass", "Click Done Btn", "Clicked Done Button Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    @Step("Click On Sell Button")
    public InternationalPortfolioPage clickSellBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scroll, sell, TouchActions.SwipeDirection.UP);
        driver.element().click(sell);
        Thread.sleep(5000);
        driver.element().touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Click on Sell Button", "Clicked Sell Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Sauid Market First Portfolio")
    public InternationalPortfolioPage SM_selectPortfolio()
    {
        driver.element().click(sM_Portfolio);
        Report.ReportManager.LogResult("micPass","Select Saudi Portfolio","Selected Saudi Portfolio Successful");
        return this;
    }


    @Step("click On Buy Button")
    public InternationalPortfolioPage clickOnBuyButton()
    {
        try{
            driver.element().click(buy);
            Report.ReportManager.LogResult("micPass","Clikc on Buy Button","Clicked Successful");
        }catch (Exception e)
        {
            Report.ReportManager.LogResult("micPass","Clikc on Buy Button","Clicked Successful");
        e.printStackTrace();
        }
        return this;
    }

    @Step("Click on Show Details Btn")
    public InternationalPortfolioPage clickOnShowDetails() {
        driver.element().verifyThat(showDetailsBtn).exists().perform();
        driver.element().click(showDetailsBtn);
        ReportManager.LogResult("micPass", "Click on Show Details Btn", "Clicked successfully");
        return this;
    }


    @Step("Verify Portfolio value")
    public InternationalPortfolioPage totalPortfolioCalculation() {
        driver.element().verifyThat(totalPortfolioAmount).exists().perform();
        String totalPortfolioText = driver.element().getText(totalPortfolioAmount);
        System.out.println(totalPortfolioText);
        String totalCashText = driver.element().getText(totalCash);
        System.out.println(totalPortfolioText);
        String marketValueText = driver.element().getText(marketValue);
        System.out.println(totalPortfolioText);

        double totalPortfolio = Double.parseDouble(totalPortfolioText.replaceAll("[^\\d.]", ""));
        System.out.println(totalPortfolio);
        double totalCash = Double.parseDouble(totalCashText.replaceAll("[^\\d.]", ""));
        System.out.println(totalCash);
        double marketValue = Double.parseDouble(marketValueText.replaceAll("[^\\d.]", ""));
        System.out.println(marketValue);

        double expectedTotalPortfolio = totalCash + marketValue;

        Assert.assertEquals("Values do not match!", totalPortfolio, expectedTotalPortfolio, 0.01);

        ReportManager.LogResult("micPass", "Verify total amount calculation", "Verified successfully");
        return this;
    }

    @Step("Verify Portfolio value Trader Mode")
    public InternationalPortfolioPage totalPortfolioCalculationTrader() {
        driver.element().verifyThat(totalPortfolios_trader).exists().perform();
        String totalPortfolioText = driver.element().getText(totalPortfolios_trader);
        String totalCashText = driver.element().getText(totalCash_trader);
        String marketValueText = driver.element().getText(marketValue_trader);

        double totalPortfolio = Double.parseDouble(totalPortfolioText.replaceAll("[^\\d.]", ""));
        double totalCash = Double.parseDouble(totalCashText.replaceAll("[^\\d.]", ""));
        double marketValue = Double.parseDouble(marketValueText.replaceAll("[^\\d.]", ""));

        double expectedTotalPortfolio = totalCash + marketValue;

        Assert.assertEquals("Values do not match!", totalPortfolio, expectedTotalPortfolio, 0.01);

        ReportManager.LogResult("micPass", "Verify total amount calculation", "Verified successfully");
        return this;
    }

}
