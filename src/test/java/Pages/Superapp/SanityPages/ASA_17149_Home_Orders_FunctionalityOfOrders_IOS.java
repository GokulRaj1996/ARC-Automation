package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ASA_17149_Home_Orders_FunctionalityOfOrders_IOS {
    public static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By orders = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_3\"]");
    public final static By active =AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    public final static By saudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_0");
    public final static By investmentFunds = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    public final static By internationalBrokers = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_2");
    public final static By all =AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    public final static By executed =AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    public final static By cancelled = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    public final static By deferred = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_orders_order_pill_4\"]");
    public final static By basket = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_orders_order_pill_5\"]");
    public final static By conditional = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_orders_order_pill_6\"]");
    public final static By iF_all = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    public static final By inProgress = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    public static final By iF_Executed = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    public static final By iF_Cancelled = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By skipBtn= AppiumBy.accessibilityId("com.alrajhicapital:id/skip");

    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS clickOrderTabFromHome() {
        try {
            driver.element().click(orders);
            Thread.sleep(2000);
            Report.ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Verify The Click on Orders fro Home", "Successfully Clicked on Orders from Home ");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Click on Orders fro Home", "Error Clicked on Orders from Home ");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS verify_Display_OrderTab() {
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
    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS verify_SaudiOrders_StatusTabs_DisplayAndClick() {
        driver.touch().tap(saudiMarket);
        try {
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
    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS verify_InvestmentFunds_StatusTabDisplayAndClicked() {
        try {
            driver.element().click(investmentFunds);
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

    public ASA_17149_Home_Orders_FunctionalityOfOrders_IOS verify_IB_StatusTabDisplayAndClick() {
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
