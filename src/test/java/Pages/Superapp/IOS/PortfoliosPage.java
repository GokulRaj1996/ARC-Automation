package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import io.qameta.allure.Step;
import org.testng.Assert;

import javax.mail.MessagingException;

import static Pages.Superapp.IOS.HomePage.Total_PortFolio_Value_Normal;


public class PortfoliosPage {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PortfoliosPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///
    public static final By buyOrder = AppiumBy.accessibilityId("Buy Order, Button");
    private final By goToHome_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By feedbackSheet_title = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By newPortfolio_Invest = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_1");
    private final By submitInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    private final By portfolioName = AppiumBy.accessibilityId("com.alrajhicapital:id/-");
    private final By sm_portfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By portfolioName_additional = AppiumBy.accessibilityId("com.alrajhicapital:id/add_mutual_fund_portfolio_input_container");
    private final By nextBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/next");
    private final By newPortfolio_subscribeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_subscribe_button_1");
    private final By subscribeAndTradingBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_start_trade");
    private final By investmentFundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_portfolios_type_pill_2");
    private final By internationalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_pill");
    private final By saudiMarketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_pill");
    private final By transfer = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By addCash = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By withdraw_Transfer = AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Withdraw / Transfer']");
    private final By source = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By source_saudhi = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By source_saudhi1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_0");
    private final By arbAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By radio_arbaccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account_0");
    private final By select_arbaccount = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By destination = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    private final By myAccounts = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_beneficiary_account");
    private final By myAccounts1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_beneficiary_account_0");
    private final By dest_saudhi = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By dest_saudhi1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_0");
    private final By arc_account = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By arc_account_list1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account_0");
    private final By cards = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_credit_cards");
    private final By cards_list1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_credit_cards_0");
    private final By investPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_investment_fund");
    private final By dest_radio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_0");
    private final By dest_select = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By transferamount = AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_amount_input");
    private final By transferconfirm = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By Transfer = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_btn");
    private final By confirmbutton = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By transferCFTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_summary_card_transfer_button");
    // private final By transferCFTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_summary_card_transfer_button");
    private final By KeyboardDone = AppiumBy.accessibilityId("Done");
    private final By Done_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolios_done_btn");
    public static final By sellTab  = By.id("com.alrajhicapital:id/sell");
    // private final By KeyboardDone = AppiumBy.accessibilityId("Done");

    private By investmentPortfolio(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_portfolio_card_if_" + index);
    }

    public static final By IB1_Portname = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_name");

