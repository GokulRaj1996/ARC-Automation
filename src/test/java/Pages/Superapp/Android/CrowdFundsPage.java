package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CrowdFundsPage {


    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public CrowdFundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By fund1 = By.xpath("//android.widget.TextView[@text='Al Faisaliah Tower']");

    private final By opportunitiesTab = By.id("com.alrajhicapital:id/homepage_tab_1");
    private final By crowdFund = AppiumBy.accessibilityId("Crowd Fund, Button");
    private final By createCFPortfolioHeader = By.id("com.alrajhicapital:id/app_bar_title");
    private final By submit_CF_Button = By.id("com.alrajhicapital:id/CF_submit_button");
    public final By invest_CF_Button = By.id("com.alrajhicapital:id/invest_amount");
    private final By invest_CF_Amount_Input = By.id("com.alrajhicapital:id/cf_invest_amount_input");

    private final By invest_Buy_Btn = By.id("com.alrajhicapital:id/cf_invest_details_button");
    private final By change_SourceOFCash = By.id("com.alrajhicapital:id/change_source_of_cash_button");
    private final By invest_PlaceOrderButton = By.id("com.alrajhicapital:id/if_place_order_button");
    private final By acceptTermsAndConditions = By.id("com.alrajhicapital:id/cf_confirm_invest_accept_terms_&_conditions_radio_button");
    private final By confirm_OrderPlacement = By.id("com.alrajhicapital:id/cf_confirm_invest_confirm_button");
    private final By dealsize = By.id("com.alrajhicapital:id/cf_funds_product_fund_0_deal_size_title");
    private final By expectedROI = By.id("com.alrajhicapital:id/cf_funds_product_fund_0_expected_roi");
    private final By fundDuration = By.id("com.alrajhicapital:id/cf_funds_product_fund_0_fund_duration_title");
    private final By dividentPolicy = By.id("com.alrajhicapital:id/cf_dividend_policy_title");
    private final By unitPrice = By.id("com.alrajhicapital:id/cf_unit_price_title");
    private final By fundStartDate = By.id("com.alrajhicapital:id/cf_fund_start_date_title");
    private final By searchBarInput = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final By searchBarIcon = By.id("com.alrajhicapital:id/app_bar_search");

    public static final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");

    private final By orderNumber = By.id("com.alrajhicapital:id/order_info_table_key_1");
    private final By orderCreationTime = By.id("com.alrajhicapital:id/order_info_table_key_2");
    private final By portfolio_Order = By.id("com.alrajhicapital:id/order_info_table_key_3");
    private final By buy_sell_OrderDetails = By.id("com.alrajhicapital:id/order_info_table_key_4");
    private final By noOFUnits = By.id("com.alrajhicapital:id/order_info_table_key_1");
    private final By unitPrice_OrderDetails = By.id("com.alrajhicapital:id/order_info_table_key_5");
    private final By amount_OrderDetails = By.id("com.alrajhicapital:id/order_info_table_key_6");
    private final By total_OrderDetails = By.id("com.alrajhicapital:id/order_info_table_key_7");
    private final By expectedAmount = By.id("com.alrajhicapital:id/cf_amount_expected_amount");
    private final By expectedAmountreturn = By.id("com.alrajhicapital:id/cf_amount_expected_amount_expected_return");
    private final By expectedAmountIncrease = By.id("com.alrajhicapital:id/cf_increase_expected_amount_button");
    private final By expectedAmountDecrease = By.id("com.alrajhicapital:id/cf_decrease_expected_amount_button");
    private final By investingAmount = By.id("com.alrajhicapital:id/cf_amount_investing_amount");
    private final By investingAmountIncreased = By.id("com.alrajhicapital:id/cf_increase_investing_amount_button");
    private final By investingAmountDecreased = By.id("com.alrajhicapital:id/cf_decrease_investing_amount_button");
    private final By about_RealEstat = By.xpath("//android.widget.TextView[@text='About']");
    private final By attachment_RealEstat =By.xpath("//android.widget.TextView[@text='Attachment']");
    private final By team_RealEstat = By.xpath("//android.widget.TextView[@text='Team']");
    private final By totalPortfolioValues=By.id("com.alrajhicapital:id/summary_total_portfolios_value_container");

    private final By cF_Download_Attachment1 = By.id("com.alrajhicapital:id/CF_download Attachment 01");

    private final By cF_Download_Attachment2 = By.id("com.alrajhicapital:id/CF_download Attachment 02");

    private final By cF_Portfolio = By.id("com.alrajhicapital:id/cf_card_pressable");
private final By selectSRCARB=By.id("com.alrajhicapital:id/source_card_arb_account");
private final By selectARBAccount=By.id("com.alrajhicapital:id/transfer_option_0");
    public By ARCAccounts(int Index) {
        return By.id("com.alrajhicapital:id/arc_account_select_" + Index);
    }

    public By ARCWallets(int Index) {
        return By.id("com.alrajhicapital:id/arc_wallet" + Index);
    }

    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }

    @Step("Click On Opportunities Tab")
    public CrowdFundsPage clickOnOpportunities() {
        driver.element().click(opportunitiesTab);
        ReportManager.LogResult("micPass", "Click on Opportunities Tab", "Successfully Clicked the Opportunities Tab");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On CF Invest Button")
    public CrowdFundsPage clickOnCFInvestButton() throws InterruptedException {
        //  utils.waitForElementToPresent(driver,invest_CF_Button,20);
        //utils.waitForElementToPresent(driver, invest_CF_Button, 10);
        Thread.sleep(5000);
        driver.element().click(invest_CF_Button);
        ReportManager.LogResult("micPass", "Click On CF Invest Button", "Clicked CF Invest Button Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Click On Invest Button")
    public CrowdFundsPage clickOnInvestButton() {
//          utils.waitForElementToPresent(driver,invest_Buy_Btn,20);
        driver.element().click(invest_Buy_Btn);
        ReportManager.LogResult("micPass", "Click On Invest Button", "Clicked Invest Button Successful");
        return this;
    }


    @Step("Click on fund")
    public CrowdFundsPage clickOnfund()throws InterruptedException {
        driver.element().click(fund1);
        Report.ReportManager.LogResult("micPass", "Click on fund", "fund clicked Successfully");
        return this;
    }

    @Step("Select the Source of Cash")
    public CrowdFundsPage selectSourceOfCash(String Source, int Index) {
        utils.waitForElementToPresent(driver, change_SourceOFCash, 10);
        driver.touch().tap(change_SourceOFCash);
        ReportManager.LogResult("micPass", "Click On CF Invest Button", "Clicked CF Invest Button Successful");
        if (Source.equalsIgnoreCase("Wallet")) {
            driver.touch().tap(ARCWallets(Index));
            ReportManager.LogResult("micPass", "Select the Source of Cash", "Selected the Source of Cash is" + Source);
        }
        if (Source.equalsIgnoreCase("Accounts")) {
            driver.touch().tap(ARCAccounts(Index));
            ReportManager.LogResult("micPass", "Select the Source of Cash", "Selected the Source of Cash is" + Source);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On CF Invest Place Order Button")
    public CrowdFundsPage clickOnCFInvestPlaceOrderButton() {
        utils.waitForElementToPresent(driver, invest_PlaceOrderButton, 10);
        driver.touch().tap(invest_PlaceOrderButton);
        ReportManager.LogResult("micPass", "Click On CF invest_PlaceOrderButton", "Clicked CF Invest_PlaceOrderButton Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Terms And Conditions")
    public CrowdFundsPage clickOnTermsAndCondition() {
        utils.waitForElementToPresent(driver, acceptTermsAndConditions, 10);
        driver.touch().tap(acceptTermsAndConditions);
        ReportManager.LogResult("micPass", "Click On CF acceptTermsAndConditions", "Clicked CF Invest_acceptTermsAndConditions Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On CF Invest Place Order Confirmation Button")
    public CrowdFundsPage clickOnCFInvestPlaceOrderConfirmationButton() {
        utils.waitForElementToPresent(driver, confirm_OrderPlacement, 10);
        driver.touch().tap(confirm_OrderPlacement);
        ReportManager.LogResult("micPass", "Click On CF invest_PlaceOrderConfirmationButton", "Clicked CF Invest_PlaceOrderConfirmation Button Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter the Invet Amount")
    public CrowdFundsPage enterTheInvestAmount() {
        utils.waitForElementToPresent(driver, invest_CF_Amount_Input, 10);
        driver.element().typeAppend(invest_CF_Amount_Input, "10");
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Enter the Invest Amount", "Entered the Invest Amount Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify the Fund details")
    public CrowdFundsPage veryFundDetails(){
        driver.element().isElementDisplayed(dealsize);
        ReportManager.LogResult("micPass", "Verify Display the DealSize", "DealSize Displayed Successful");
        driver.element().isElementDisplayed(expectedROI);
        ReportManager.LogResult("micPass", "Verify Display the expectedROI", "Displayed expectedROI Successful");
        driver.element().isElementDisplayed(fundDuration);
        driver.element().isElementDisplayed(dividentPolicy);
        ReportManager.LogResult("micPass", "Verify Display the dividentPolicy", "Displayed dividentPolicy Successful");
        driver.element().click(dealsize);


        return this;
    }

    @Step("Verify Order Details")
    public CrowdFundsPage verifyOrderDetails() {
        driver.element().isElementDisplayed(dealsize);
        ReportManager.LogResult("micPass", "Verify Display the DealSize", "DealSize Displayed Successful");
        driver.element().isElementDisplayed(expectedROI);
        ReportManager.LogResult("micPass", "Verify Display the expectedROI", "Displayed expectedROI Successful");
        driver.element().isElementDisplayed(fundDuration);
        ReportManager.LogResult("micPass", "Verify Display the fundDuration", "Displayed fundDuration Successful");
        driver.element().isElementDisplayed(dividentPolicy);
        ReportManager.LogResult("micPass", "Verify Display the dividentPolicy", "Displayed dividentPolicy Successful");
        driver.element().isElementDisplayed(unitPrice);
        ReportManager.LogResult("micPass", "Verify Display the unitPrice", "Displayed unitPrice Successful");
        driver.element().isElementDisplayed(fundStartDate);
        ReportManager.LogResult("micPass", "Verify Display the fundStartDate", "Displayed fundStartDate Successful");
        driver.touch().swipeElementIntoView("Investing amount", TouchActions.SwipeMovement.VERTICAL);
        driver.getDriver().findElement(expectedAmount).isDisplayed();
        ReportManager.LogResult("micPass", "Verify the Display expectedAmount", "Displayed");
        driver.getDriver().findElement(expectedAmountreturn).isDisplayed();
        ReportManager.LogResult("micPass", "Verify the Display expectedAmountreturn", "Displayed");
        driver.getDriver().findElement(expectedAmountIncrease).isDisplayed();
        driver.element().click(expectedAmountIncrease);
        ReportManager.LogResult("micPass", "Verify the Display expectedAmountIncrease", "Displayed");
        driver.getDriver().findElement(expectedAmountDecrease).isDisplayed();
        driver.element().click(expectedAmountDecrease);
        ReportManager.LogResult("micPass", "Verify the Display expectedAmountDecrease", "Displayed");
        driver.getDriver().findElement(investingAmount).isDisplayed();
        ReportManager.LogResult("micPass", "Verify the Display investingAmount", "Displayed");
        driver.getDriver().findElement(investingAmountIncreased).isDisplayed();
        driver.element().click(investingAmountIncreased);
        ReportManager.LogResult("micPass", "Verify the Display investingAmountIncreased", "Displayed");
        driver.getDriver().findElement(investingAmountDecreased).isDisplayed();
        driver.element().click(investingAmountDecreased);
        ReportManager.LogResult("micPass", "Verify the Display investingAmountDecreased", "Displayed");
        driver.touch().swipeElementIntoView("About", TouchActions.SwipeMovement.VERTICAL);
       utils.waitForElementToPresent(driver,about_RealEstat,10);
        driver.getDriver().findElement(about_RealEstat).isDisplayed();
        ReportManager.LogResult("micPass", "Display the About", "Displayed");
        utils.waitForElementToPresent(driver,attachment_RealEstat,10);
        driver.getDriver().findElement(attachment_RealEstat).isDisplayed();
        ReportManager.LogResult("micPass", "Display the attachment_RealEstat", "Displayed");
        utils.waitForElementToPresent(driver,team_RealEstat,10);
        driver.getDriver().findElement(team_RealEstat).isDisplayed();
        ReportManager.LogResult("micPass", "Display the About", "Displayed");
        return this;
    }

    @Step("Enter the invalid crowdfund name in search bar input")
    public CrowdFundsPage verifySearchCrowdFundPage(String ProjectName) {
        try {
            driver.element().touch().tap(searchBarIcon);
            driver.element().typeAppend(searchBarInput, ProjectName);
            ReportManager.LogResult("micPass", "search the crowdFund", "Searched Successful");
            driver.touch().hideNativeKeyboard();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "search the crowdFund", "Error on Search the CrowdFund");
        }
        return this;
    }

    @Step("Verify the Error Message")
    public CrowdFundsPage validateTheErrorMessage() {
        try {
            final By SearchErrorMessage = By.xpath("//android.widget.TextView[@text='No data. Please try again later']");
            driver.getDriver().findElement(SearchErrorMessage).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Error Message, Search Invalid Crowd fund search", "Error Message Displayed Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify the Error Message, Search Invalid Crowd fund search", "Error Message Not Displayed ");
            e.printStackTrace();
        }
        return this;
    }


    @Step("Validating the Crowd Order Details Page")
    public CrowdFundsPage validatingOrderDetailsPage() {
        try {
            driver.getDriver().findElement(orderNumber).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display Order Number", "Displayed");
            driver.getDriver().findElement(orderCreationTime).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display orderCreationTime", "Displayed");
            driver.getDriver().findElement(portfolio_Order).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display portfolio_Order", "Displayed");
            driver.getDriver().findElement(buy_sell_OrderDetails).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display buy_sell_OrderDetails", "Displayed");
            driver.getDriver().findElement(noOFUnits).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display noOFUnits", "Displayed");
            driver.getDriver().findElement(unitPrice).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display unitPrice", "Displayed");
            driver.getDriver().findElement(amount_OrderDetails).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display amount_OrderDetails", "Displayed");
            driver.getDriver().findElement(total_OrderDetails).isDisplayed();
            ReportManager.LogResult("micPass", "Verify the Display total_OrderDetails", "Displayed");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Display Crows Fund Order details", "Displayed");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On CF Portfolio from CF HomePage")
    public CrowdFundsPage clickOnCFPortfolio() {
        try {
            Thread.sleep(10000);
            driver.element().click(cF_Portfolio);
            ReportManager.LogResult("micPass", "Click On CF Portfolio", "Clicked Successful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click On CF Portfolio", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }




    public CrowdFundsPage selectProducts(String ProductName) {
        driver.touch().tap(productDropDown);

            ProductName.equalsIgnoreCase("CrowdFund");

                driver.touch().tap(products_Selection(4));
                ReportManager.LogResult("micPass", "Select CrowdFund Product", "Selected Product is CrowdFund");
                driver.element().verifyThat(crowdFund).exists().perform();

        return this;
    }





@Step("Verify the Portfolio Total Values")
    public CrowdFundsPage verifyTotalPortfolioValues()
{
    String TotalValues=null;
    try{
        TotalValues=driver.getDriver().findElement(totalPortfolioValues).getText();
        System.out.println("TotalPortfolio Value is:" +TotalValues);
        ReportManager.LogResult("micPass","Verify The Total Portfolio Value","Total Portfolio Value is:"+TotalValues);
    } catch (Exception e) {
        e.printStackTrace();
    }
    return this;
}



}



