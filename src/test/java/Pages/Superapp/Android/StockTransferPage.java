package Pages.Superapp.Android;
import Helper.utils;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class StockTransferPage {

    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StockTransferPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discoverMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])[2]");
    public static final By holdingTransfer = By.id("com.alrajhicapital:id/sm_holdings_transfer");
    public static final By portfolioDropdown = By.id("com.alrajhicapital:id/stock_transfer_select_from_portfolio_dropdown");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/options_sheet_item_0");
    //public static final By selectStock=By.xpath("//android.widget.TextView[@text=\"Al Rajhi - 1120\"]");
    public static final By selectStock = By.xpath("//android.view.ViewGroup[@content-desc=\"Button\" and @resource-id=\"com.alrajhicapital:id/stock_transfer_select_holding_card_0\"]");
    public static final By nextBTN = By.id("com.alrajhicapital:id/stock_transfer_next_button_step_one");
    public static final By noofStock = By.id("com.alrajhicapital:id/stock_transfer_quantity_input");
    public static final By nextStep2BTN = By.id("com.alrajhicapital:id/stock_transfer_next_button_step_two");
    public static final By selectTransferPortfolio = By.id("com.alrajhicapital:id/stock_transfer_select_to_portfolio_1");
    public static final By transferBTN = By.id("com.alrajhicapital:id/stock_transfer_transfer_button_step_three");
    public static final By confirmBtn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text=\"Successfully Transferred\"]");
    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By OKBtn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");

    public static final By BasketStatus = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"]/android.widget.TextView[@content-desc=\"text_press\" and @text=\"TestBasketAuto1\"]/../../android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.TextView");
    public static final By leftMenu = By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Home\"]");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By swipeLeft = By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/swiper_swipeable_item_0\"])[2]");
    //public static final By DeleteBasket=By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Delete\"]");
    public static final By DeleteBasket = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/swiper_left_actions_0\"])[1]");
    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    public static final By BSName = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"TestBasketAuto1\"]");

    public StockTransferPage selectPortfolio() {

        driver.element().click(portfolioDropdown);
        ReportManager.LogResult("micPass", "Click Portfolio Drop Down", "Portfolio Drop Down Clicked Sucessfully");
        //Thread.sleep(2000);
        utils.waitForElementToPresent(driver, selectPortfolio, 5);
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select Portfolio", "Portfolio Selected Sucessfully");

        return this;
    }

    public StockTransferPage selectStock() {

        driver.element().click(selectStock);
        ReportManager.LogResult("micPass", "Select Stock", "Stock Selected Sucessfully");
        return this;
    }

    public StockTransferPage clickOnNextBtn() {
        driver.element().click(nextBTN);
        ReportManager.LogResult("micPass", "Click on Next Button", "Next Button Clicked Sucessfully");

        return this;
    }

    public StockTransferPage enterStock(int NoOfStocks) {

        driver.element().type(noofStock, String.valueOf(NoOfStocks));
        driver.touch().hideNativeKeyboard();
        //driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
        ReportManager.LogResult("micPass", "Enter the No of Stocks to Transfer", "5 Stocks Entered as No of Stocks to Transfer");
        return this;
    }

    public StockTransferPage clickOnNextStep2Btn() {
        driver.element().click(nextStep2BTN);
        ReportManager.LogResult("micPass", "Click on Next Button", "Next Button Clicked Sucessfully");

        return this;
    }

    public StockTransferPage selectTransferPortfolio() {
        driver.element().click(selectTransferPortfolio);
        ReportManager.LogResult("micPass", "Select Transfer Portfolio", "Transfer Portfolio Selected Successfully");

        return this;
    }

    public StockTransferPage clickOnTransfer() {
        driver.element().click(transferBTN);
        ReportManager.LogResult("micPass", "Click on Transfer Button", "Transfer Button Clicked Successfully");
        return this;
    }

    public StockTransferPage clickOnConfirm() {
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass", "Click on Transfer Stocks to Portfolio Button", "Transfer Stocks to Portfolio Button Clicked Successfully");
        //Thread.sleep(5000);
        return this;
    }

    public StockTransferPage validateFeedback() {
        utils.waitForElementToPresent(driver, successMessage, 5);
        boolean elementstus = driver.element().isElementDisplayed(successMessage);
        if (elementstus == true) {
            ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            //ReportManager.navigatetoHome();
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("misFail", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
        }
        return this;
    }
}
