package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class ASA_17101_functionalityOfDiscoverTab_IOS {
    public static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17101_functionalityOfDiscoverTab_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discoverBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By searchInput = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/saudi_search_bar_input\"]");
    public static final By setting = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_settings\"]");
    public final static By donations = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_donations\"]");
    public final static By stocksAlerts = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_stocks_alerts\"]");
    public final static By purification =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_purification\"]");
    public final static By aboutUs = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_about_us\"]");
    public final static By stocks = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_stocks\"]");
    public final static By dividentList = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_dividend_list\"]");
    public final static By myPortfolios =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_my_portfolios\"]");
    public final static By smartInvestmet = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_smart_investment\"]");
    public final static By sm_MyPortfolios = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_my_portfolios\"]");
    public final static By sm_ExploreMarket = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_explore_market\"]");
    public final static By sm_stocks_alerts = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_stocks_alerts\"]");
    public final static By sm_portfolio_reporting = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_portfolio_reporting\"]");
    public final static By sm_tradable_rights =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_tradable_rights\"]");
    public final static By sm_holdings_transfer = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_holdings_transfer\"]");
    public final static By sm_portfolio_preferences = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_portfolio_preferences\"]");
    public final static By sm_ipo_poarequest =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_ipo_poarequest\"]");
    public final static By if_my_portfolios = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_my_portfolios\"]");
    public final static By if_explore_funds = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_explore_funds\"]");
    public final static By if_auto_subscription =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_auto_subscription\"]");
    public final static By if_dividend_list = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_dividend_list\"]");
    public final static By if_holdings_transfer = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_holdings_transfer\"]");
    public final static By if_my_suitability = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_my_suitability\"]");
    public final static By if_cancel_portfolios =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_cancel_portfolios\"]");
    public final static By go_to_mashorah = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/go_to_mashorah\"]");
    public final static By rm_faqs = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/rm_faqs\"]");
    public final static By ib_my_portfolios = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/ib_my_portfolios\"]");
    public final static By ib_explore_stocks =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/ib_explore_stocks\"]");
    public final static By ib_go_to_classical_dashboard =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/ib_go_to_classical_dashboard\"]");
    public final static By ib_about_our_brokrage = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/ib_about_our_brokrage\"]");
    public final static By lms_apply = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/lms_apply\"]");
    public final static By lms_track_my_application = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/lms_track_my_application\"]");
    public final static By lms_my_suitability = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/lms_my_suitability\"]");
    public final static By extras_purification = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_purification\"]");
    public final static By extras_customer_care = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_customer_care\"]");
    public final static By extras_about_us = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_about_us\"]");
    public final static By extras_shariah_list = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_shariah_list\"]");
    public final static By extras_invite_friends =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_invite_friends\"]");
    public final static By extras_donations = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/extras_invite_friends\"]");

    public static final By gotItBtn = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/Got_it\"]");
    public ASA_17101_functionalityOfDiscoverTab_IOS Click_DiscoverTab() {
        try {
            driver.element().click(discoverBtn);
            if(driver.element().isElementDisplayed(gotItBtn)){
                driver.element().click(gotItBtn);
            }
            ReportManager.LogResult("micPass", "Verify Click on DiscoverTab from Home", "Successfully Clicked on DiscoverTab from Home");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click on DiscoverTab from Home", "Error Clicked on DiscoverTab from Home");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_SearchBarPresent()
    {
        try{
            if(driver.element().isElementDisplayed(searchInput))
            {
                if(driver.element().isElementClickable(searchInput))
                driver.element().click(searchInput);
                ReportManager.LogResult("micPass","Verify Display the SearchBar and Clickable","Successfully Display the Search Bar and its Clickable");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the SearchBar and Clickable","Error Display the Search Bar and its Clickable");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_Discover()
    {
        try
        {
            if(driver.element().isElementDisplayed(setting))
                ReportManager.LogResult("micPass","Verify Display the Settings Button Under Discover","Successfully Display the Settings Button Under Discover");
       if(driver.element().isElementDisplayed(donations))
           ReportManager.LogResult("micPass","Verify Display the Donation Button Under Discover","Successfully Display  the Donation Button Under Discover");
          if(driver.element().isElementDisplayed(stocksAlerts))
              ReportManager.LogResult("micPass","Verify Display the Stock Alerts Button Under Discover","Successfully Display the Stock Alerts Button Under Discover");
       if(driver.element().isElementDisplayed(purification))
           ReportManager.LogResult("micPass","Verify Display the Purification Button Under Discover","Successfully Display the Purification Button Under Discover");
        if(driver.element().isElementDisplayed(aboutUs))
            ReportManager.LogResult("micPass","Verify Display the ABoutUs Button Under Discover","Successfully Display the AboutUs Button Under Discover");
if(driver.element().isElementDisplayed(stocks))
    ReportManager.LogResult("micPass","Verify Display the Stocks Button Under Discover","Successfully Display the Stocks Button Under Discover");
if(driver.element().isElementDisplayed(dividentList))
    ReportManager.LogResult("micPass","Verify Display the DividentList Button Under Discover","Successfully Display  the DividentList Button Under Discover");

        if(driver.element().isElementDisplayed(myPortfolios))
            ReportManager.LogResult("micPass","Verify Display the MyPortfolios Button Under Discover","Successfully Display  the MyPortfolios Button Under Discover");
      if(driver.element().isElementDisplayed(smartInvestmet))
          ReportManager.LogResult("micPass","Verify Display the SmartInvestment Button Under Discover","Successfully Display  the SmartINVESTMENT Button Under Discover");
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under Discover","Error Display RequiredTabs Under Discover");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_SaudiMarket()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=1250;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(sm_MyPortfolios))
                ReportManager.LogResult("micPass","Verify Display the sm_MyPortfolios Button Under SaudiMarket","Successfully Display the sm_MyPortfolios Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_ExploreMarket));
                ReportManager.LogResult("micPass","Verify Display the sm_ExploreMarket Button Under SaudiMarket","Successfully Display  the sm_ExploreMarket Button Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_stocks_alerts))
                ReportManager.LogResult("micPass","Verify Display the sm_stocks_alerts Button Under SaudiMarket","Successfully Display the sm_stocks_alerts Button Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_portfolio_reporting))
                ReportManager.LogResult("micPass","Verify Display the sm_portfolio_reporting Button Under SaudiMarket","Successfully Display the sm_portfolio_reporting Button Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_tradable_rights))
                ReportManager.LogResult("micPass","Verify Display the sm_tradable_rights Button Under SaudiMarket","Successfully Display the AboutUs Button Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_holdings_transfer))
                ReportManager.LogResult("micPass","Verify Display the sm_holdings_transfer Button Under SaudiMarket","Successfully Display the sm_holdings_transfer Button Under SaudiMarket");
            if(driver.element().isElementDisplayed(sm_portfolio_preferences))
                ReportManager.LogResult("micPass","Verify Display the sm_portfolio_preferences Button Under SaudiMarket","Successfully Display  the sm_portfolio_preferences Button Under SaudiMarket");

            if(driver.element().isElementDisplayed(sm_ipo_poarequest))

                ReportManager.LogResult("micPass","Verify Display the sm_ipo_poarequest Button Under SaudiMarket","Successfully Display  the sm_ipo_poarequest Button Under SaudiMarket");

                    } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under SaudiMarket","Error Display RequiredTabs Under SaudiMarket");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_InvestmentFunds()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(if_my_portfolios))
                ReportManager.LogResult("micPass","Verify Display the if_my_portfolios Button Under InvestmentFunds","Successfully Display the if_my_portfolios Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_explore_funds));
            ReportManager.LogResult("micPass","Verify Display the if_explore_funds Button Under InvestmentFunds","Successfully Display  the if_explore_funds Button Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_auto_subscription))
                ReportManager.LogResult("micPass","Verify Display the if_auto_subscription Button Under InvestmentFunds","Successfully Display the if_auto_subscription Button Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_dividend_list))
                ReportManager.LogResult("micPass","Verify Display the if_dividend_list Button Under InvestmentFunds","Successfully Display the if_dividend_list Button Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_holdings_transfer))
                ReportManager.LogResult("micPass","Verify Display the if_holdings_transfer Button Under InvestmentFunds","Successfully Display the if_holdings_transfer Button Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_my_suitability))
                ReportManager.LogResult("micPass","Verify Display the if_my_suitability Button Under InvestmentFunds","Successfully Display the if_my_suitability Button Under InvestmentFunds");
            if(driver.element().isElementDisplayed(if_cancel_portfolios))
                ReportManager.LogResult("micPass","Verify Display the if_cancel_portfolios Button Under InvestmentFunds","Successfully Display  the if_cancel_portfolios Button Under InvestmentFunds");
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under InvestmentFunds","Error Display RequiredTabs Under InvestmentFunds");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_Al_Rajhi_Mashorah ()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=1250;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(go_to_mashorah))
                ReportManager.LogResult("micPass","Verify Display the go_to_mashorah Button Under Al_Rajhi_Mashorah ","Successfully Display the go_to_mashorah Under Al_Rajhi_Mashorah ");
            if(driver.element().isElementDisplayed(rm_faqs));
            ReportManager.LogResult("micPass","Verify Display the rm_faqs Button Under Al_Rajhi_Mashorah ","Successfully Display  the if_explore_funds Button Under rm_faqs ");
                   } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under Al_Rajhi_Mashorah ","Error Display RequiredTabs Under Al_Rajhi_Mashorah ");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_IB()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(ib_my_portfolios))
                ReportManager.LogResult("micPass","Verify Display the ib_my_portfolios Button Under IB","Successfully Display the ib_my_portfolios Under IB");
            if(driver.element().isElementDisplayed(ib_explore_stocks));
            ReportManager.LogResult("micPass","Verify Display the ib_explore_stocks Button Under IB","Successfully Display  the ib_explore_stocks Button Under IB");
            if(driver.element().isElementDisplayed(ib_go_to_classical_dashboard))
                ReportManager.LogResult("micPass","Verify Display the ib_go_to_classical_dashboard Button Under IB","Successfully Display the ib_go_to_classical_dashboard Button Under IB");
            if(driver.element().isElementDisplayed(ib_about_our_brokrage))
                ReportManager.LogResult("micPass","Verify Display the ib_about_our_brokrage Button Under IB","Successfully Display the ib_about_our_brokrage Button Under IB");
                   } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under IB","Error Display RequiredTabs Under IB");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_LocalBrokerage()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(lms_apply))
                ReportManager.LogResult("micPass","Verify Display the lms_apply Button Under LocalBrokerage","Successfully Display the lms_apply Under LocalBrokerage");
            if(driver.element().isElementDisplayed(lms_track_my_application));
            ReportManager.LogResult("micPass","Verify Display the lms_track_my_application Button Under LocalBrokerage","Successfully Display  the lms_track_my_application Button Under LocalBrokerage");
            if(driver.element().isElementDisplayed(lms_my_suitability))
                ReportManager.LogResult("micPass","Verify Display the lms_my_suitability Button Under LocalBrokerage","Successfully Display the lms_my_suitability Button Under LocalBrokerage");
                    } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under LocalBrokerage","Error Display RequiredTabs Under LocalBrokerage");
        }
        BaseTest.executionStatus="success";
        return this;
    }
    public ASA_17101_functionalityOfDiscoverTab_IOS verify_DisplayRequiredTabs_Extras()
    {
        try
        {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=530;
            int startY1=1869;
            int endX1=552;
            int endY1=900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if(driver.element().isElementDisplayed(extras_purification))
                ReportManager.LogResult("micPass","Verify Display the extras_purification Button Under Extras","Successfully Display the extras_purification Under Extras");
            if(driver.element().isElementDisplayed(extras_about_us));
            ReportManager.LogResult("micPass","Verify Display the extras_about_us Button Under Extras","Successfully Display  the extras_about_us Button Under Extras");
            if(driver.element().isElementDisplayed(extras_donations))
                ReportManager.LogResult("micPass","Verify Display the extras_donations Button Under Extras","Successfully Display the extras_donations Button Under Extras");
            if(driver.element().isElementDisplayed(extras_customer_care))
                ReportManager.LogResult("micPass","Verify Display the extras_customer_care Button Under Extras","Successfully Display the extras_customer_care Button Under Extras");
            if(driver.element().isElementDisplayed(extras_invite_friends))
                ReportManager.LogResult("micPass","Verify Display the extras_invite_friends Button Under Extras","Successfully Display the extras_invite_friends Button Under Extras");
            if(driver.element().isElementDisplayed(extras_shariah_list))
                ReportManager.LogResult("micPass","Verify Display the extras_shariah_list Button Under Extras","Successfully Display the extras_shariah_list Button Under Extras");
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Display the RequiredTabs Under Extras","Error Display RequiredTabs Under Extras");
        }
        BaseTest.executionStatus="success";
        return this;
    }
}
