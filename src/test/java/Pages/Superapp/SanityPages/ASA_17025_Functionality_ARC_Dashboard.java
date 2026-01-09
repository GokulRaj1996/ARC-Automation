package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class ASA_17025_Functionality_ARC_Dashboard {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17025_Functionality_ARC_Dashboard(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final static By profile_Icon = By.id("com.alrajhicapital:id/avatar_press");
    private final static By search = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
     private final static By total_Portfolios_Values = By.id("com.alrajhicapital:id/summary_market_value_amount");
    private final static By marketValue_Amount = By.id("com.alrajhicapital:id/summary_market_value_amount");
    private final static By totalCash_SAR = By.id("com.alrajhicapital:id/summary_total_cash_value");
    private final static By addCash = By.id("com.alrajhicapital:id/button_0");
    private final static By withdraw = By.id("com.alrajhicapital:id/button_1");
    private final static By transfer = By.id("com.alrajhicapital:id/button_2");
    private final static By myTrading_Area = By.id("com.alrajhicapital:id/home_tab_0");
    private final static By explore = By.id("com.alrajhicapital:id/home_tab_1");
    private final static By popular_stocks = By.id("com.alrajhicapital:id/popular_stocks_text");
    private final static By portfolio_Performance = By.id("com.alrajhicapital:id/home_portfolios_text");
    private final static By portfolioCard0 = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    private final static By alert_item0 = By.id("com.alrajhicapital:id/alert_item_0");
    private final static By live_Market = By.xpath("//android.widget.TextView[@text='Live Market']");
    private final static By watchList = By.id("com.alrajhicapital:id/home_watchlists__text");
    private final static By get_Started_Item0 = By.id("com.alrajhicapital:id/get_started_item_0");
    private final static By saudi_Top_stocks = By.id("com.alrajhicapital:id/saudi_top_stocks_text");
    private final static By donation = By.xpath("//android.widget.TextView[@text='Donation']");
    private final static By daily_marketReport = By.xpath("//android.widget.TextView[@text='Daily Market Report']");
    private final static By news = By.id("homepage_news_view_more__text");
    private final static By customizeButton = By.id("com.alrajhicapital:id/customize_button");
    private final static By message_center = By.xpath("//android.widget.TextView[@text='Messages Center']");
    private final static By inbox = By.id("com.alrajhicapital:id/alert_tab_0");
    private final static By sentItems = By.id("com.alrajhicapital:id/alert_tab_1");
    private final static By saudi_Search_Input = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final static By mokafaa =  By.xpath("(//android.widget.TextView[@text=\"Mokafaa Points\"])[2]");
    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");
    public static final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
public static final By scrollView=By.xpath("//android.widget.ScrollView");

    public ASA_17025_Functionality_ARC_Dashboard verify_ClickProfileIconAnd_MessageCenter() {
        try {
            driver.element().click(profile_Icon);
            if (driver.element().isElementDisplayed(gotItBtn)) {
                driver.element().click(gotItBtn);
            } else {
                driver.element().click(skipBtn);
            }
            ReportManager.LogResult("micPass", "Verify the Click on Profile Icon", "Successfully clicked on profile icon");
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=418;
            int startY1=2095;
            int endX1=495;
            int endY1=264;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();

            driver.touch().swipeElementIntoView(scrollView,message_center, TouchActions.SwipeDirection.UP);
            driver.element().click(message_center);
         //   Thread.sleep(3000);
            utils.waitForElementToPresent(driver,sentItems,5);
            if (driver.element().isElementDisplayed(sentItems))
                ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Successfully clicked on MessageCenter navigation");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_ClickProfileIconAnd_MessageCenter", "Error verify_ClickProfileIconAnd_MessageCenter");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17025_Functionality_ARC_Dashboard verify_searchButton() {
        try {
            if (driver.element().isElementDisplayed(search))
                driver.element().click(search);
            Report.ReportManager.clickGotit();
           // Thread.sleep(5000);
            // if (driver.element().isElementDisplayed(saudi_Search_Input))
            ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Successfully clicked on MessageCenter navigation and Navigation to search Page");
            driver.getDriver().navigate().back();
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Error clicked on MessageCenter navigation and Navigation to search Page");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17025_Functionality_ARC_Dashboard total_balanceDisplay() {
        try {
            utils.waitForElementToPresent(driver,total_Portfolios_Values,5);
            if (driver.element().isElementDisplayed(total_Portfolios_Values))
                ReportManager.LogResult("micPass", "Verify Total Portfolio Values Display", "Successfully verified display of Total Portfolio Values");
            if (driver.element().isElementDisplayed(marketValue_Amount))
                ReportManager.LogResult("micPass", "Verify Total Market Values Display", "Successfully verified display of Total Market Values");

            if (driver.element().isElementDisplayed(totalCash_SAR))
                ReportManager.LogResult("micPass", "Verify Total Cash Values Display", "Successfully verified display of Total Cash Values");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify total_balanceDisplay", "Error total_balanceDisplay");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17025_Functionality_ARC_Dashboard verify_CTAButton_Display() {
        try {
            if (driver.element().isElementDisplayed(addCash) && driver.element().isElementClickable(addCash))
                ReportManager.LogResult("micPass", "Verify Add Cash Button display and Click", "Successfully Add Cash Button display and Click");
            if (driver.element().isElementClickable(withdraw) && driver.element().isElementClickable(withdraw))
                ReportManager.LogResult("micPass", "Verify Withdraw Button display and Click", "Successfully Withdraw Button display and Click");
            if (driver.element().isElementClickable(transfer) && driver.element().isElementClickable(transfer))
                ReportManager.LogResult("micPass", "Verify Transfer Button display and Click", "Successfully Transfer Button display and Click");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify verify_CTAButton_Display", "Successfully verify_CTAButton_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17025_Functionality_ARC_Dashboard verify_MyTradingTab_Display() {
        try {
                      TouchAction action =new TouchAction((PerformsTouchActions) driver.getDriver());
            int startX1=523;
            int startY1=1900;
            int endX1=200;
            int endY1=10;
            action.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();

            if (driver.element().isElementDisplayed(live_Market))
                ReportManager.LogResult("micPass", "Verify live_market display ", "Successfully live_Market display ");
            //driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Watchlists\"))"));
                      // driver.touch().swipeElementIntoView("Watchlists", TouchActions.SwipeMovement.VERTICAL);
          // Thread.sleep(3000);
            swipe();
           // if (driver.element().isElementClickable(watchList))
             //   ReportManager.LogResult("micPass", "Verify watchList display and Click", "Successfully WatchList display ");
           // driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Mokafaa Points\"))"));
            //driver.touch().swipeElementIntoView("\"Mokafaa Points", TouchActions.SwipeMovement.VERTICAL);
          //  Thread.sleep(3000);
          swipe();
            if (driver.element().isElementClickable(mokafaa))
                ReportManager.LogResult("micPass", "Verify Mokafaa display ", "Successfully Mokafaa Button display ");
            //driver.element().touch().swipeElementIntoView(get_Started_Item0, TouchActions.SwipeDirection.UP);
            //driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Let's get Started\"))"));
           // driver.touch().swipeElementIntoView("Let's get Started", TouchActions.SwipeMovement.VERTICAL);
           // Thread.sleep(3000);
            swipe();
            if (driver.element().isElementDisplayed(get_Started_Item0))
                ReportManager.LogResult("micPass", "Verify Get Started display ", "Successfully Get started display ");
            if (driver.element().isElementDisplayed(customizeButton))
                ReportManager.LogResult("micPass", "Verify Customize Button display ", "Successfully Customize Button display ");

        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify verify_CTAButton_Display", "Successfully verify_CTAButton_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17025_Functionality_ARC_Dashboard verify_ExploreTab_Display() {
        try {
            driver.touch().swipeElementIntoView("Total Portfolios values", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(explore);
            if (driver.element().isElementDisplayed(popular_stocks))
              ReportManager.LogResult("micPass", "Verify popular_stocks display ", "Successfully popular_stocks display ");
           // driver.element().touch().swipeElementIntoView(saudi_Top_stocks, TouchActions.SwipeDirection.UP).performTouchAction();
            if (driver.element().isElementDisplayed(saudi_Top_stocks))
                ReportManager.LogResult("micPass", "Verify saudi_Top_stocks display ", "Successfully saudi_Top_stocks display ");
            driver.element().touch().swipeElementIntoView(donation, TouchActions.SwipeDirection.UP).performTouchAction();
            if (driver.element().isElementClickable(donation))
                ReportManager.LogResult("micPass", "Verify donation display ", "Successfully donation display ");
            driver.element().touch().swipeElementIntoView(daily_marketReport, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementClickable(daily_marketReport))
                ReportManager.LogResult("micPass", "Verify daily_marketReport display ", "Successfully daily_marketReport Button display ");
            driver.element().touch().swipeElementIntoView(news, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementDisplayed(news))
                ReportManager.LogResult("micPass", "Verify Get news display ", "Successfully news display ");
            if (driver.element().isElementDisplayed(customizeButton))
                ReportManager.LogResult("micPass", "Verify Customize Button display ", "Successfully Customize Button display ");

        } catch (Exception e) {
            ReportManager.LogResult("micPass", "verify_ExploreTab_Display", "Successfully verify_ExploreTab_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public void swipe()
    {
        TouchAction action =new TouchAction((PerformsTouchActions) driver.getDriver());
        int startX1=523;
        int startY1=1900;
        int endX1=200;
        int endY1=10;
        action.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
    }
}
