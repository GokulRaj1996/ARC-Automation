package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class SukukOrderPage {

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SukukOrderPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By got_it = By.id("com.alrajhicapital:id/Got_it");
    //public static final By settings = By.id("com.alrajhicapital:id/discover_settings");


    //public static final By saudi_market=By.xpath("(//android.widget.TextView[@text=\"Saudi Market\"])[2]");
    //public static final By trade_under_saudi=By.xpath("//android.widget.TextView[@text=\"Trade\"]");
    public static final By Explore_stock_text_under_saudi_markt = By.id("com.alrajhicapital:id/sm_explore_market");
    public static final By skip_button = By.id("com.alrajhicapital:id/skip");
    //	public static final By sukuk_tab=By.xpath("//android.widget.TextView[@text=\"SUKUK\"]");
    public static final By search_field = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public static final By stock_after_search = By.id("com.alrajhicapital:id/stock_row_press1");
    public static final By buy_tab = By.id("com.alrajhicapital:id/overview_action_1");
    public static final By amount_field_sukuk = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By limit_price = By.id("com.alrajhicapital:id/trade_pad_price_input");
    //	public static final By place_order=By.xpath("//android.widget.TextView[@text=\"Place Order\"]");
    public static final By Buy_order = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By confirm_button = By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    public static final By filter = By.id("com.alrajhicapital:id/filter_search_pill_0");
    public static final By click_anywhere = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Notional Amount \"]");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text='Order successfully placed']");
    public static final By btnOK = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By TASI = By.id("com.alrajhicapital:id/pills_picker_2");
    public static final By Sukuk = By.id("com.alrajhicapital:id/pills_picker_4");
    public void place_sukuk() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micpass", "Discover_icon", "discover_icon is clicked");
            ReportManager.clickGotit();


            new DiscoverPage(driver).clickOnExploreSaudiStocks();

            utils.waitForElementToPresent(driver,search_field,5);
            driver.element().click(search_field).typeAppend(search_field, "5252");
            ReportManager.LogResult("micPass", "Search Field", "Stock is typed");
//			Thread.sleep(5000);
            driver.element().touch().hideNativeKeyboard();
            //  Thread.sleep(2000);
            //driver.element().click(filter);
            utils.waitForElementToPresent(driver,stock_after_search,5);
            driver.element().click(stock_after_search);
            ReportManager.LogResult("micPass", "Stock after search  ", "Stock after search is clicked");
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver,buy_tab,5);
            driver.element().click(buy_tab);
            ReportManager.LogResult("micPass", "Buy tab ", "Buy Tab is clicked");
//			Thread.sleep(5000);
            // driver.element().click(click_anywhere);
            driver.element().typeAppend(amount_field_sukuk, "1000");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Amount Field", "Amount is typed");
            driver.element().click(limit_price).clear(limit_price);
            driver.element().click(limit_price).typeAppend(limit_price, "200");
            ReportManager.LogResult("micPass", "Limit Price", "Limit Price is typed");
            driver.element().touch().hideNativeKeyboard();
            //  Thread.sleep(4000);
            utils.waitForElementToPresent(driver,Buy_order,5);
            driver.element().click(Buy_order);
            BaseTest.executionStatus="Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Place Sukuk Order", "errror in Place sukuk order /n" + e.getMessage());
            e.printStackTrace();


        }


    }
}
