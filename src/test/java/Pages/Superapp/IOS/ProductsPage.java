package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {



    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    /// Constructor ///
    public ProductsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////
    private final By localBrokerageFinance = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_5");
        private final By applyLocalBrokerageFinance = By.xpath("//android.widget.TextView[@text='Apply']");
        private final By actionBarRoot = AppiumBy.accessibilityId("com.alrajhicapital:id/action_bar_root");
        private final By saudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_0");
        private final By investmentFunds = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_1");
        private final By internationalBrokerage = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_2");
        private final By alRajhiMashorah = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_3");
        private final By smartInvestment = AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_4");

        public final By scroller = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[1]/android.view.ViewGroup[3]/android.widget.ScrollView");


    //////// Actions /////////

    @Step("Click on Local Brokerage Financing")
    public ProductsPage clickOnLocalBrokerageFinancing(){


        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


   /*             String eleSelector ="new UiSelector().text(\"Apply for\")";
        ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                .put("strategy", "-android uiautomator")
                .put("selector", eleSelector)
                .put("direction", "up")
                .build();*/

        driver.element().touch().swipeElementIntoView(scroller,applyLocalBrokerageFinance, TouchActions.SwipeDirection.DOWN);
     //  driver.element().executeNativeMobileCommand("mobile: scroll", imap);
    //   driver.touch().performTouchAction().swipeElementIntoView(localBrokerageFinance, applyLocalBrokerageFinance,TouchActions.SwipeDirection.DOWN);
    //    driver.element().touch().swipeElementIntoView("Apply for");
     //   driver.touch().tap(applyLocalBrokerageFinance);
        return this;
    }

    @Step("Click on Investment Funds")
    public ProductsPage clickOnInvestmentFunds(){
        ReportManager ReportManager = new ReportManager(driver);

        driver.touch().tap(investmentFunds);
        ReportManager.LogResult("micPass","Click on investmentFunds","investmentFunds Clicked Sucessfully");

        return this;
    }
    @Step("Click on Saudi Market")
    public ProductsPage clickOnSaudiMarket(){
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.touch().tap(saudiMarket);
        ReportManager.LogResult("micPass","Click on saudiMarket","saudiMarket Clicked Sucessfully");

        return this;
    }


}