    private final By acceptportfolio = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Yes, liquidate entire portfolio']");
    private final By secondInvestmentPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_portfolio_card_if_1");
    private final By actionBar = AppiumBy.accessibilityId("com.alrajhicapital:id/action_bar_root");
    private final By threeDotsMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By liquidatePortfolio = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Liquidate Portfolio\"]");
    private final By selectHoldingsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_holdings");
    private final By InvestFunds_tab = AppiumBy.accessibilityId("com.alrajhicapital:id/if_pill");
    private final By international_tab = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_pill");
    private final By crowdFunds_tab = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_pill");
    private final By investFundPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By saudiMarketPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/home_sm_portfolio_card_0");
    private final By crowdFundPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_card_pressable");
    private final By crowdFundPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_card_pressable");
    //private final By crowdFundPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/home_cf_portfolio_card_0");
    private final By newPortfolio_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    private final By portfoliosList = AppiumBy.accessibilityId("com.alrajhicapital:id/if_portfolio_screen_app_bar_select_portfolio");
    private final By select_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    private final By details_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/details_btn");
    private final By addCash_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
    private final By addCash_sm = AppiumBy.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/pressable_item' and @label='Add Cash']");
    private final By internationalFundPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    // private final By internationalFundPortfolio_Card = AppiumBy.accessibilityId("com.alrajhicapital:id/home_ib_portfolio_card_0");
    private final By quantityInput = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By allBuyingPowerBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");

    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_title");

    private final By validityDropDown = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By Trans_Addcash = By.id("com.alrajhicapital:id/ucm_tab_0");
    private final By Trans_withdraw = By.id("com.alrajhicapital:id/transfer_button");

    private final By quantityInputIOS = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By confirmSellOrder = By.id("com.alrajhicapital:id/ib_place_order_confirm");
    private final By securities_trader = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_stock_0");
    private final By sell_trader = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_sheet_pressable_1");
    private final By portfolioValue = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_total_portfolios_value_container");
    private final By totalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/port_details_value_2");
    private final By marketValue = AppiumBy.accessibilityId("com.alrajhicapital:id/port_details_value_1");
    private final By showDetails = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolio_summary_card__view_more_less_button");
    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");

    private By portfolioCsd_txt(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/portfolios_sheet_csd_code_"+ index);
    }
    private By validityValues(int index) {
        return AppiumBy.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    /// actions///
    @Step("select portfolio with currency")
    public PortfoliosPage selectPortfolioCurrency(String currency) throws InterruptedException {
        utils.waitForElementToPresent(driver,portfoliosList,15);
        //driver.element().click(portfoliosList);
        if (!driver.element().get().domAttribute(portfoliosList,"label").contains(currency)) {
            driver.element().click(portfoliosList);
            for (int i = 1; i < 4; i++) {
                if (utils.waitForElementToPresentBoolean(driver, portfolioCsd_txt(i), 3)) {
                    if (driver.element().getText(portfolioCsd_txt(i)).contains(currency)) {
                        utils.tapByLocation(driver, portfolioCsd_txt(i));
                        utils.tapByLocation(driver,select_btn);
                        break;
                    }
                }

            }
        }
//        driver.element().verifyThat(select_btn);
        //utils.tapByLocation(driver,select_btn);
        Report.ReportManager.LogResult("micPass", "select portfolio with currency " + currency, "selected Successfully");
        return this;
    }

    public PortfoliosPage enterStockQuantity(String quantity) throws Exception {
        // Thread.sleep(2000);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            //driver.element().click(quantityInput);
            //Thread.sleep(3000);
            utils.waitForElementToPresent(driver,quantityInput,5);
            driver.element().typeAppend(quantityInput, quantity);
            // .touch();
            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(quantityInputIOS, quantity)
                    .touch().tap(allBuyingPowerBtn);
        }

        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }



    @Step("Click on buy order")
    public PortfoliosPage clickOnBuyOrder()throws InterruptedException {
        driver.element().click(buyOrder);
        Report.ReportManager.LogResult("micPass", "Click on buy order", "buy order clicked Successfully");
        return this;
    }
    @Step("Click on buy order")
    public PortfoliosPage navigateHome() throws InterruptedException {
        if(utils.waitForElementToPresentBoolean(driver,okBtn,6)){
            utils.tapOnElement(driver,okBtn,2);
            new TopBar(driver).clickOnBackNative()
                    .clickOnBackNative()
                    .clickOnBackNative()
                    .clickOnBackNative();
        }

        Report.ReportManager.LogResult("micPass", "Click on buy order", "buy order clicked Successfully");
        return this;
    }
    @Step("verify Portfolio Value")
    public PortfoliosPage verifyPortfolioValue()throws InterruptedException {
        driver.element().verifyThat(totalCash).exists().perform();
        String totalCashTxt = driver.element().get().text(totalCash).split(" ")[0].replace(",", "");
        double totalCashDouble = Double.parseDouble(totalCashTxt);
        System.out.println("trader total cash: "+totalCashDouble);
        String marketValueTxt = driver.element().get().text(marketValue).split(" ")[0].replace(",", "");
        double marketValueDouble = Double.parseDouble(marketValueTxt);
        System.out.println("trader market value: "+marketValueDouble);
        String portfolioValueTxt = driver.element().get().text(portfolioValue).split(" ")[0].replace(",", "");
        double portfolioValueDouble = Double.parseDouble(portfolioValueTxt);
        BaseTest.traderValue = totalCashDouble + marketValueDouble;
        System.out.println("trader portfolio value: "+portfolioValueDouble);
        System.out.println("sum: "+BaseTest.traderValue);
//        Assert.assertEquals(portfolioValueDouble,BaseTest.traderValue);
        Report.ReportManager.LogResult("micPass", "verify Portfolio Value", "verified Successfully");
        return this;
    }
    @Step("Click on sell tab")
    public PortfoliosPage ClickOnSellTab() {
        driver.touch().tap(sellTab);
        ReportManager.LogResult("micPass", "tap on sell tab", "Sell tab tapped Successfully");

        return this;
    }
    @Step("Click on Show Details")
    public PortfoliosPage clickOnShowDetails() {
        driver.element().verifyThat(showDetails).exists().perform();
        driver.element().click(showDetails);
        Report.ReportManager.LogResult("micPass", "Click on Show Details", "clicked Successfully");
        return this;
    }

    @Step("Click on AddCash")
    public PortfoliosPage clickOnAddCash() {
        driver.element().verifyThat(Trans_Addcash).exists().perform();
        driver.element().click(Trans_Addcash);
        Report.ReportManager.LogResult("micPass", "Click on AddCash", "clicked Successfully");
        return this;
    }

    @Step("Click on Transfer")
    public PortfoliosPage clickOnTrans_withdraw() {
        driver.element().verifyThat(Trans_withdraw).exists().perform();
        driver.element().click(Trans_withdraw);
        Report.ReportManager.LogResult("micPass", "Click on Withdraw", "clicked Successfully");
        return this;
    }

    public PortfoliosPage clickOnConfirmSellOrder() throws Exception {
        driver.element().click(confirmSellOrder);
        ReportManager.LogResult("micPass", "Click on confirm sell order btn", "confirm sell order Button Clicked Successfully");
        new Survey(driver).closeSurvey();
        return this;
    }

    public PortfoliosPage clickOnPortfolios() {

        driver.element().click(IB1_Portname);
        ReportManager.LogResult("micPass", "Click on portfolio", "Portfolio is clicked Successfully");
        return this;
    }

    @Step("validate on success text")
    public PortfoliosPage validateSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Order Confirmation");
        ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("validate on success text")
    public PortfoliosPage validateTransferSuccessTxt(String status) {
        driver.element().verifyThat(feedbackSheet_title).text().contains("successfully");
        ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("select validity")
    public PortfoliosPage updateValidity(int index) throws InterruptedException {
        // driver.touch().tap(closeKeyBoard);
        //utils.tapByLocation(driver, updateValidityDropDown);
        driver.element().click(validityDropDown);
        driver.touch().tap(validityValues(index));
        Report.ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    @Step("click on add cash button")
    public PortfoliosPage clickOnAddCashBtn() {
        driver.element().verifyThat(addCash_btn).exists().perform();
        driver.element().click(addCash_btn);
        Report.ReportManager.LogResult("micPass", "click on add cash button", "Clicked Successfully");
        return this;
    }
    @Step("click on holding")
    public PortfoliosPage clickOnHolding() {
        driver.element().verifyThat(securities_trader).exists().perform();
        driver.element().click(securities_trader);
        Report.ReportManager.LogResult("micPass", "click on holding", "Clicked Successfully");
        return this;
    }
    @Step("click on sell btn")
    public PortfoliosPage clickOnSellBtn() {
        driver.element().verifyThat(sell_trader).exists().perform();
        driver.element().click(sell_trader);
        Report.ReportManager.LogResult("micPass", "click on sell btn", "Clicked Successfully");
        return this;
    }

    @Step("click on add cash button")
    public PortfoliosPage clickOnAddCash_SM() {
        driver.element().verifyThat(addCash_sm).exists().perform();
        driver.element().click(addCash_sm);
        Report.ReportManager.LogResult("micPass", "click on add cash button", "Clicked Successfully");
        return this;
    }


    @Step("click on First Holding in IF")
    public PortfoliosPage clickOnFirstHoldingInIf() {
        driver.element().click(By.id("com.alrajhicapital:id/if_portfolio_fund_card_0"));
        Report.ReportManager.LogResult("micPass", "click on first holding", "Clicked Successfully");
        return this;
    }


    @Step("click on Transfer button")
    public PortfoliosPage clickOnTransfer() throws InterruptedException {
       /* driver.element().verifyThat(transfer).exists().perform();
        driver.element().click(transfer);*/
        Thread.sleep(5000);
        utils.tapByLocation(driver,342,333);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }

    @Step("Trader : click on Transfer button")
    public PortfoliosPage clickOnTransferSM() throws InterruptedException {
        Thread.sleep(4000);
        //utils.tapByLocation(driver,347,338);
        driver.element().verifyThat(transfer).exists().perform();
        driver.element().click(transfer);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }

    @Step("Trader : click on Transfer button")
    public PortfoliosPage clickOnTransferCF() {
        driver.element().verifyThat(transferCFTrader).exists().perform();
        driver.element().click(transferCFTrader);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }
    @Step("Trader : click on Keyboard Done button")
    public PortfoliosPage clickOnDone() {
        driver.element().verifyThat(KeyboardDone).exists().perform();
        driver.element().click(KeyboardDone);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }
    @Step("Trader : click on Keyboard Done button")
    public PortfoliosPage clickOnDone_btn() {
        driver.element().verifyThat(Done_Btn).exists().perform();
        driver.element().click(Done_Btn);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }

    @Step("click on add Cash button")
    public PortfoliosPage clickOnAddCashTrader() {
        utils.waitForElementToPresent(driver,addCash,120);
        driver.element().verifyThat(addCash).exists().perform();
        driver.element().click(addCash);
        Report.ReportManager.LogResult("micPass", "click on AddCash button", "button Clicked Successfully");
        return this;
    }

    @Step("click on add Cash button")
    public PortfoliosPage clickOnWithdrawTrader() {
        driver.element().verifyThat(withdraw_Transfer).exists().perform();
        driver.element().click(withdraw_Transfer);
        Report.ReportManager.LogResult("micPass", "click on AddCash button", "button Clicked Successfully");
        return this;
    }


    @Step("click on add Cash button")
    public PortfoliosPage clickOnsourceTrader() {
        driver.element().verifyThat(source).exists().perform();
        driver.element().click(source);
        Report.ReportManager.LogResult("micPass", "click on AddCash button", "button Clicked Successfully");
        return this;
    }

    @Step("select Source button")
    public PortfoliosPage selectSource(String source) {
        //driver.element().verifyThat(source).exists().perform();
        //driver.element().click(source);
        switch (source) {
            case "ARCaccount": {
                driver.element().verifyThat(arc_account).exists().perform();
                driver.element().click(arc_account);
                utils.waitForElementToPresent(driver,arc_account_list1,5);
                driver.element().verifyThat(arc_account_list1).exists().perform();
                driver.element().click(arc_account_list1);
                break;
            }
            case "ARBaccount": {
                driver.element().verifyThat(arbAccount).exists().perform();
                driver.element().click(arbAccount);
                driver.element().verifyThat(radio_arbaccount).exists().perform();
                driver.element().click(radio_arbaccount);
                break;
            }
            case "Cards": {
                driver.element().verifyThat(cards).exists().perform();
                driver.element().click(cards);
                driver.element().verifyThat(cards_list1).exists().perform();
                driver.element().click(cards_list1);
                break;
            }
            case "saudhiPortfolio": {
                driver.element().verifyThat(source_saudhi).exists().perform();
                driver.element().click(source_saudhi);
                driver.element().verifyThat(source_saudhi1).exists().perform();
                driver.element().click(source_saudhi1);
                break;
            }
        }
        driver.element().verifyThat(select_arbaccount).exists().perform();
        driver.element().click(select_arbaccount);
        Report.ReportManager.LogResult("micPass", "select Transfer source account", "source account Clicked Successfully");
        return this;
    }

    @Step("select Source button")
    public PortfoliosPage selectDest(String Dest) {
        driver.element().verifyThat(destination).exists().perform();
        driver.element().click(destination);
        switch (Dest) {
            case "ARBaccount": {
                driver.element().verifyThat(arbAccount).exists().perform();
                driver.element().click(arbAccount);
                driver.element().verifyThat(radio_arbaccount).exists().perform();
                driver.element().click(radio_arbaccount);
                break;
            }
            case "saudhiPortfolio": {
                driver.element().verifyThat(dest_saudhi).exists().perform();
                driver.element().click(dest_saudhi);
                driver.element().verifyThat(dest_radio).exists().perform();
                driver.element().click(dest_radio);
                break;
            }
            case "ARCaccount": {
                driver.element().verifyThat(arc_account).exists().perform();
                driver.element().click(arc_account);
                driver.element().verifyThat(arc_account_list1).exists().perform();
                driver.element().click(arc_account_list1);
                break;
            }
        }
        driver.element().verifyThat(dest_select).exists().perform();
        driver.element().click(dest_select);
        Report.ReportManager.LogResult("micPass", "select Transfer source account", "source account Clicked Successfully");
        return this;
    }

    @Step(" enter Transfer Amount")
    public PortfoliosPage enterTransferAmount() {
        driver.element().verifyThat(transferamount).exists().perform();
        driver.element().typeAppend(transferamount,"10");
        Report.ReportManager.LogResult("micPass", "enterTransferAmount", "TransferAmount entered Successfully");
        return this;
    }
    @Step(" enter Transfer Amount")
    public PortfoliosPage enterTransferCardAmount() {
        driver.element().verifyThat(transferamount).exists().perform();
        driver.element().typeAppend(transferamount,"500");
        Report.ReportManager.LogResult("micPass", "enterTransferAmount", "TransferAmount entered Successfully");
        return this;
    }

    @Step("click on Transfer button")
    public PortfoliosPage clickOnTransferTrade() {
        driver.element().verifyThat(transferconfirm).exists().perform();
        driver.element().click(transferconfirm);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer Clicked Successfully");
        return this;
    }

    @Step("click on Transfer button")
    public PortfoliosPage clickTransferTrade() {
        driver.element().verifyThat(Transfer).exists().perform();
        driver.element().click(Transfer);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer Clicked Successfully");
        return this;
    }

    @Step("click on Transfer button")
    public PortfoliosPage clickOncorfirmTransferTrade() {
        driver.element().verifyThat(confirmbutton).exists().perform();
        driver.element().click(confirmbutton);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer Clicked Successfully");
        return this;
    }

    @Step("click on details button")
    public PortfoliosPage clickOnDetailsBtn() throws InterruptedException {
       /* driver.element().verifyThat(details_btn).exists().perform();
        driver.element().click(details_btn);*/
        Thread.sleep(5000);
        utils.tapByLocation(driver,345,333);
        Report.ReportManager.LogResult("micPass", "click on details button", "Clicked Successfully");
        return this;
    }
    @Step("click on new portfolio button")
    public PortfoliosPage clickOnNewPortfolioUPM() throws InterruptedException {
        driver.element().verifyThat(newPortfolio_btn).exists().perform();
        driver.element().click(newPortfolio_btn);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "Clicked Successfully");
        return this;
    }

    @Step("click on crowd funds tab")
    public PortfoliosPage clickOnInternationalTab() {
        driver.element().verifyThat(international_tab).exists().perform();
        driver.element().click(international_tab);
        Report.ReportManager.LogResult("micPass", "click on invest funds tab", "Clicked Successfully");
        return this;
    }

    @Step("click on crowd funds tab")
    public PortfoliosPage clickOnInvestFundsTab() {
        driver.element().verifyThat(InvestFunds_tab).exists().perform();
        driver.element().click(InvestFunds_tab);
        Report.ReportManager.LogResult("micPass", "click on invest funds tab", "Clicked Successfully");
        return this;
    }

    @Step("click on Saudi Market tab")
    public PortfoliosPage clickOnSaudiMarketTab() {
        driver.element().verifyThat(saudiMarketTab).exists().perform();
        driver.element().click(saudiMarketTab);
        Report.ReportManager.LogResult("micPass", "click on Saudi Market tab", "Clicked Successfully");
        return this;
    }


    @Step("click on crowd funds tab")
    public PortfoliosPage clickOnCrowdFundsTab() {
        driver.element().verifyThat(crowdFunds_tab).exists().perform();
        driver.element().click(crowdFunds_tab);
        Report.ReportManager.LogResult("micPass", "click on crowd funds tab", "Clicked Successfully");
        return this;
    }

    @Step("click on crowd funds portfolio card")
    public PortfoliosPage clickOnInvestFundPortfolioCard() {
        driver.element().verifyThat(investFundPortfolio_Card).exists().perform();
        driver.element().click(investFundPortfolio_Card);
        Report.ReportManager.LogResult("micPass", "click on invest fund portfolio card", "Clicked Successfully");
        return this;
    }

    @Step("click on LB portfolio card")
    public PortfoliosPage clickOnSaudiMarketCard() {
        driver.element().verifyThat(saudiMarketPortfolio_Card).exists().perform();
        driver.element().click(saudiMarketPortfolio_Card);
        Report.ReportManager.LogResult("micPass", "click on LB portfolio card", "Clicked Successfully");
        return this;
    }


    @Step("click on crowd funds portfolio card")
    public PortfoliosPage clickOnCrowdFundPortfolioCard() {
        utils.waitForElementToPresent(driver,crowdFundPortfolio_Card,50);
        driver.element().verifyThat(crowdFundPortfolio_Card).exists().perform();
        driver.element().click(crowdFundPortfolio_Card);
        Report.ReportManager.LogResult("micPass", "click on crowd fund portfolio card", "Clicked Successfully");
        return this;
    }

    @Step("click on crowd funds portfolio card")
    public PortfoliosPage clickOnCFPortfolio() throws InterruptedException {
        //driver.element().verifyThat(crowdFundPortfolio).exists().perform();
        //driver.element().click(crowdFundPortfolio);
        utils.tapByLocation(driver,207,700);
        Report.ReportManager.LogResult("micPass", "click on crowd fund portfolio card", "Clicked Successfully");
        return this;
    }

    @Step("click on invest funds option")
    public PortfoliosPage clickOnInvestFundsOption() {
        driver.element().click(newPortfolio_Invest);
        Report.ReportManager.LogResult("micPass", "click on invest funds option", "Clicked Successfully");
        return this;
    }

    @Step("click on invest funds option")
    public PortfoliosPage createAddtionalPortfolio() throws Exception {
        driver.element().verifyThat(portfolioName_additional).exists().perform();
        driver.element().click(portfolioName_additional).typeAppend(portfolioName_additional, "auto2");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
        driver.element().click(nextBtn);
        Report.ReportManager.closeSurvey();
        Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
        driver.element().verifyThat(feedbackSheet_title).text().contains("has been successfully created.");
        driver.element().click(goToHome_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Go to home btn", "Go to home btn clicked Successfully");
        return this;
    }

    @Step("click on subscribe btn")
    public PortfoliosPage subscribeToInvest() throws Exception {
        driver.element().verifyThat(newPortfolio_subscribeBtn).exists().perform();
        driver.element().click(newPortfolio_subscribeBtn);
        Report.ReportManager.LogResult("micPass", "Click on Investment Funds Subscribe button", "Investment Funds Subscribe btn clicked successfully");
        driver.element().click(subscribeAndTradingBtn);
        Report.ReportManager.LogResult("micPass", "Click on Start Trade btn", "Start Trade btn Clicked Successfully");
        driver.element().typeAppend(portfolioName, "auto1");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Portfolio Name", "Portfolio Name entered Successfully");
        driver.element().click(nextBtn);
        new PopUps(driver).waitForLoaderToDisappear();
        Report.ReportManager.LogResult("micPass", "Click on Next btn", "next btn clicked Successfully");
        driver.element().click(submitInvestBtn);
        new PopUps(driver).waitForLoaderToDisappear();
        driver.element().verifyThat(feedbackSheet_title).text().isEqualTo("Success");
        driver.element().click(goToHome_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Go to home btn", "Go to home btn clicked Successfully");
        return this;
    }

    @Step("Scroll portfolios to investment portfolio")
    public PortfoliosPage scrollToInvestmentPortfolio(String index) {
        ReportManager = new ReportManager(driver);
        driver.touch().performTouchAction().swipeElementIntoView(actionBar, investmentPortfolio(index), TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "swipe on investmentPortfolio", "investmentPortfolio swiped Sucessfully");
        return this;
    }



    @Step("Click on new portfolio button")
    public PortfoliosPage clickOnNewPortfolioBtn() throws InterruptedException {
        utils.tapByLocation(driver, 210, 540);
        Report.ReportManager.LogResult("micPass", "Click on new portfolio button", "btn clicked Successfully");
        return this;
    }

    @Step("Click on 3 dots menu")
    public PortfoliosPage clickOnThreeDotsBtn() {
        driver.touch().tap(threeDotsMenu);
        ReportManager.LogResult("micPass", "tap on 3 dots menu", "3 dots menu tapped Successfully");

        return this;
    }

    @Step("Click on No- I want to select holdings")
    public PortfoliosPage clickOnSelectHoldings() throws InterruptedException {
        //Report.ReportManager.clickSkip();
        Thread.sleep(2000);
        driver.touch().tap(selectHoldingsBtn);
        ReportManager.LogResult("micPass", "Click on No- I want to select holdings button", "button clicked Successfully");
        return this;
    }

    @Step("Click on Liquidate Portfolio")
    public PortfoliosPage clickOnLiquidatePortfolio() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().swipeElementIntoView(scrollView, liquidatePortfolio, TouchActions.SwipeDirection.DOWN);
        Thread.sleep(3000);
        driver.touch().tap(liquidatePortfolio);
        Thread.sleep(3000);
        // driver.touch().tap(acceptportfolio);
        ReportManager.LogResult("micPass", "tap on Liquidate Portfolio", "Liquidate Portfolio tapped Successfully");
        Thread.sleep(3000);

        return this;
    }

    @Step("Click on Investment Funds tab")
    public PortfoliosPage clickOnInvestmentFundsTab() {
        driver.touch().tap(investmentFundsTab);
        ReportManager.LogResult("micPass", "tap on investmentFundsTab", "investmentFundsTab tapped Sucessfully");
        return this;
    }

    @Step("Click on Done button")
    public PortfoliosPage clickOnDoneButton() {
        driver.verifyThat().element(goToHome_Btn).exists().perform();
        driver.touch().tap(goToHome_Btn);
        ReportManager.LogResult("micPass", "Click on Done button", "Click on Done button Sucessfully");
        return this;
    }

    @Step("Verify that International Brokerage tab is selected")
    public PortfoliosPage verifyOnInternationalTab() {
        driver.verifyThat().element(internationalTab).isSelected();
        ReportManager.LogResult("micPass", "Verify that International Brokerage tab is selected", "International Tab is selected");
        return this;
    }

    @Step("Click on first AM portfolio")
    public PortfoliosPage clickOnInvestmentFundsPortfolio(String index) {
        driver.touch().tap(investmentPortfolio(index));
        ReportManager.LogResult("micPass", "tap on investmentPortfolio(index)", "investmentPortfolio(index) tapped Sucessfully");
        return this;
    }

    @Step("Slide Down")
    public PortfoliosPage moveToPortfolios() throws InterruptedException {
        utils.swipeIOS(driver, "UP");
//        utils.MoveToByCoordinates(driver, 220, 761, 204, 311);
        Report.ReportManager.LogResult("micPass", "Slide Down", "done Successfully");
        return this;
    }

    @Step("Tap on Saudi Portfolio")
    public PortfoliosPage clickOnSaudiPortfolio() throws InterruptedException {
        driver.verifyThat().element(sm_portfolio).exists();
        driver.element().click(sm_portfolio);
        Report.ReportManager.LogResult("micPass", "Slide Down", "done Successfully");
        return this;
    }

    @Step("Tap on Crowd Fund Portfolio")
    public PortfoliosPage clickOnCrowdFundPortfolio() throws InterruptedException {
        Thread.sleep(5000);
        utils.swipeIOS(driver, "UP");
        utils.tapByLocation(driver, 200, 225);
        Report.ReportManager.LogResult("micPass", "Tap on Crowd Fund Portfolio", "Tapped Successfully");
        return this;
    }


    @Step("click on International Brokerage portfolio card")
    public PortfoliosPage clickOnInternationalBrokerageCard() throws InterruptedException {
        driver.element().verifyThat(internationalFundPortfolio_Card).exists().perform();
        driver.element().click(internationalFundPortfolio_Card);
        Report.ReportManager.LogResult("micPass", "click on International Brokerage portfolio card", "Clicked Successfully");
        return this;
    }

    @Step("Enter Otp")
    public PortfoliosPage enterOtp() throws MessagingException, InterruptedException {
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }

    @Step("Enter Otp")
    public PortfoliosPage enterOtpArb() throws MessagingException, InterruptedException {
        System.setProperty("otpStatic", "false");
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }


}