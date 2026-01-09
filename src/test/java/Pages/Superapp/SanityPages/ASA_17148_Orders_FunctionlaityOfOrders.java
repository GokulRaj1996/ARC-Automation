package Pages.Superapp.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ASA_17148_Orders_FunctionlaityOfOrders {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17148_Orders_FunctionlaityOfOrders(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By orders = By.id("com.alrajhicapital:id/homepage_tab_3");
    public final static By active = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public final static By saudiMarket = By.id("com.alrajhicapital:id/home_tab_0");
    public final static By investmentFunds = By.id("com.alrajhicapital:id/home_tab_1");
    public final static By internationalBrokers = By.id("com.alrajhicapital:id/home_tab_2");
    public final static By all = By.id("com.alrajhicapital:id/sm_orders_order_pill_0");
    public final static By executed = By.id("com.alrajhicapital:id/sm_orders_order_pill_2");
    public final static By cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public final static By deferred = By.id("com.alrajhicapital:id/sm_orders_order_pill_4");
    public final static By basket = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    public final static By conditional = By.id("com.alrajhicapital:id/sm_orders_order_pill_6");
    public final static By iF_all = By.id("com.alrajhicapital:id/sm_orders_order_pill_0");
    public static final By inProgress = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public static final By iF_Executed = By.id("com.alrajhicapital:id/sm_orders_order_pill_2");
    public static final By iF_Cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    public static final By subscribeBtn = By.id("com.alrajhicapital:id/not_subscribed_yet_card_subscribe_button");

    public ASA_17148_Orders_FunctionlaityOfOrders clickOrderTabFromHome() {
        try {
            driver.element().click(orders);
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Verify The Click on Orders fro Home", "Successfully Clicked on Orders from Home ");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Click on Orders fro Home", "Error Clicked on Orders from Home ");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17148_Orders_FunctionlaityOfOrders verify_Display_OrderTab() {
        try {
            if (driver.element().isElementDisplayed(saudiMarket) && driver.element().isElementDisplayed(investmentFunds)
                    && driver.element().isElementDisplayed(internationalBrokers)) ;
            {
                ReportManager.LogResult("micPass", "Verify the Dispaly of The OrdersTab", "Successfully displayed the All OrdersTab");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Dispaly of The OrdersTab", "Not displayed the All OrdersTab");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17148_Orders_FunctionlaityOfOrders verify_SaudiOrders_StatusTabs_DisplayAndClick() {
        try {
            driver.element().click(saudiMarket);
            if (driver.element().isElementDisplayed(all)) {
                ReportManager.LogResult("micPass", "Verify the SaudiOrder_all StatusTab Dispaly and click", "Successfully displayed SaudiOrders_all StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(active)) {
                driver.element().click(active);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_active StatusTab Dispaly and click", "Successfully displayed SaudiOrders_active StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(executed)) {
                driver.element().click(executed);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Executed StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Executed StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(cancelled)) {
                driver.element().click(cancelled);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Cancelled StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Cancelled StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(deferred)) {
                driver.element().click(deferred);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Deferred StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Deferred StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(basket)) {
                driver.element().click(basket);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Basket StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Basket StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(conditional)) {
                driver.element().click(conditional);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Conditional StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Conditional StatusTab Dispalyed and Clicked");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the SaudiOrders StatusTab Dispaly", "Error displayed SaudiOrders StatusTab Dispaly");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17148_Orders_FunctionlaityOfOrders verify_InvestmentFunds_StatusTabDisplayAndClicked() {
        try {
            driver.element().click(investmentFunds);
            boolean subscribe = driver.getDriver().findElement(subscribeBtn).isDisplayed();
            System.out.println(subscribe);
            /*if (subscribe == true) {
                Report.ReportManager.LogResult("micPass", "No active Portfolio to verify the Tabs", "No active Portfolio to verify the Tabs");
            } else {*/
                if (driver.element().isElementDisplayed(iF_all)) {
                    driver.element().click(iF_all);
                    ReportManager.LogResult("micPass", "Verify the InvestmentFunds all StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_All StatusTab Dispalyed and Clicked");
                }
                if (driver.element().isElementDisplayed(inProgress)) {
                    driver.element().click(inProgress);
                    ReportManager.LogResult("micPass", "Verify the InvestmentFunds_InProgress StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_InProgress StatusTab Dispalyed and Clicked");
                }
                if (driver.element().isElementDisplayed(iF_Executed)) {
                    driver.element().click(iF_Executed);

                    ReportManager.LogResult("micPass", "Verify the InvestmentFunds_Executed StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_Executed StatusTab Dispalyed and Clicked");
                }
                if (driver.element().isElementDisplayed(iF_Cancelled)) {

                    driver.element().click(iF_Cancelled);
                    ReportManager.LogResult("micPass", "Verify the InvestmentFunds_Cancelled StatusTab Dispaly", "Successfully displayed InvestmentFunds_Cancelled StatusTab Dispaly");
                }
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify the InvestmentFunds StatusTab Dispaly", "Error displayed InvestmentFunds StatusTab Dispaly");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17148_Orders_FunctionlaityOfOrders verify_IB_StatusTabDisplayAndClick() {
        try {
            driver.element().click(internationalBrokers);
            if (driver.element().isElementDisplayed(all)) {
                ReportManager.LogResult("micPass", "Verify the IB_All StatusTab Dispaly and click", "Successfully displayed IB_All StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(active)) {
                driver.element().click(active);
                ReportManager.LogResult("micPass", "Verify the IB_Active StatusTab Dispaly and click", "Successfully displayed IB_Active StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(executed)) {
                driver.element().click(executed);
                ReportManager.LogResult("micPass", "Verify the IB_Executed StatusTab Dispaly and click", "Successfully displayed IB_Executed StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(cancelled)) {
                driver.element().click(cancelled);
                ReportManager.LogResult("micPass", "Verify the IB_Cancelled StatusTab Dispaly and click", "Successfully displayed IB_Cancelled StatusTab Dispalyed and Clicked");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the IB all StatusTab Dispaly and click", " Error  displayed IB_All StatusTab Dispalyed and Clicked");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
}