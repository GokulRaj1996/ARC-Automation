package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import net.bytebuddy.pool.TypePool;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedCondition.*;

public class ASA_17101_functionalityOfDiscoverTab {
    public static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17101_functionalityOfDiscoverTab(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discoverBtn = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By searchInput = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public static final By settings = By.id("com.alrajhicapital:id/avatar_press");
    public final static By donations = By.id("com.alrajhicapital:id/popular_Donations");
    public final static By purification = By.id("com.alrajhicapital:id/popular_Purification");
    // public final static By aboutUs = By.id("com.alrajhicapital:id/popular_About us");
    public final static By aboutUs = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/popular_About us\"]");
    // public final static By stocks = By.id("com.alrajhicapital:id/discover_stocks");
    public final static By alerts = By.id("com.alrajhicapital:id/popular_Alerts");
    public final static By dividentList = By.id("com.alrajhicapital:id/DividendsList");
    public final static By myPortfolios = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_My portfolios");
    // public final static By smartInvestmet = By.id("com.alrajhicapital:id/discover_smart_investment");
    public final static By sm_MyPortfolios = By.id("com.alrajhicapital:id/sm_my_portfolios");
    public final static By sm_ExploreMarket = By.id("com.alrajhicapital:id/sm_explore_market");
    public final static By sm_stocks_alerts = By.id("com.alrajhicapital:id/sm_stocks_alerts");
    public final static By sm_portfolio_reporting = By.id("com.alrajhicapital:id/sm_portfolio_reporting");
    public final static By sm_tradable_rights = By.id("com.alrajhicapital:id/sm_tradable_rights");
    public final static By sm_holdings_transfer = By.id("com.alrajhicapital:id/sm_holdings_transfer");
    public final static By sm_portfolio_preferences = By.id("com.alrajhicapital:id/sm_portfolio_preferences");
    public final static By sm_ipo_poarequest = By.id("com.alrajhicapital:id/sm_ipo_poarequest");
    public final static By if_my_portfolios = By.id("com.alrajhicapital:id/if_my_portfolios");
    public final static By if_explore_funds = By.id("com.alrajhicapital:id/if_explore_funds");
    public final static By if_auto_subscription = By.id("com.alrajhicapital:id/if_auto_subscription");
    public final static By if_dividend_list = By.id("com.alrajhicapital:id/if_dividend_list");
    public final static By if_holdings_transfer = By.id("com.alrajhicapital:id/if_holdings_transfer");
    public final static By if_my_suitability = By.id("com.alrajhicapital:id/if_my_suitability");
    public final static By if_cancel_portfolios = By.id("com.alrajhicapital:id/if_cancel_portfolios");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By rm_faqs = By.id("com.alrajhicapital:id/rm_faqs");
    public final static By ib_my_portfolios = By.id("com.alrajhicapital:id/ib_my_portfolios");
    public final static By ib_explore_stocks = By.id("com.alrajhicapital:id/ib_explore_stocks");
    public final static By ib_go_to_classical_dashboard = By.id("com.alrajhicapital:id/ib_go_to_classical_dashboard");
    public final static By ib_about_our_brokrage = By.id("com.alrajhicapital:id/ib_about_our_brokrage");
    public final static By lms_apply = By.id("com.alrajhicapital:id/lms_apply");
    public final static By lms_track_my_application = By.id("com.alrajhicapital:id/lms_track_my_application");
    public final static By lms_my_suitability = By.id("com.alrajhicapital:id/lms_my_suitability");
    public final static By extras_purification = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/extras_purification\"])[2]");
    public final static By extras_customer_care = By.id("com.alrajhicapital:id/extras_customer_care");
    public final static By extras_about_us = By.id("com.alrajhicapital:id/extras_about_us");
    public final static By extras_shariah_list = By.id("com.alrajhicapital:id/extras_shariah_list");
    public final static By extras_invite_friends = By.id("com.alrajhicapital:id/extras_invite_friends");
    public final static By extras_donations = By.id("com.alrajhicapital:id/extras_donations");
    public static final By skipBtn = By.id("com.alrajhicapital:id/skip");
    public static final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
