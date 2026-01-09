package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class Product_Saudi_Market {
    public SHAFT.GUI.WebDriver driver;

    public Product_Saudi_Market(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    static final By productMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    static final By saudiMarket_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_0");
    static final By subscribeBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/subscribe']");
    static final By refresh = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/sm_summary_card_refresh_button\"]");
    static final By portfoliosAllocation = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_summary_card_portfolio_allocation_view_all_button");

    static final By showMoreBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_summary_card_show_more_less_button']");
    static final By addCash = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash");
    static final By withdrwa = AppiumBy.accessibilityId("com.alrajhicapital:id/withdraw");
    static final By tasiMarket = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_market_indices_pill_0']");
    static final By nomucMArket = By.xpath(
            "//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_market_indices_pill_1']");
    static final By sukukMarket = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_market_indices_pill_2']");
    static final By indiciesMarket = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_market_indices_pill_2']");
    static final By commoditiesMarket = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/sm_market_indices_pill_4']");

public void saudi_Market()
{
    try{
//driver.element().click(productMenu);
  //      ReportManager.LogResult("micPass","click on Product menu Btn","scucessfully clicked on Product Menu Btn");
        driver.element().click(saudiMarket_Menu);
       ReportManager.LogResult("micPass","click on saudi Market","successfuly clicked on saudi Market");
       driver.element().click(portfoliosAllocation);
        ReportManager.LogResult("micPass","click on portfoliosAllocation Section"," successfully clicked on portfolios");
    } catch (Exception e) {
       ReportManager.LogResult("micFail"," Verify the saudi Market Menu"," Not verfiy the saudi Market");
    e.printStackTrace();
    }
}
}

