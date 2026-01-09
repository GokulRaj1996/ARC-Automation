package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SaudiMarketOrders{
    private SHAFT.GUI.WebDriver driver;

    public SaudiMarketOrders(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///
    private final By scrollableOrderBar = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    private final By basketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_5");
    private final By swiperBasket = AppiumBy.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/swiper_swipeable_item_0\"])[2]");
    private final By deleteBtn = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/swiper_left_actions_0\"])[1]");

    private  By selectBasket(String index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_"+index);
    }

    ReportManager ReportManager;
    /// Actions ///

    @Step("Click on Basket tap")
    public SaudiMarketOrders clickOnBasketOrders(){
        ReportManager = new ReportManager(driver);

        driver.touch().swipeElementIntoView(scrollableOrderBar,basketTab, TouchActions.SwipeDirection.RIGHT)
                .tap(basketTab);
        ReportManager.LogResult("micPass","Swipe on scrollableOrderBar","scrollableOrderBar swiped Sucessfully");
        ReportManager.LogResult("micPass","Click on basketTab","basketTab Clicked Sucessfully");

        return this;
    }
    @Step("Click on Basket tap")
    public SaudiMarketOrders swipeAndClickOnDeleteBtn(){
        driver.touch().swipeElementIntoView(swiperBasket,deleteBtn, TouchActions.SwipeDirection.LEFT)
                .tap(deleteBtn);
        ReportManager.LogResult("micPass","Swipe on swiperBasket","swiperBasket swiped Sucessfully");
        ReportManager.LogResult("micPass","Click on deleteBtn","deleteBtn Clicked Sucessfully");

        return this;
    }

}