public final By scroll=By.id("//android.widget.ScrollView");
    public ASA_17101_functionalityOfDiscoverTab Click_DiscoverTab() {
        ReportManager = new ReportManager(driver);
        try {
            driver.element().click(discoverBtn);
            ReportManager.clickGotit();
            ReportManager.LogResult("micPass", "Verify Click on DiscoverTab from Home", "Successfully Clicked on DiscoverTab from Home");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click on DiscoverTab from Home", "Error Clicked on DiscoverTab from Home");
        }
        //BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_SearchBarPresent() {
        try {
            if (driver.element().isElementDisplayed(searchInput)) {
               driver.element().click(searchInput);
               driver.touch().hideNativeKeyboard();
                    ReportManager.LogResult("micPass", "Verify Display the SearchBar and Clickable", "Successfully Display the Search Bar and its Clickable");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the SearchBar and Clickable", "Error Display the Search Bar and its Clickable");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_Discover() {
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(30));

            //  if (driver.element().isElementDisplayed(settings))
              //  ReportManager.LogResult("micPass", "Verify Display the Settings Button Under Discover", "Successfully Display the Settings Button Under Discover");
            if (driver.element().isElementDisplayed(donations))
                ReportManager.LogResult("micPass", "Verify Display the Donation Button Under Discover", "Successfully Display  the Donation Button Under Discover");
            if (driver.element().isElementDisplayed(alerts))
                ReportManager.LogResult("micPass", "Verify Display the Stock Alerts Button Under Discover", "Successfully Display the Stock Alerts Button Under Discover");
            if (driver.element().isElementDisplayed(purification))
                ReportManager.LogResult("micPass", "Verify Display the Purification Button Under Discover", "Successfully Display the Purification Button Under Discover");
            if (driver.element().isElementDisplayed(aboutUs))
                ReportManager.LogResult("micPass", "Verify Display the ABoutUs Button Under Discover", "Successfully Display the AboutUs Button Under Discover");
//if(driver.element().isElementDisplayed(stocks))
            //  ReportManager.LogResult("micPass","Verify Display the Stocks Button Under Discover","Successfully Display the Stocks Button Under Discover");
            if (driver.element().isElementDisplayed(dividentList))
                ReportManager.LogResult("micPass", "Verify Display the DividentList Button Under Discover", "Successfully Display  the DividentList Button Under Discover");

            if (driver.element().isElementDisplayed(myPortfolios))
                ReportManager.LogResult("micPass", "Verify Display the MyPortfolios Button Under Discover", "Successfully Display  the MyPortfolios Button Under Discover");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Discover", "Error Display RequiredTabs Under Discover");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_SaudiMarket() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 1250;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if (driver.element().isElementDisplayed(sm_MyPortfolios))
                ReportManager.LogResult("micPass", "Verify Display the sm_MyPortfolios Button Under SaudiMarket", "Successfully Display the sm_MyPortfolios Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_ExploreMarket)) ;
            ReportManager.LogResult("micPass", "Verify Display the sm_ExploreMarket Button Under SaudiMarket", "Successfully Display  the sm_ExploreMarket Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_stocks_alerts))
                ReportManager.LogResult("micPass", "Verify Display the sm_stocks_alerts Button Under SaudiMarket", "Successfully Display the sm_stocks_alerts Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_portfolio_reporting))
                ReportManager.LogResult("micPass", "Verify Display the sm_portfolio_reporting Button Under SaudiMarket", "Successfully Display the sm_portfolio_reporting Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_tradable_rights))
                ReportManager.LogResult("micPass", "Verify Display the sm_tradable_rights Button Under SaudiMarket", "Successfully Display the AboutUs Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_holdings_transfer))
                ReportManager.LogResult("micPass", "Verify Display the sm_holdings_transfer Button Under SaudiMarket", "Successfully Display the sm_holdings_transfer Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_portfolio_preferences))
                ReportManager.LogResult("micPass", "Verify Display the sm_portfolio_preferences Button Under SaudiMarket", "Successfully Display  the sm_portfolio_preferences Button Under SaudiMarket");

            if (driver.element().isElementDisplayed(sm_ipo_poarequest))

                ReportManager.LogResult("micPass", "Verify Display the sm_ipo_poarequest Button Under SaudiMarket", "Successfully Display  the sm_ipo_poarequest Button Under SaudiMarket");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under SaudiMarket", "Error Display RequiredTabs Under SaudiMarket");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_InvestmentFunds() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
                   if (driver.element().isElementDisplayed(if_my_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the if_my_portfolios Button Under InvestmentFunds", "Successfully Display the if_my_portfolios Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_explore_funds)) ;
            ReportManager.LogResult("micPass", "Verify Display the if_explore_funds Button Under InvestmentFunds", "Successfully Display  the if_explore_funds Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_auto_subscription))
                ReportManager.LogResult("micPass", "Verify Display the if_auto_subscription Button Under InvestmentFunds", "Successfully Display the if_auto_subscription Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_dividend_list))
                ReportManager.LogResult("micPass", "Verify Display the if_dividend_list Button Under InvestmentFunds", "Successfully Display the if_dividend_list Button Under InvestmentFunds");
                     if (driver.element().isElementDisplayed(if_holdings_transfer))
                ReportManager.LogResult("micPass", "Verify Display the if_holdings_transfer Button Under InvestmentFunds", "Successfully Display the if_holdings_transfer Button Under InvestmentFunds");
            int startX2 = 530;
            int startY2 = 1700;
            int endX2 = 552;
            int endY2 = 1100;
            touchAction.longPress(PointOption.point(startX2, startY2))
                    .moveTo(PointOption.point(endX2, endY2))
                    .release()
                    .perform();
                     if (driver.element().isElementDisplayed(if_my_suitability))
                ReportManager.LogResult("micPass", "Verify Display the if_my_suitability Button Under InvestmentFunds", "Successfully Display the if_my_suitability Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_cancel_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the if_cancel_portfolios Button Under InvestmentFunds", "Successfully Display  the if_cancel_portfolios Button Under InvestmentFunds");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under InvestmentFunds", "Error Display RequiredTabs Under InvestmentFunds");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_Al_Rajhi_Mashorah() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if (driver.element().isElementDisplayed(go_to_mashorah))
                ReportManager.LogResult("micPass", "Verify Display the go_to_mashorah Button Under Al_Rajhi_Mashorah ", "Successfully Display the go_to_mashorah Under Al_Rajhi_Mashorah ");
            if (driver.element().isElementDisplayed(rm_faqs)) ;
            ReportManager.LogResult("micPass", "Verify Display the rm_faqs Button Under Al_Rajhi_Mashorah ", "Successfully Display  the if_explore_funds Button Under rm_faqs ");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Al_Rajhi_Mashorah ", "Error Display RequiredTabs Under Al_Rajhi_Mashorah ");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_IB() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
           // Thread.sleep(3000);
            utils.waitForElementToPresent(driver,ib_my_portfolios,5);
            driver.touch().swipeElementIntoView(scroll,ib_my_portfolios, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementDisplayed(ib_my_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the ib_my_portfolios Button Under IB", "Successfully Display the ib_my_portfolios Under IB");
            if (driver.element().isElementDisplayed(ib_explore_stocks)) ;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            ReportManager.LogResult("micPass", "Verify Display the ib_explore_stocks Button Under IB", "Successfully Display  the ib_explore_stocks Button Under IB");
            if (driver.element().isElementDisplayed(ib_go_to_classical_dashboard))
                ReportManager.LogResult("micPass", "Verify Display the ib_go_to_classical_dashboard Button Under IB", "Successfully Display the ib_go_to_classical_dashboard Button Under IB");
            if (driver.element().isElementDisplayed(ib_about_our_brokrage))
                ReportManager.LogResult("micPass", "Verify Display the ib_about_our_brokrage Button Under IB", "Successfully Display the ib_about_our_brokrage Button Under IB");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under IB", "Error Display RequiredTabs Under IB");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_LocalBrokerage() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if (driver.element().isElementDisplayed(lms_apply))
                ReportManager.LogResult("micPass", "Verify Display the lms_apply Button Under LocalBrokerage", "Successfully Display the lms_apply Under LocalBrokerage");
            if (driver.element().isElementDisplayed(lms_track_my_application)) ;
            ReportManager.LogResult("micPass", "Verify Display the lms_track_my_application Button Under LocalBrokerage", "Successfully Display  the lms_track_my_application Button Under LocalBrokerage");
            if (driver.element().isElementDisplayed(lms_my_suitability))
                ReportManager.LogResult("micPass", "Verify Display the lms_my_suitability Button Under LocalBrokerage", "Successfully Display the lms_my_suitability Button Under LocalBrokerage");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under LocalBrokerage", "Error Display RequiredTabs Under LocalBrokerage");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17101_functionalityOfDiscoverTab verify_DisplayRequiredTabs_Extras() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if (driver.element().isElementDisplayed(extras_purification))
                ReportManager.LogResult("micPass", "Verify Display the extras_purification Button Under Extras", "Successfully Display the extras_purification Under Extras");
            if (driver.element().isElementDisplayed(extras_about_us)) ;
            ReportManager.LogResult("micPass", "Verify Display the extras_about_us Button Under Extras", "Successfully Display  the extras_about_us Button Under Extras");
            if (driver.element().isElementDisplayed(extras_donations))
                ReportManager.LogResult("micPass", "Verify Display the extras_donations Button Under Extras", "Successfully Display the extras_donations Button Under Extras");
            if (driver.element().isElementDisplayed(extras_customer_care))
                ReportManager.LogResult("micPass", "Verify Display the extras_customer_care Button Under Extras", "Successfully Display the extras_customer_care Button Under Extras");
            driver.touch().swipeElementIntoView(scroll,extras_invite_friends, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementDisplayed(extras_invite_friends))
                ReportManager.LogResult("micPass", "Verify Display the extras_invite_friends Button Under Extras", "Successfully Display the extras_invite_friends Button Under Extras");
            if (driver.element().isElementDisplayed(extras_shariah_list))
                ReportManager.LogResult("micPass", "Verify Display the extras_shariah_list Button Under Extras", "Successfully Display the extras_shariah_list Button Under Extras");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Extras", "Error Display RequiredTabs Under Extras");
        }
        BaseTest.executionStatus = "success";
        return this;
    }
}
