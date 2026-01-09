package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CompareFundPage {
    private final SHAFT.GUI.WebDriver driver;

    public CompareFundPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By fundname_0 = By.id("com.alrajhicapital:id/compare_fund_0");
    private final By fundname_1 = By.id("com.alrajhicapital:id/compare_fund_1");
    private final By fund_type = By.xpath("(//android.widget.TextView[@text=\"Investment Funds\"])[1]");
    private final By gain_loss_Percentage = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/gain_loss_value_percentage'])[1]");
    private final By unit_Price_O = By.id("com.alrajhicapital:id/price_text_0");
    private final By unit_Price_1 = By.id("com.alrajhicapital:id/price_text_1");
    private final By change_SourceIcon =By.id("com.alrajhicapital:id/compare_am_fund_arrow_down");
    private final By dividend = By.id("com.alrajhicapital:id/title_0");
    private final By riskLevel = By.id("com.alrajhicapital:id/title_1");
    private final By subscription_Fee = By.id("com.alrajhicapital:id/title_2");
    private final By evaluation = By.id("com.alrajhicapital:id/title_3");
    private final By redemption_fees = By.id("com.alrajhicapital:id/title_4");
    private final By inception_Price = By.id("com.alrajhicapital:id/title_5");
    private final By fund_Currency = By.id("com.alrajhicapital:id/title_6");
    private final By inception_Date = By.id("com.alrajhicapital:id/title_7");
    private final By change_since_Inception = By.id("com.alrajhicapital:id/title_8");
    private final By viewMore_viewLess = By.id("com.alrajhicapital:id/ib_dashboard_market_indices_view_more_button");
    private final By overview = By.id("com.alrajhicapital:id/pills_picker_0");
    private final By keyInformation = By.id("com.alrajhicapital:id/pills_picker_1");
    private final By fund_Objective = By.id("com.alrajhicapital:id/pills_picker_2");
    private final By my_Suitability = By.id("com.alrajhicapital:id/pills_picker_3");
    private final By termsAndConditions = By.id("com.alrajhicapital:id/pills_picker_4");
    private final By horiZontalView = By.xpath("//android.widget.HorizontalScrollView");
    private final By scrollView = AppiumBy.xpath("//android.widget.ScrollView");
    private final By min_Redemption = By.id("com.alrajhicapital:id/title_0");
    private final By last_Pricing_Date = By.id("com.alrajhicapital:id/title_1");
    private final By min_Level_Fund_Amount = By.id("com.alrajhicapital:id/title_2");
    private final By min_Subscription = By.id("com.alrajhicapital:id/title_3");
    private final By min_Additional_Subscription = By.id("com.alrajhicapital:id/title_4");
    private final By rsik_AppetiteLevel = By.id("com.alrajhicapital:id/classification_value_0");
    //private final By desire_Subscribe =  By.id("com.alrajhicapital:id/classification_value_1");
   private final By desire_Subscribe=By.id("com.alrajhicapital:id/fund_text_value_0");

    //private final By investive_Objective =  By.id("com.alrajhicapital:id/classification_value_2");
    private final By investive_Objective =  By.id("com.alrajhicapital:id/objective_value_0");
    private final By download_Icon = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By terms_Condition_Selected = By.id("com.alrajhicapital:id/if_fund_detail_terms_conditions_view_button_selected");
    private final By terms_Condition_Comparable = By.id("com.alrajhicapital:id/if_fund_detail_terms_conditions_view_button_comparable");
    private final By investBtn_FirstFund = By.xpath("(//android.widget.TextView[@text='Invest'])[1]");
    private final By investBtn_SecondFund = By.xpath("(//android.widget.TextView[@text='Invest'])[2]");

    ReportManager ReportManager;

    @Step("Verify Fund Information Display")
    public CompareFundPage verify_Display_FundInformation_Diaplay() {
        ReportManager = new ReportManager(driver);
        driver.element().isElementDisplayed(fundname_0);
        driver.element().isElementDisplayed(fundname_1);
        Report.ReportManager.LogResult("micPass", "Display FundName", "Displayed FundName Successfully");
        driver.element().isElementDisplayed(fund_type);
        Report.ReportManager.LogResult("micPass", "Display FundType", "Displayed FundType Successfully");
        driver.element().isElementDisplayed(unit_Price_O);
        driver.element().isElementDisplayed(unit_Price_1);
        Report.ReportManager.LogResult("micPass", "Display unit_Price", "Displayed unit_Price Successfully");
      //  driver.element().isElementDisplayed(gain_loss_Percentage);
        Report.ReportManager.LogResult("micPass", "Display gain_loss_Percentage", "Displayed gain_loss_Percentage Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on  Change fund SourceIcon")
    public CompareFundPage click_Change_FundSourceIcon() {
        driver.element().click(change_SourceIcon);
        Report.ReportManager.LogResult("micPass", "Click on Change Fund Source Icon", "Clicked The Change Fund Source Icon Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Funtionality of OverviewTab")
    public CompareFundPage verify_Functionality_OverviewTab() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        utils.MoveToByCoordinates(driver,505,1490,524,259);
        driver.element().isElementDisplayed(dividend);
        Report.ReportManager.LogResult("micPass", "Display dividend", "Displayed dividend Successfully");
        driver.element().isElementDisplayed(riskLevel);
        Report.ReportManager.LogResult("micPass", "Display riskLevel", "Displayed riskLevel Successfully");
        driver.element().isElementDisplayed(evaluation);
        Report.ReportManager.LogResult("micPass", "Display evaluation", "Displayed evaluation Successfully");
       // driver.element().performTouchAction().swipeElementIntoView(scrollView, viewMore_viewLess, TouchActions.SwipeDirection.UP);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1=509;
        int startY1=1504;
        int endX1=524;
        int endY1=716;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        driver.element().isElementDisplayed(redemption_fees);
        Report.ReportManager.LogResult("micPass", "Display redemption_fees", "Displayed redemption_fees Successfully");
       driver.element().click(viewMore_viewLess);
        driver.element().isElementDisplayed(inception_Price);
        Report.ReportManager.LogResult("micPass", "Display inception_Price", "Displayed inception_Price Successfully");
        //driver.element().touch().swipeElementIntoView(scrollView, change_since_Inception, TouchActions.SwipeDirection.UP);
       /* touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();*/
        utils.MoveToByCoordinates(driver,505,1490,524,259);
        driver.element().isElementDisplayed(fund_Currency);
        Report.ReportManager.LogResult("micPass", "Display fund_Currency", "Displayed fund_Currency Successfully");
        driver.element().isElementDisplayed(inception_Date);
        Report.ReportManager.LogResult("micPass", "Display inception_Date", "Displayed inception_Date Successfully");
        driver.element().isElementDisplayed(change_since_Inception);
        Report.ReportManager.LogResult("micPass", "Display change_since_Inception", "Displayed change_since_Inception Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on  KeyInformation Tab")
    public CompareFundPage click_KeyInformationTab() {
        driver.element().click(keyInformation);
        Report.ReportManager.LogResult("micPass", "Click on keyInformation Tab", "Clicked The keyInformation Tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Funtionality of KeyInformation Tab")
    public CompareFundPage verify_Functionality_KeyInformationTab() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        utils.MoveToByCoordinates(driver,505,1490,524,259);
        driver.element().isElementDisplayed(min_Redemption);
        Report.ReportManager.LogResult("micPass", "Display min_Redemption", "Displayed min_Redemption Successfully");
        driver.element().isElementDisplayed(last_Pricing_Date);
        Report.ReportManager.LogResult("micPass", "Display last_Pricing_Date", "Displayed last_Pricing_Date Successfully");
        driver.element().isElementDisplayed(min_Level_Fund_Amount);
        Report.ReportManager.LogResult("micPass", "Display min_Level_Fund_Amount", "Displayed min_Level_Fund_Amount Successfully");
        driver.element().isElementDisplayed(min_Subscription);
        Report.ReportManager.LogResult("micPass", "Display min_Subscription", "Displayed min_Subscription Successfully");
        driver.element().isElementDisplayed(min_Additional_Subscription);
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on  KeyInformation Tab")
    public CompareFundPage click_FundObjectiveTab() {
        driver.element().click(fund_Objective);
        Report.ReportManager.LogResult("micPass", "Click on fund_Objective Tab", "Clicked The fund_Objective Tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on  My Suitability Tab")
    public CompareFundPage click_MySuitabilityTab() {
        driver.element().click(my_Suitability);
        Report.ReportManager.LogResult("micPass", "Click on my_Suitability Tab", "Clicked The my_Suitability Tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Funtionality of KeyInformation Tab")
    public CompareFundPage verify_Functionality_MySuitabilityTab() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        utils.MoveToByCoordinates(driver,495,1225,524,245);
        driver.element().isElementDisplayed(rsik_AppetiteLevel);
        Report.ReportManager.LogResult("micPass", "Display rsik_AppetiteLevel", "Displayed rsik_AppetiteLevel Successfully");
        driver.element().isElementDisplayed(desire_Subscribe);
        Report.ReportManager.LogResult("micPass", "Display desire_Subscribe", "Displayed desire_Subscribe Successfully");
        driver.element().isElementDisplayed(investive_Objective);
        Report.ReportManager.LogResult("micPass", "Display investive_Objective", "Displayed investive_Objective Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on  My Suitability Tab")
    public CompareFundPage click_Terms_Conditions_Tab() {
       click_FundObjectiveTab();
        click_MySuitabilityTab();
       // driver.element().performTouchAction().swipeElementIntoView(horiZontalView, my_Suitability, TouchActions.SwipeDirection.LEFT);
        driver.element().click(termsAndConditions);
        Report.ReportManager.LogResult("micPass", "Click on my_Suitability Tab", "Clicked The my_Suitability Tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Funtionality of Terms&Conditions Tab")
    public CompareFundPage verify_Functionality_Terms_Condition_Tab() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        utils.MoveToByCoordinates(driver,495,1225,524,245);
        driver.element().isElementDisplayed(terms_Condition_Selected);
        Report.ReportManager.LogResult("micPass", "Display terms_Condition_Selected", "Displayed terms_Condition_Selected Successfully");
        driver.element().isElementDisplayed(terms_Condition_Comparable);
        Report.ReportManager.LogResult("micPass", "Display terms_Condition_Comparable", "Displayed terms_Condition_Comparable Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Verify Funtionality of Invest Tab for Each InvestmentFund")
    public CompareFundPage verify_Functionality_Investment_Tab_EachFund() {
        ReportManager = new ReportManager(driver);
        driver.element().isElementDisplayed(investBtn_FirstFund);
        Report.ReportManager.LogResult("micPass", "Display investBtn_FirstFund", "Displayed investBtn_FirstFund Successfully");
        driver.element().isElementDisplayed(investBtn_SecondFund);
        Report.ReportManager.LogResult("micPass", "Display investBtn_SecondFund", "Displayed investBtn_SecondFund Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
}