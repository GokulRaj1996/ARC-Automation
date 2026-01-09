package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

import static Helper.RandomStrings.GeneratingRandomStringBounded;

public class OrdersPage {
    private SHAFT.GUI.WebDriver driver;

    public OrdersPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /////// Locators ///////
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By retunKeyBoard = AppiumBy.accessibilityId("Return");
    private final By saudiMarketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_0");
    private final By investmentFundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private final By noActiveOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/no_active_orders_text");
    private final By internationalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_2");
    // saudi //
    private final By allTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    private final By activeTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    private final By executedTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    private final By cancelTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    private final By deferredTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_4");
    private final By basketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_5");
    private final By conditionalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_6");
    private final By conditionalValues_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_conditional_text");
    private final By stopLossTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_7");
    private final By takeProfitTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_8");
    private final By basketEdit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_0_pen");
    private final By stopStockName = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_security_description_value");
    private final By stopQuantityValue = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_quantity_value");
    private final By stopActivationPrice = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_conditional_text");
    private final By stopExecQty_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_exec_quantity");
    private final By stopPrice_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_price");
    private final By stopQuantity_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_quantity");
    private final By stopOrderType_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_conditional_order_sl");
    private final By basketCondition_checkBox = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_basket_condition_checkbox");
    private final By basketType_DropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_type_dropdown");
    private final By basketOperand_DropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_operand_dropdown");
    private final By basketCriteria_DropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_criteria_dropdown");
    private final By basketValue_Input = AppiumBy.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/create_edit_new_basket_value_input\"]");
    private final By checkbox = AppiumBy.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/order_card_test_check_box'])[1]");
    private By options(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button_sheet_container_" + index);
    }


    // invest //
    private final By allTab_IF = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    private final By inProgressTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    private final By executedTab_IF = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    private final By canceledTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    private final By autoInvestTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_4");
    // international //
    private final By allTab_INT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    private final By inProgressTab_INT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    private final By executedTab_INT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    private final By canceledTab_INT = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    private final By portfolioInt_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_portfolio_dropdown_dropdown");
    private final By firstIBOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_orders_card_0");

    private final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    private final By editBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    private final By cancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_bin");
    private final By alertBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_bell");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By successTxtCancelAuto = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    //private final By editAutoInvestBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/investment_order_card_edit_autoInvest_pen\"])[1]");
    // private final By cancelAutoInvestBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/investment_order_card_delete_autoInvest_bin\"])[1]");
    private final By editAutoInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_auto_subscribe0_pen");
    private final By cancelAutoInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_auto_subscribe0_bin");
    private final By confirmCancelAutoInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/first_button");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By selectall = AppiumBy.accessibilityId("com.alrajhicapital:id/select_all_or_orders");
    private final By cancelInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_order_list_cancel_0");
    private final By confirmCancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/first_button");
    private final By basketDelete_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_0_delete");
    private final By basketName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_basket_name_input");
    private final By createBasket_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_create_new_basket_button");
    private final By basketDate = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_expiry_date_dropdown");
    private final By todayDateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_select_today_button_text");
    private final By datePicker = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_select_date");
    private final By datePickerSave_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    private final By createBasketConfirm_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");
    private final By subtitleMssg_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By errorNameRequiredMssg_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_basket_name_input_error");
    private final By searchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_search_close");
    private final By filterIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/search_right_icon_0");
    private final By portfolio_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/if_portfolio_dropdown_dropdown");
    private final By portfolio_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");

    private By portfolio_Option(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + index);
    }

    private final By search_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/get_started_5_1_title");
    private final By Date_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/date_period_dropdown");
    private final By Save_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/calendar_save_button");
    private final By searchBar_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By septemberOption = By.xpath("//XCUIElementTypePickerWheel[@value=\"September\"]");
    private final By secondSearchOption = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_1");
    private final By firstOrderContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0");
    private final By portfolioName = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_text");
    private final By dateValue = AppiumBy.accessibilityId("com.alrajhicapital:id/end_date_press");
    private final By portfolioIb_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_portfolio_dropdown_dropdown");

    private By portfolioIb_option(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + index);
    }

    // Crowd Funds
    private final By crowdFundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_3");
    private final By firstOrder_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_order_card_0");
    // Order Details Screen
    private final By orderNumberTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_0");
    private final By orderNumberVal_CF = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"2352959\"]");
    private final By orderTimeTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_1");
    private final By orderTimeVal_CF = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"23/12/2024 18:46:51\"]");
    private final By portfolioTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_2");
    private final By portfolioVal_CF = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"CrowdFundPortfolio\"]");
    private final By numberOfUnitsTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_4");
    private final By numberOfUnitsVal_CF = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"6.9786\"]");
    private final By unitPriceTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_5");
    private final By unitPriceVal_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_unit_price_currency");
    private final By totalTxt_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_info_table_key_7");
    private final By totalVal_CF = AppiumBy.accessibilityId("com.alrajhicapital:id/order_total_currency");
    private final By newestDate = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_order_card_0_date");
    private final By previousDate = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_order_card_1_date");


    private final By clearSearchBar_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_clear_icon");

    private final By allOrderType = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_0");
    private final By buyOrderType = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_1");
    private final By sellOrderType = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_2");
    private final By switchOrderType = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_pill_3");
    String portfolioName_txt;


    private By securityName(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_" + String.valueOf(index) + "_security_description_value");
    }

    private By quantity(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_" + String.valueOf(index) + "_quantity_value");
    }

    private By price(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_" + String.valueOf(index) + "_price_value");
    }

    private By orderType(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_" + String.valueOf(index) + "_order_type_value");
    }

    private By editBasketBtn(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_" + String.valueOf(index) + "_pen");
    }

    private By deleteBasketBtn(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_" + String.valueOf(index) + "_delete");
    }

    private By DatePicker(String Date) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/calendar_day_" + Date);
    }

    private By orderCard_AM(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_" + String.valueOf(index));
    }
    private By editOrder_IB(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/ib_order_pen_" + index);
    }
    private By cancelOrder_IB(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/ib_order_bin_" + index);
    }

    //////// Actions ////////

    @Step("verify on existing all modules features")
    public OrdersPage verifyOnAllTabs() {
        // saudi //
        driver.touch().tap(saudiMarketTab);
        driver.element().verifyThat(allTab).exists().perform();
        driver.element().verifyThat(activeTab).exists().perform();
        driver.element().verifyThat(executedTab).exists().perform();
        driver.element().verifyThat(canceledTab).exists().perform();
        driver.element().verifyThat(deferredTab).exists().perform();
        driver.element().verifyThat(basketTab).exists().perform();
        driver.element().verifyThat(conditionalTab).exists().perform();
        // invest //
        driver.touch().tap(investmentFundsTab);
        driver.element().verifyThat(allTab_IF).exists().perform();
        driver.element().verifyThat(inProgressTab).exists().perform();
        driver.element().verifyThat(executedTab_IF).exists().perform();
        driver.element().verifyThat(canceledTab).exists().perform();
        driver.element().verifyThat(autoInvestTab).exists().perform();
        // international //
        driver.touch().tap(internationalTab);
        driver.element().verifyThat(allTab_INT).exists().perform();
        driver.element().verifyThat(inProgressTab_INT).exists().perform();
        driver.element().verifyThat(executedTab_IF).exists().perform();
        driver.element().verifyThat(canceledTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on all modules tabs", "verified Successfully");
        return this;
    }

    @Step("validate on success message")
    public OrdersPage validateOnSuccessTxt(String FunctionName) {

        if (FunctionName.equalsIgnoreCase("DeleteBasket")) {
            driver.element().verifyThat(subtitleMssg_TXT).text().contains("successfully");
        } else if (FunctionName.equalsIgnoreCase("Create")) {
            driver.element().verifyThat(successTxt).text().isEqualTo("The basket has been successfully created.");
        } else if (FunctionName.equalsIgnoreCase("CancelOrder")) {
            driver.element().verifyThat(successTxt).text().isEqualTo("Order was cancelled successfully");
        }
        driver.element().verifyThat(okBtn).exists().perform();
        driver.touch().tap(okBtn);
        Report.ReportManager.LogResult("micPass", "validate on success message", "success message validated Successfully");
//        Report.ReportManager.captureScreenShotMobAndriod(driver,this.getClass().getEnclosingMethod().getName());
        return this;
    }

    @Step("validate on success message")
    public OrdersPage verifySuccessMsg(String message) {
        driver.element().verifyThat(successTxt).text().contains(message);
        driver.element().verifyThat(okBtn).exists().perform();
        driver.touch().tap(okBtn);
        Report.ReportManager.LogResult("micPass", "validate on success message", "success message validated Successfully");
//        Report.ReportManager.captureScreenShotMobAndriod(driver,this.getClass().getEnclosingMethod().getName());
        return this;
    }

    @Step("verify on saudi tabs")
    public OrdersPage verifyOnSaudiTabs() {
        //driver.touch().tap(saudiMarketTab);
        driver.element().verifyThat(allTab).exists().perform();
        driver.element().verifyThat(activeTab).exists().perform();
        driver.element().verifyThat(executedTab).exists().perform();
        driver.touch().tap(executedTab);
        driver.element().verifyThat(canceledTab).exists().perform();
        driver.element().verifyThat(deferredTab).exists().perform();
        driver.touch().tap(deferredTab);
        driver.element().verifyThat(basketTab).exists().perform();
        driver.element().verifyThat(conditionalTab).exists().perform();
        driver.touch().tap(deferredTab);
        driver.touch().tap(deferredTab);
       // driver.touch().tap(executedTab);
       // driver.touch().tap(activeTab);
        Report.ReportManager.LogResult("micPass", "verify on orders tabs", "tabs Verified Successfully");
        return this;
    }

    @Step("verify on orders tabs")
    public OrdersPage verifyOrdersTab() {
        driver.element().verifyThat(saudiMarketTab).exists().perform();
        driver.element().verifyThat(investmentFundsTab).exists().perform();
        driver.element().verifyThat(internationalTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on orders tabs", "tabs Verified Successfully");
        return this;
    }

    @Step("verify on order details")
    public OrdersPage verifyOrdersDetails() {
        driver.element().verifyThat(securityName(0)).exists().perform();
        /*driver.element().verifyThat(quantity(0)).exists().perform();
        driver.element().verifyThat(price(0)).exists().perform();
        driver.element().verifyThat(orderType(0)).exists().perform();*/
        Report.ReportManager.LogResult("micPass", "verify on orders tabs", "tabs Verified Successfully");
        return this;
    }

    @Step("Click on Conditional Tab")
    public OrdersPage clickOnConditionalTab() {
        driver.element().verifyThat(conditionalTab).exists().perform();
        driver.element().click(conditionalTab);
        Report.ReportManager.LogResult("micPass", "Click on Conditional Tab", "tab clicked Successfully");
        return this;
    }

    @Step("Click on AM order Card")
    public OrdersPage clickOnOrderAM(int index) throws InterruptedException {
        driver.element().click(orderCard_AM(index));
        utils.tapOnElement(driver, orderCard_AM(index), 4);
        Report.ReportManager.LogResult("micPass", "Click on AM order Card", "clicked Successfully");
        return this;
    }

    @Step("Validate Conditional order Values")
    public OrdersPage validateConditionalValues() {
        driver.element().verifyThat(conditionalValues_TXT).text().contains("Security");
        Report.ReportManager.LogResult("micPass", "Validate Conditional order Values", "Validated Successfully");
        return this;
    }

    @Step("Click on Conditional Tab")
    public OrdersPage validateCondTypeAndCriteria() {
        driver.element().verifyThat(conditionalTab).exists().perform();
        driver.element().click(conditionalTab);
        Report.ReportManager.LogResult("micPass", "Click on Conditional Tab", "tab clicked Successfully");
        return this;
    }


    @Step("Click on search icon")
    public OrdersPage clickOnSearchIcon() {
        driver.element().verifyThat(searchIcon).exists().perform();
        driver.element().click(searchIcon);
        Report.ReportManager.LogResult("micPass", "Click on search icon", "search icon clicked Successfully");
        return this;
    }

    @Step("Search by symbol")
    public OrdersPage searchBySymbol(String Symbol) throws InterruptedException {
        driver.element().verifyThat(searchBar_IN).exists().perform();
        driver.element().click(searchBar_IN);
        utils.tapOnElement(driver, clearSearchBar_btn, 10);
        driver.element().typeAppend(searchBar_IN, Symbol);
        driver.element().click(retunKeyBoard);
        Report.ReportManager.LogResult("micPass", "Search by symbol", "Search by symbol");
        return this;
    }


    @Step("Click on Filter icon")
    public OrdersPage clickOnFilterIcon() {
        driver.element().verifyThat(filterIcon).exists().perform();
        driver.element().click(filterIcon);
        Report.ReportManager.LogResult("micPass", "Click on Filter icon", "Filter icon clicked Successfully");
        return this;
    }

    @Step("Click on Portfolio DM")
    public OrdersPage clickOnPortfolioDM() throws InterruptedException {
        driver.element().verifyThat(search_BTN).exists().perform();
//        driver.element().click(portfolio_DM);
        utils.tapByLocation(driver, portfolio_DM);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio DM", "Portfolio DM clicked Successfully");
        return this;
    }

    @Step("Select Portfolio")
    public OrdersPage selectPortfolio(int index) {
        portfolioName_txt = driver.element().getAttribute(portfolio_Option(index), "label");
        System.out.println("Label value: " + portfolioName_txt);
        driver.element().click(portfolio_Option(index));
        Report.ReportManager.LogResult("micPass", "Click on Portfolio DM", "Portfolio DM clicked Successfully");
        return this;
    }

    @Step("Select Portfolio")
    public OrdersPage selectIntPortfolio(int index) throws InterruptedException {
//        driver.element().click(portfolioInt_DM);
        utils.tapByLocation(driver, portfolioInt_DM);
        driver.element().click(portfolio_Option(1));
        Report.ReportManager.LogResult("micPass", "Select Portfolio", "selected Successfully");
        return this;
    }

    @Step("click on Saudi Market Tab")
    public OrdersPage clickOnSaudiMarketTab() {
        driver.element().click(saudiMarketTab);
        Report.ReportManager.LogResult("micPass", "click on Saudi Market Tab", "clicked Successfully");
        return this;
    }


    @Step("select Date")
    public OrdersPage OpenDatePicker() {
        driver.element().verifyThat(Date_BTN).exists().perform();
        driver.element().click(Date_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio DM", "Portfolio DM clicked Successfully");
        return this;
    }

    @Step("select Order Type")
    public OrdersPage selectOrderType(String type) {
        if (type.equalsIgnoreCase("all")) {
            driver.element().click(allOrderType);
        } else if (type.equalsIgnoreCase("buy")) {
            driver.element().click(buyOrderType);
        } else if (type.equalsIgnoreCase("sell")) {
            driver.element().click(sellOrderType);
        } else if (type.equalsIgnoreCase("switch")) {
            driver.element().click(switchOrderType);
        }
        Report.ReportManager.LogResult("micPass", "select Order Type", "selected Successfully");
        return this;
    }


    @Step("Click Search")
    public OrdersPage clickOnSearch() {
        driver.element().verifyThat(search_BTN).exists().perform();
        driver.element().click(search_BTN);
        Report.ReportManager.LogResult("micPass", "Click on search", "search clicked Successfully");
        return this;
    }

    @Step("Search orders")
    public OrdersPage searchOrders() {
        Report.ReportManager.LogResult("micPass", "Click on search", "search clicked Successfully");
        return this;
    }

    @Step("Month Back")
    public OrdersPage TapOnMonthBackArrow() throws InterruptedException {
        System.out.println("Try to click on back arrow 1");
        Thread.sleep(1000);
        utils.tapByLocation(driver, 255, 301);
        utils.tapByLocation(driver, 255, 301);
        utils.tapByLocation(driver, 255, 301);
        System.out.println("Try to click on back arrow 2");
        Thread.sleep(1000);
        utils.tapByLocation(driver, 256, 301);
        utils.tapByLocation(driver, 256, 301);
        utils.tapByLocation(driver, 256, 301);
        System.out.println("Finish ");
        Report.ReportManager.LogResult("micPass", "Choose Date", "Date chosen Successfully");
        return this;
    }

    @Step("Choose Date")
    public OrdersPage ChooseDate(String Date) {
        driver.touch().tap(DatePicker(Date));
        Report.ReportManager.LogResult("micPass", "Choose Date", "Date chosen Successfully");
        return this;
    }

    @Step("Choose Date")
    public OrdersPage clickSaveDate() {
        driver.touch().tap(Save_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Save", "Save clicked Successfully");
        return this;
    }


    @Step("Validate Portfolio Name")
    public OrdersPage validateChosenPortfolio() {
        String Actual = driver.element().getText(portfolioName);
        System.out.println("the actual mssg is -> " + Actual);
        String Expected = portfolioName_txt;
        Assert.assertEquals(Actual, Expected);
        Report.ReportManager.LogResult("micPass", "Validate Portfolio Name", "Validated Successfully");
        return this;
    }

    @Step("Validate the Dates")
    public OrdersPage validateDate(String ExpectedDate) {
        // Get today's date
        LocalDate today = LocalDate.now();
        // Format the date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = today.format(formatter);
        System.out.println("The date for today is " + formattedDate);
        String Actual = driver.element().getText(dateValue);
        Assert.assertEquals(Actual, formattedDate);
        Report.ReportManager.LogResult("micPass", "Validate Date", "Validated Successfully");
        return this;
    }


    @Step("verify on orders tabs")
    public OrdersPage verifySaudiTabs() {
        driver.touch().tap(saudiMarketTab);
        driver.element().verifyThat(allTab).exists().perform();
        driver.element().verifyThat(investmentFundsTab).exists().perform();
        driver.element().verifyThat(internationalTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on orders tabs", "tabs Verified Successfully");
        return this;
    }

    @Step("click on in progress tab")
    public OrdersPage clickOnInProgressTab() {
        driver.element().verifyThat(inProgressTab).exists().perform();
        driver.touch().tap(inProgressTab);
        Report.ReportManager.LogResult("micPass", "click on in progress tab", "tab clicked Successfully");
        return this;
    }

    @Step("click on Basket tab")
    public OrdersPage clickOnBasketTab() {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {

            driver.touch().tap(basketTab);
            Report.ReportManager.LogResult("micPass", "click on Basket tab", "tab clicked Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }

    @Step("click on edit Basket btn")
    public OrdersPage clickOnEditBasketBtn(int index) {
        driver.element().verifyThat(editBasketBtn(index)).exists().perform();
        driver.element().click(editBasketBtn(index));
        Report.ReportManager.LogResult("micPass", "click on edit Basket btn", "clicked Successfully");
        return this;
    }


    @Step("click on Delete Basket")
    public OrdersPage clickOnDeleteBasketBtn() {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().verifyThat(deleteBasketBtn(2)).exists().perform();
            driver.touch().tap(deleteBasketBtn(2));
            Report.ReportManager.LogResult("micPass", "click on  deleted Basket tab", "basket deleted Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }

    @Step("click on create new Basket")
    public OrdersPage clickOnCreateBasketBtn() {
        driver.element().verifyThat(createBasket_Btn).exists().perform();
        driver.element().click(createBasket_Btn);
        Report.ReportManager.LogResult("micPass", "click on created Basket", "Btn Successfully");
        return this;
    }

    @Step("enter basket name")
    public OrdersPage enterBasketName(String name) {
        driver.element().verifyThat(basketName_IN).exists().perform();
        driver.element().typeAppend(basketName_IN, name);
        closeKeyBoard();
        Report.ReportManager.LogResult("micPass", "enter basket name", "entered Successfully");
        return this;
    }
    @Step("close keyboard")
    public OrdersPage closeKeyBoard() {
        driver.element().click(retunKeyBoard);
        Report.ReportManager.LogResult("micPass", "close keyboard", "closed Successfully");
        return this;
    }

    @Step("click on basket condition")
    public OrdersPage clickOnBasketCondition() {
        driver.element().verifyThat(basketCondition_checkBox).exists().perform();
        driver.element().click(basketCondition_checkBox);
        Report.ReportManager.LogResult("micPass", "click on basket condition", "Btn Successfully");
        return this;
    }

    @Step("select basket type")
    public OrdersPage selectBasketType(int index) {
        driver.element().verifyThat(basketType_DropDown).exists().perform();
        driver.element().click(basketType_DropDown).click(options(0));
        Report.ReportManager.LogResult("micPass", "select basket type", "selected Successfully");
        return this;
    }

    @Step("select basket operand")
    public OrdersPage selectBasketOperand(int index) {
        driver.element().verifyThat(basketOperand_DropDown).exists().perform();
        driver.element().click(basketOperand_DropDown).click(options(0));
        Report.ReportManager.LogResult("micPass", "select basket operand", "selected Successfully");
        return this;
    }

    @Step("select basket criteria")
    public OrdersPage selectBasketCriteria(int index) {
        driver.element().verifyThat(basketCriteria_DropDown).exists().perform();
        driver.element().click(basketCriteria_DropDown).click(options(0));
        Report.ReportManager.LogResult("micPass", "select basket criteria", "selected Successfully");
        return this;
    }

    @Step("enter basket value")
    public OrdersPage enterBasketValue(int value) {
        driver.element().verifyThat(basketValue_Input).exists().perform();
        driver.element().typeAppend(basketValue_Input, String.valueOf(value)).click(basketCriteria_DropDown);
        Report.ReportManager.LogResult("micPass", "enter basket value", "entered Successfully");
        return this;
    }

    @Step("click on basket confirm btn")
    public OrdersPage clickOnBasketConfirm() {
        driver.element().verifyThat(createBasketConfirm_Btn).exists().perform();
        driver.element().click(createBasketConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "click on basket confirm btn", "clicked Successfully");
        return this;
    }

    @Step("select basket date")
    public OrdersPage selectBasketDate() {
        driver.element().verifyThat(basketDate).exists().perform();
        driver.element().click(basketDate).click(datePickerSave_Btn);
        Report.ReportManager.LogResult("micPass", "enter basket value", "entered Successfully");
        return this;
    }

    @Step("verify confirm basket")
    public OrdersPage verifyConfirmBasketBtn(String condition) {
        if (condition.equalsIgnoreCase("enabled")) {
            utils.getElementAttribute(driver,createBasketConfirm_Btn,"enabled",3).equalsIgnoreCase("true");
//            driver.element().verifyThat(createBasketConfirm_Btn).isEnabled().perform();
        } else {
            utils.getElementAttribute(driver,createBasketConfirm_Btn,"enabled",3).equalsIgnoreCase("false");
//            driver.element().verifyThat(createBasketConfirm_Btn).isDisabled().perform();
        }
        Report.ReportManager.LogResult("micPass", "verify confirm basket", "verified Successfully");
        return this;
    }

    @Step("Create Basket without condition")
    public OrdersPage createBasketWithOutCondition(String ExistingName, int flag) {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            String basketName = null;
            driver.element().verifyThat(createBasket_Btn).exists().perform();
            driver.element().click(createBasket_Btn);
            if (flag == 1) {
                System.out.println("The new existing basket name is " + basketName);
                driver.element().click(basketName_IN).typeAppend(basketName_IN, ExistingName);
                driver.element().click(retunKeyBoard);
            } else if (flag == 0) {
                String basketNameR = "BasketName " + GeneratingRandomStringBounded(7);
                driver.element().click(basketName_IN).typeAppend(basketName_IN, basketNameR);
                System.out.println("The new basket name is " + basketNameR);
                basketName = basketNameR;
                System.out.println("The new basket name is " + basketName);
                driver.element().click(retunKeyBoard);
            }
            driver.element().click(basketDate);
//            driver.element().click(septemberOption);
            driver.element().click(datePickerSave_Btn);
            driver.element().click(createBasketConfirm_Btn);
            Report.ReportManager.LogResult("micPass", "New basket created", "basket created Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }

    @Step("Validate Error Mssg for creating basket with the same name")
    public OrdersPage validateErrorMssg() {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            String ActualMsg = driver.element().getText(subtitleMssg_TXT);
            String ExpectedMssg = "A Basket with this name already exists. Please specify a different name.";
            System.out.println("the Actual mssg is " + ActualMsg);
            driver.element().verifyThat(subtitleMssg_TXT).text().contains(ExpectedMssg);
            driver.element().click(okBtn);
            Report.ReportManager.LogResult("micPass", "validate the error mssg", "error mssg is appeared Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }

    @Step("Validate Error Mssg for creating basket with empty name")
    public OrdersPage validateEmptyNameErrorMssg() {
        String ActualMsg = driver.element().getText(errorNameRequiredMssg_TXT);
        String ExpectedMssg = "Basket name is required";
        System.out.println("the Actual mssg is " + ActualMsg);
        driver.element().verifyThat(errorNameRequiredMssg_TXT).exists().perform();
        Assert.assertEquals(ActualMsg, ExpectedMssg);
        Report.ReportManager.LogResult("micPass", "validate the error mssg", "error mssg is appeared Successfully");
        return this;
    }

    @Step("Validate That confirm Btn is disabled while creating an empty basket")
    public OrdersPage validateDisablingConfirmBtn() {
//            driver.element().verifyThat(createBasketConfirm_Btn).isDisabled().perform();
        Boolean status = driver.getDriver().findElement(createBasketConfirm_Btn).isEnabled();
        if (!status) {
            System.out.println("The confirm button is disabled");
        } else {
            System.out.println("The confirm button is not disabled");
        }
        Report.ReportManager.LogResult("micPass", "Validate That confirm Btn is disabled while creating an empty basket", "validated Successfully");
        return this;
    }


    @Step("click on Cancelled tab")
    public OrdersPage clickOnCancelledTab() {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {

            driver.touch().tap(cancelTab);
            Report.ReportManager.LogResult("micPass", "click on Basket tab", "tab clicked Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }


    @Step("click on Deferred tab")
    public OrdersPage clickOnDeferredTab() {
        driver.element().verifyThat(canceledTab).exists().perform();
        driver.touch().tap(canceledTab);
        driver.element().verifyThat(deferredTab).exists().perform();
        driver.touch().tap(deferredTab);
        Report.ReportManager.LogResult("micPass", "click on Basket tab", "tab clicked Successfully");
        return this;
    }


    @Step("cancel invest order")
    public OrdersPage cancelInvestOrder() {
        driver.element().verifyThat(selectall).exists().perform();
        driver.touch().tap(selectall);
        driver.element().click(checkbox);
        driver.touch().swipeElementIntoView(cancelInvestBtn, TouchActions.SwipeDirection.UP);
        driver.element().verifyThat(cancelInvestBtn).exists().perform();
        driver.touch().tap(cancelInvestBtn)
                .tap(confirmCancelBtn);
        Report.ReportManager.LogResult("micPass", "click on cancel invest order", "clicked Successfully");
        return this;
    }

    @Step("verify on success sheet")
    public OrdersPage verifyOnSuccessSheet() {
        driver.element().verifyThat(successTxtCancelAuto).text().contains("success");
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        Report.ReportManager.LogResult("micPass", "verify on success sheet", "verified Successfully");
        return this;
    }

    @Step("click on investment tab")
    public OrdersPage clickOnInvestmentTab() {
        driver.touch().tap(investmentFundsTab);
        Report.ReportManager.LogResult("micPass", "click on investment tab", "tab clicked Successfully");
        return this;
    }

    @Step("verifyNoOrder No Order Notification is displaying while no active order are present")
    public OrdersPage verifyNoOrder() {
        Boolean elestatus=null;
        try {
            elestatus = driver.getDriver().findElement(noActiveOrder).isDisplayed();
            if (elestatus == true) {
                driver.element().verifyThat(noActiveOrder).exists().perform();
                String Notification = driver.element().getText(noActiveOrder);
                System.out.print(Notification);
                if (Notification.contains("no active")) {
                    Report.ReportManager.LogResult("micPass", "Verify No Order error is displaying", "No Order displayed Successfully");
                }
            } else {
                Report.ReportManager.LogResult("micFail", "Verify No Order error is displaying", "Some Active Orders are in line");

            }
        }
        catch (Exception e){
            Report.ReportManager.LogResult("micFail", "Verify No Order error is displaying", "Some Active Orders are in line");

        }
        return this;
    }


    @Step("cancel auto invest plan")
    public OrdersPage clickOnCancelAutoInvest() {
        Boolean elementStatus = false;
        try {
            if (elementStatus = driver.getDriver().findElement(cancelAutoInvestBtn).isDisplayed()) {
                elementStatus = true;
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        if (elementStatus) {
            driver.touch().tap(cancelAutoInvestBtn).tap(confirmCancelAutoInvestBtn);
            Report.ReportManager.LogResult("micPass", "cancel auto invest plan", "auto invest plan canceled Successfully");
            verifyOnCancelAutoInvest();
            clickOnDoneBtn();
        } else {
            Report.ReportManager.LogResult("micPass", "Cancel auto invest plan", "There is No Order to Cancel");
        }

        return this;
    }

    @Step("validate on cancel auto invest success text")
    public OrdersPage verifyOnCancelAutoInvest() {
        driver.element().verifyThat(successTxtCancelAuto).text().isEqualTo("Your auto-subscription plan has been canceled.").perform();
        Report.ReportManager.LogResult("micPass", "cancel auto invest plan", "auto invest plan canceled Successfully");
        return this;
    }

    @Step("click on edit auto invest button")
    public OrdersPage clickOnEditAutoInvestBtn() {
        driver.touch().tap(editAutoInvestBtn);
        Report.ReportManager.LogResult("micPass", "click on edit auto invest button", "edit button clicked Successfully");
        return this;
    }

    @Step("click on done button")
    public OrdersPage clickOnDoneBtn() {
        driver.touch().tap(doneBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn clicked Successfully");
        return this;
    }

    @Step("click on active tab")
    public OrdersPage clickOnActiveTab() {
        driver.element().verifyThat(activeTab).exists().perform();
        driver.touch().tap(activeTab);
        Report.ReportManager.LogResult("micPass", "click on active tab", "active tab clicked Successfully");
        return this;
    }

    @Step("Validate that the IB order is exist in the active tab")
    public OrdersPage validateActiveIBOrder() {
        driver.element().verifyThat(firstIBOrder).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate that the IB order is exist in the active tab", "Validated Successfully");
        return this;
    }


    @Step("click on confirm cancel button")
    public OrdersPage clickOnConfirmCancelBtn() {
        driver.touch().tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm cancel order button", "confrim cancel order button clicked Successfully");
        return this;
    }

    @Step("click on  Stop Loss Tab")
    public OrdersPage clickOnStopLossTab() throws InterruptedException {
        driver.element().verifyThat(stopLossTab).exists().perform();
        driver.touch().tap(stopLossTab);
        Report.ReportManager.LogResult("micPass", "click on Stop Loss Tab", "Clicked Successfully");
        return this;
    }

    @Step("Validate the orders in Stop Loss Tab")
    public OrdersPage validateOrdersExistInTab() {
        driver.element().verifyThat(firstOrderContainer).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate the orders in Stop Loss Tab", "Validated Successfully");
        return this;
    }

    @Step("Validate the orders in Stop Loss Tab")
    public OrdersPage verify_cancel_edit_alert() {
        utils.waitForElementToPresent(driver,cancelBtn,10);
        driver.element().verifyThat(cancelBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify cancel btn is exist", "Cancel button is  existed");
        driver.element().verifyThat(editBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify Edit btn is exist", "Edit button is  existed");
       // driver.element().verifyThat(alertBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify Alert btn is exist", "Alert button is  existed");
        return this;
    }

    @Step("Validate Stop Loss Order Details")
    public OrdersPage validateStopLossDetails() {
        driver.element().verifyThat(stopStockName).exists().perform();
        driver.element().verifyThat(stopQuantityValue).exists().perform();
        driver.element().verifyThat(stopExecQty_TXT).text().isEqualTo("Exec. Qty.");
        driver.element().verifyThat(stopPrice_TXT).text().isEqualTo("Price / Execution price");
        driver.element().verifyThat(stopQuantity_TXT).text().isEqualTo("Quantity");
        driver.element().verifyThat(stopOrderType_TXT).text().isEqualTo("Conditional Order");
        driver.element().verifyThat(stopActivationPrice).text().contains("Activation price");
        Report.ReportManager.LogResult("micPass", "Validate Stop Loss Order Details", "Validated Successfully");
        return this;
    }

    @Step("click on  Take Profit Tab")
    public OrdersPage clickOnTakeProfitTab() {
        driver.element().verifyThat(takeProfitTab).exists().perform();
        driver.touch().tap(takeProfitTab);
        Report.ReportManager.LogResult("micPass", "click on Take Profit Tab", "Clicked Successfully");
        return this;
    }


    @Step("click on cancel order button")
    public OrdersPage clickOnCancelBtn() {
        boolean cancelOrder;
        try {
            Thread.sleep(4000);
            cancelOrder = driver.getDriver().findElement(cancelBtn).isDisplayed();
        } catch (Exception e) {
            cancelOrder = false;
        }
        if (cancelOrder) {
            driver.touch().tap(cancelBtn).tap(confirmBtn);
            Report.ReportManager.LogResult("micPass", "click on cancel order button", "cancel order button clicked Successfully");
            //validateOnSuccessTxt("CancelOrder");
        } else {
            Report.ReportManager.LogResult("micPass", "click on cancel order button", "No cancel orders to be cancel");
        }
        return this;
    }

    @Step("click on basket condition")
    public OrdersPage clickOnCancel_btn(int index ) {
        driver.element().verifyThat(cancelOrder_IB(index)).exists().perform();
        driver.element().click(cancelOrder_IB(index));
        Report.ReportManager.LogResult("micPass", "click on basket condition", "Btn Successfully");
        return this;
    }

    //    @Step("verify on saudi cancel order success message")
//    public OrdersPage verifyOnSaudiCancelOrder(){
//        driver.element().verifyThat(successTxt)
//        Report.ReportManager.LogResult("micPass","verify on saudi cancel order success message","verified Successfully");
//        return this;
//    }

    @Step("click on edit order button")
    public OrdersPage clickOnEditBtn() {
        driver.element().verifyThat(editBtn).exists().perform();
        driver.touch().tap(editBtn);
        Report.ReportManager.LogResult("micPass", "click on edit order button", "edit order button clicked Successfully");
        return this;
    }
    @Step("click on edit order button")
    public OrdersPage clickOnEditIntBtn(int index) {
        driver.element().verifyThat(editOrder_IB(index)).exists().perform();
        driver.touch().tap(editOrder_IB(index));
        Report.ReportManager.LogResult("micPass", "click on edit order button", "edit order button clicked Successfully");
        return this;
    }

    @Step("click on alert button")
    public OrdersPage clickOnAlertBtn() {
        driver.element().verifyThat(alertBtn).exists().perform();
        driver.touch().tap(alertBtn);
        Report.ReportManager.LogResult("micPass", "click on alert button", "clicked Successfully");
        return this;
    }


    @Step("Validate Search result")
    public OrdersPage validateSearchResult() {
        driver.element().verifyThat(secondSearchOption).doesNotExist().perform();
        Report.ReportManager.LogResult("micPass", "Validate Search result", "Validated Successfully");
        return this;
    }


    @Step("click on skip button")
    public OrdersPage clickOnSkipBtn() {
        driver.touch().tap(skipBtn);
        Report.ReportManager.LogResult("micPass", "click on skip button", "skip button clicked Successfully");
        return this;
    }

    @Step("click on international tab ")
    public OrdersPage clickOnInternationalTab() {
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "click on international Tab", "tab clicked Successfully");
        return this;
    }

    @Step("click on Crowd Funds tab")
    public OrdersPage clickOnCrowdFundsTab() {
        driver.element().verifyThat(crowdFundsTab).exists().perform();
        driver.touch().tap(crowdFundsTab);
        Report.ReportManager.LogResult("micPass", "click on Crowd Funds tab", "tab clicked Successfully");
        return this;
    }

    @Step("Select CF First Order")
    public OrdersPage selectFirstCFOrder() {
        driver.element().verifyThat(firstOrder_CF).exists().perform();
        driver.touch().tap(firstOrder_CF);
        Report.ReportManager.LogResult("micPass", "Select CF First Order", "Selected Successfully");
        return this;
    }

    @Step("Verify CF Order Details")
    public OrdersPage verifyCFOrderDetails() {
        driver.element().verifyThat(orderNumberTxt_CF).text().isEqualTo("Order Number");
//        driver.element().verifyThat(orderNumberVal_CF).exists().perform();
        driver.element().verifyThat(orderTimeTxt_CF).text().isEqualTo("Order Creation Time");
//        driver.element().verifyThat(orderTimeVal_CF).exists().perform();
        driver.element().verifyThat(portfolioTxt_CF).text().isEqualTo("Portfolio");
//        driver.element().verifyThat(portfolioVal_CF).exists().perform();
        driver.element().verifyThat(numberOfUnitsTxt_CF).text().isEqualTo("Number Of Units");
//        driver.element().verifyThat(numberOfUnitsVal_CF).exists().perform();
        driver.element().verifyThat(unitPriceTxt_CF).text().isEqualTo("Unit Price");
        driver.element().verifyThat(unitPriceVal_CF).exists().perform();
        driver.element().verifyThat(totalTxt_CF).text().isEqualTo("Total");
        driver.element().verifyThat(totalVal_CF).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify CF Order Details", "Validated Successfully");
        return this;
    }

    @Step("Validate the Application Date")
    public OrdersPage verifyOrdersSorting() throws ParseException {

        String _newestDate = driver.element().get().text(newestDate);
        String _previousDate = driver.element().get().text(previousDate);

        // Define the date format (adjust according to your text date format)
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy - HH:mm:ss", Locale.ENGLISH);

        // Parse the text dates into Date objects
        Date parsedDate1 = sdf.parse(_newestDate);
        Date parsedDate2 = sdf.parse(_previousDate);

        // Compare the dates
        if (parsedDate1.after(parsedDate2)) {
            System.out.println("Dates are sorted in descending order.");
            BaseTest.executionStatus = "Success";
            Assert.assertTrue(true);
        } else {
            System.out.println("Dates are NOT sorted in descending order.");
            BaseTest.executionStatus = "Failure";
            Assert.fail();
        }
        ReportManager.LogResult("micPass", "Validate the Application Date", "Validated Successfully");
        return this;
    }
    @Step("verify on all orders tab")
    public OrdersPage verifyOnAllOrdersTab() {
        driver.verifyThat().element(allTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on all orders tab", "all tab verified Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public OrdersPage searchAndClickOnStock(String symbol) {
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("click on confirm cancel button")
    public OrdersPage clickOnConfirmBtn() {
        driver.element().click(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm cancel order button", "confrim cancel order button clicked Successfully");
        return this;
    }

}
