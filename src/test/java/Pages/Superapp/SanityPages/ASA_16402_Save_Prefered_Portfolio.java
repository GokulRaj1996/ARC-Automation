package Pages.Superapp.SanityPages;

import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import jersey.repackaged.com.google.common.collect.ImmutableMap;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import org.testng.Assert;

public class ASA_16402_Save_Prefered_Portfolio {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16402_Save_Prefered_Portfolio(
            SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By got_it = By.id("com.alrajhicapital:id/Got_it");
    public static final By settings = By.id("com.alrajhicapital:id/avatar_press");
    public static final By portfolio_preferences_text = By.xpath("//android.widget.TextView[@text='Portfolio Preferences']");
    //public static final By select_product=By.name("com.alrajhicapital:id/portfolio_preferences_preferred_portfolio_radio_0");
    public static final By portfolio = By.id("com.alrajhicapital:id/prefered_product_0");
    public static final By save = By.id("com.alrajhicapital:id/portfolio_preferences_save_button");
    public static final By backarrow_1 = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By backarrow_2 = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By personal_info = By.id("com.alrajhicapital:id/settings_accordions_0_0");
    public static final By log_out = By.id("com.alrajhicapital:id/logout");
    // public static final By portfolio_PreferedProduct_saudi = By.id("com.alrajhicapital:id/prefered_product_0");
    public static final By portfolio_PreferedProduct_saudi = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    public static final By portfolioPreferencetoggle_Disabled = By.id("com.alrajhicapital:id/portfolio_preferences_disable_portfolio_toggle_0");
    public static final By feedBack = By.id("com.alrajhicapital:id/feedback_sheet_title");
    public static final By ScrollView = By.xpath("//android.widget.ScrollView");

    public void saudi_market_saved_prefered_portfolio() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
            ReportManager.clickGotit();
            driver.element().click(settings);
            ReportManager.LogResult("micPass", "setting text", "Setting is Clicked");
            ReportManager.clickGotit();
            driver.element().click(portfolio_preferences_text);
            ReportManager.LogResult("micPass", "portfolio preference text", "portfolio preference is clicked");
            driver.element().click(portfolio_PreferedProduct_saudi);
            ReportManager.LogResult("micPass", "portfolio", "portfolio is Selected");
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            ReportManager.LogResult("micFail",
                    "Check If the user saves a preferred portfolio the appremembers this choice for future sessions",
                    "error in Saves prefered portfolio /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    public ASA_16402_Save_Prefered_Portfolio validatingPortfolio_notGettingHide() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
            ReportManager.clickGotit();
//			driver.element().click(burgerMenu);
//			ReportManager.LogResult("micpass", "Burger Icon", "Burger icon is clicked");
            driver.element().click(settings);
            ReportManager.LogResult("micPass", "setting text", "Setting is Clicked");
            ReportManager.clickGotit();
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

      /*      int startX1=495;
            int startY1=2052;
            int endX1=514;
            int endY1=1211;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();*/

            String eleSelector = "new UiSelector().text(\"Subscriptions\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);

            //   driver.element().performTouchAction().swipeElementIntoView(ScrollView,portfolio_preferences_text, TouchActions.SwipeDirection.UP);
            driver.element().click(portfolio_preferences_text);
            ReportManager.LogResult("micPass", "portfolio preference text", "portfolio preference is clicked");
            //	driver.element().click(select_product);
            //driver.element().click(portfolio);
            driver.element().click(portfolio_PreferedProduct_saudi);

            ReportManager.LogResult("micPass", "portfolio", "portfolio is Selected");
            //driver.element().click(save);
            //ReportManager.LogResult("micPass", "save", "Save Button is Clicked ");
            //ReportManager.navigatetoHome();
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            ReportManager.LogResult("micFail",
                    "Check If the user saves a preferred portfolio the appremembers this choice for future sessions",
                    "error in Saves prefered portfolio /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    public ASA_16402_Save_Prefered_Portfolio validateErrorMessage(String ExpectedMessage) {
        try {
            ReportManager = new ReportManager(driver);
            String actualMessage = null;
            driver.element().click(portfolioPreferencetoggle_Disabled);

            ReportManager.LogResult("micPass", "Click portfolioPreferencetoggle_Disabled ", "clicked portfolioPreferencetoggle_Disabled");
            actualMessage = driver.getDriver().findElement(feedBack).getText();
            Assert.assertEquals(actualMessage, ExpectedMessage);
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            ReportManager.LogResult("micFail",
                    "Check If the user saves a preferred portfolio the appremembers this choice for future sessions",
                    "error in Saves prefered portfolio /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

}
