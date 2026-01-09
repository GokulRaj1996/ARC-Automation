package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ProductMenu {
    public SHAFT.GUI.WebDriver driver;

    public ProductMenu(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    static final By productMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    static final By saudiMarket_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_0");
    static final By investmentFunds_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_1");
    static final By internationalBrokerage_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_2");
    static final By alRajhiMashorah_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_3");
    static final By smartInvestment_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_4");
    static final By localBrokerageFinancing_Menu = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_5");
    static final By saudiMarket_Subscribe = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/subscribe']");
    static final By localBrokerageFinancing_Apply = AppiumBy.accessibilityId("com.alrajhicapital:id/product_button_5");

    public void verifyProductMenuItems() {
        try {
            driver.element().click(productMenu);
            ReportManager.LogResult("micPass", "Click on ProductOption Menu", "Successfuly clicked on Product Option Menu");
            if (driver.element().isElementDisplayed(saudiMarket_Menu) && driver.element().isElementDisplayed(investmentFunds_Menu) && driver.element().isElementDisplayed(internationalBrokerage_Menu) && driver.element().isElementDisplayed(alRajhiMashorah_Menu)
                    && driver.element().isElementDisplayed(smartInvestment_Menu) && driver.element().isElementDisplayed(localBrokerageFinancing_Menu)) {
                ReportManager.LogResult("micPass", " Verify  All Product Items Displayed under the Product Option Menu", "Successfuly All Product Items are displayed");
            } else {
                ReportManager.LogResult("micFail", " Verify  All Product Items Displayed under the Product Option Menu", "Some Product Items are not displayed");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

