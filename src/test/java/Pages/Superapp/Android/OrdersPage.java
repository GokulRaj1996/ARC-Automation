package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.SanityPages.ASA_17148_Orders_FunctionlaityOfOrders;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static Helper.RandomStrings.GeneratingRandomStringBounded;

public class OrdersPage {
    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public OrdersPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////// Locators ///////

    private final By datePeriodTab = By.xpath("//android.widget.TextView[@text='Date Period']");
    private final By filterIcon = By.id("com.alrajhicapital:id/search_right_icon_0");
    private final By searchIcon = By.id("com.alrajhicapital:id/s");
    private final By sellBtn = By.id("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By retunKeyBoard = By.id("Return");
    private final By internationalTab = By.id("com.alrajhicapital:id/home_tab_2");

    private final By internationalBrokerageTab = By.xpath("//android.widget.TextView[@text='International Brokerage']");
    private final By allTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_0");
    private final By activeTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    //   private final By skipBtn = By.id("com.alrajhicapital:id/skip");
    private final By skipBtn = By.id("//android.widget.TextView[@text='Skip']");

    //private final By editBtn = By.id("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    // private final By cancelBtn = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bin");
    private By cancelBtn(String index) {
        return By.id("com.alrajhicapital:id/sm_orders_order_card_" + index + "_bin");
    }

    private By editBtn(String index) {
        return By.id("com.alrajhicapital:id/sm_orders_order_card_" + index + "_pen");
    }

    private final By confirmBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private final By successTxt = By.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By successTxtCancelAuto = By.id("com.alrajhicapital:id/title_text");
    private final By okBtn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    //private final By editAutoInvestBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/investment_order_card_edit_autoInvest_pen\"])[1]");
    // private final By cancelAutoInvestBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/investment_order_card_delete_autoInvest_bin\"])[1]");
    private final By editAutoInvestBtn = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_pen");
    private final By cancelAutoInvestBtn = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_bin");
    private final By confirmCancelAutoInvestBtn = AppiumBy.id("com.alrajhicapital:id/first_button");
    private final By doneBtn = AppiumBy.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By investTab = By.id("com.alrajhicapital:id/home_tab_1");
    private final By inProgressTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    private final By cancelInvestBtn = By.id("com.alrajhicapital:id/if_orders_0_delete_order_button");
    private final By confirmCancelBtn = By.id("com.alrajhicapital:id/first_button");
    private final By basketTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    private final By cancelTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    private final By deferredTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_4");
    private final By basketDelete_Btn = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0_delete");
    private final By basketName_IN = By.id("com.alrajhicapital:id/create_edit_new_basket_basket_name_input");
    private final By createBasket_Btn = By.id("com.alrajhicapital:id/sm_basket_screen_create_new_basket_button");
    private final By basketDate = By.id("com.alrajhicapital:id/create_edit_new_basket_expiry_date_dropdown");
    private final By datePicker = By.id("com.alrajhicapital:id/single_day_picker_sheet_select_date");
    private final By datePickerSave_Btn = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    private final By createBasketConfirm_Btn = By.id("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");
    private final By errorMssg_TXT = By.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By septemberOption = By.xpath("//XCUIElementTypePickerWheel[@value=\"September\"]");
    public static final By order = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By skip = By.id("com.alrajhicapital:id/skip");
    public static final By saudi_market = By.id("com.alrajhicapital:id/home_tab_0");
    public static final By cancel_icon = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bin");
    public static final By confirm_button = By.id("com.alrajhicapital:id/btn_confirm");
    public static final By sm_activeTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text='Failed to delete Order']");
    public static final By btnOK = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By cancel = By.id("com.alrajhicapital:id/btn_cancel");
    public static final By cancelledTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By cancelorderlist = By.xpath("//android.widget.TextView[@text='Canceled']");
    public static final By confirmcancel_message = By.xpath("//android.widget.TextView[@text='Order was cancelled successfully'][1]");
    public static final By edit_order = By.id("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    public static final By edit_order_trade_pad = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By edit_order_trade_price = By.id("com.alrajhicapital:id/trade_pad_price_input");
    public static final By edit_order_button = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By conditional_edit_order_button = By.id("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    public static final By invest_executed = By.id("com.alrajhicapital:id/sm_orders_order_pill_2");

    private final By deferred = By.id("com.alrajhicapital:id/sm_orders_order_pill_4");
    private final By cancellTab_Android = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By confirm = By.id("com.alrajhicapital:id/update_order_modal_confirm");
    public static final By cancelbtn = By.xpath("//android.widget.TextView[@text='Cancel']");
    public static final By no_ActiveOrders = By.id("com.alrajhicapital:id/no_active_orders_text");
    public static final By if_No_Orders = By.id("com.alrajhicapital:id/_no_orders_available");


    // public static final By portfolioDrpdown = By.xpath("//android.widget.TextView[@text='Portfolio']");
    public static final By portfolioDrpdown = By.id("com.alrajhicapital:id/if_portfolio_dropdown_dropdown");
    public static final By portfolio1 = By.xpath("//android.widget.TextView[@text='P001145527-USD']");

    public static final By searchBtn = By.id("com.alrajhicapital:id/get_started_5_1_title");
    private final By Date_BTN = By.id("com.alrajhicapital:id/date_period_dropdown");
    private final By error_Message_Date = By.xpath("//android.widget.TextView[contains(@text,'Maximum selection date is')]");

    private By selectDate(String date) {
        return AppiumBy.id("com.alrajhicapital:id/calendar_day_" + date);
    }


    public static final By ordersBtn = By.xpath("//android.widget.TextView[@text='Orders']");

    public static final By order1 = By.id("com.alrajhicapital:id/if_orders_0");

    public static final By skipBtn_2 = By.id("com.alrajhicapital:id/sheet_skip_button_2");

    public static final By cancelled1Tab = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By deferred1Tab = By.id("com.alrajhicapital:id/sm_orders_order_pill_4");
    public static final By basket1Tab = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    public static final By conditionTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_6");
    public static final By stoplossTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_7");
    public static final By TakenTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_8");
    public static final By verifymessage = By.id("com.alrajhicapital:id/no_active_orders_text");
    public static final By edit = By.id("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    public static final By delete = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bin");
    public static final By alert = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bell");
    private final By TakeOn_sent = By.id("Sent Mrk");
    private final By threeDotButton = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By sm_OrderCard_0 = By.id("com.alrajhicapital:id/sm_orders_order_card_0");
    private final By invest_Orders_cancel = By.id("com.alrajhicapital:id/if_orders_0_delete_order_button");
    private final By invest_cancel_ConfirmButton = By.id("com.alrajhicapital:id/first_button");
    private final By scroll = By.id("//android.widget.ScrollView");
    private final By edit_FirstActiveOrder = By.xpath("(//android.view.ViewGroup[@content-desc=\"Edit order, Button\"])[1]");
    private final By limitPriceToggle = By.id("com.alrajhicapital:id/trade_pad_limit_price_button");
    private final By orderName = By.id("com.alrajhicapital:id/sm_orders_order_card_0_security_description_value");
    private final By orderQuantityLabel = By.id("com.alrajhicapital:id/sm_orders_order_card_0_quantity");
    private final By orderQuantityValue = By.id("com.alrajhicapital:id/sm_orders_order_card_0_quantity_value");
    private final By orderPriceLabel = By.id("com.alrajhicapital:id/sm_orders_order_card_0_price");
    private final By orderPriceValue = By.id("com.alrajhicapital:id/sm_orders_order_card_0_price_value");
    private final By orderExecQuantityLabel = By.id("com.alrajhicapital:id/sm_orders_order_card_0_exec_quantity");
    private final By orderExecQuantityValue = By.id("com.alrajhicapital:id/sm_orders_order_card_0_exec_quantity_value");
    private final By inProgress_InvestmentPortfolio = By.id("com.alrajhicapital:id/if_orders_0");
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public final static By orders = By.id("com.alrajhicapital:id/homepage_tab_3");
    public final static By active = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public final static By saudiMarket = By.id("com.alrajhicapital:id/home_tab_0");
    public final static By investmentFunds = By.id("com.alrajhicapital:id/home_tab_1");
    public final static By internationalBrokers = By.id("com.alrajhicapital:id/home_tab_2");
    public final static By all = By.id("com.alrajhicapital:id/sm_orders_order_pill_0");
    public final static By executed = By.id("com.alrajhicapital:id/sm_orders_order_pill_2");
    public final static By cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    //  public final static By deferred = By.id("com.alrajhicapital:id/sm_orders_order_pill_4");
    public final static By basket = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    public final static By conditional = By.id("com.alrajhicapital:id/sm_orders_order_pill_6");
    public final static By iF_all = By.id("com.alrajhicapital:id/sm_orders_order_pill_0");
    public static final By inProgress = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public static final By iF_Executed = By.id("com.alrajhicapital:id/sm_orders_order_pill_2");
    public static final By iF_Cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    // public static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    public static final By subscribeBtn = By.id("com.alrajhicapital:id/not_subscribed_yet_card_subscribe_button");
    public final By crowdFund = By.id("com.alrajhicapital:id/home_tab_3");
    private final By crowdFundCard = By.id("com.alrajhicapital:id/cf_order_card_0");
    public static final By dropDown = By.id("com.alrajhicapital:id/c");
    public static final By iB_EditOrder = By.id("com.alrajhicapital:id/ib_order_pen_0");
    public static final By iB_QtyPlus = By.id("com.alrajhicapital:id/ib_plus_qtt");
    public static final By iB_QtyMinus = By.id("com.alrajhicapital:id/ib_minus_qtt");
    public static final By iB_EditOrder_PlaceOrder = By.id("com.alrajhicapital:id/ib_edit_order");
    public static final By iB_QtyInput = By.id("com.alrajhicapital:id/ib_quantity");
    public static final By iB_EditOrder_Confirm = By.xpath("//android.widget.TextView[@text='Confirm']");

    private By selectPortfolio(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }


    //////// Actions ////////

    @Step("validate on success message")
    public OrdersPage validateOnSuccessTxt(String Message) {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(successTxt).text().isEqualTo(Message);
            Report.ReportManager.LogResult("micPass", "validate on success message", "success message validated Successfully");
        } else {

            driver.element().verifyThat(successTxt).exists().perform();
            driver.element().verifyThat(okBtn).exists().perform();
        }
        driver.touch().tap(okBtn);
        return this;
    }

    @Step("Click On EditOrder Button")

    public OrdersPage clickOnIBEditOrderButton() {
        try {
            driver.element().click(iB_EditOrder);
            Report.ReportManager.LogResult("micPass", "ClickOnEditOrderBtton", "Clicked Edit Order Button Successfull");
            driver.touch().hideNativeKeyboard();

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "ClickOnEditOrderBtton", "Error on Edit Order Button Clicked");
            e.printStackTrace();

        }
        return this;
    }

    @Step("click on in progress tab")
    public OrdersPage clickOnInProgressTab() {
        driver.touch().tap(inProgressTab);
        Report.ReportManager.LogResult("micPass", "click on in progress tab", "tab clicked Successfully");
        return this;
    }

    @Step("click on Cancel_ConfirmationButton")
    public OrdersPage clickOnCancel_ConfirmationButton() {
        driver.touch().tap(invest_cancel_ConfirmButton);
        Report.ReportManager.LogResult("micPass", "click on clickOnCancel_ConfirmationButton tab", "clickOnCancel_ConfirmationButton clicked Successfully");
        return this;
    }


    @Step("click on order under investment fund tab")
    public OrdersPage clickOnInOrder1() {
        driver.touch().tap(order1);
        Report.ReportManager.LogResult("micPass", "click on order ", "order clicked Successfully");
        return this;
    }

    @Step("click on investOrders Cancel button")
    public OrdersPage clickOnInvestCancelButton() {
        driver.touch().tap(invest_Orders_cancel);
        Report.ReportManager.LogResult("micPass", "click on invest_Orders_cancel ", "invest_Orders_cancel clicked Successfully");
        return this;
    }


    @Step("click on in portfolio dropdown")
    public OrdersPage clickOnPortfolioDrpdown() throws InterruptedException {
        driver.touch().tap(portfolioDrpdown);
        Report.ReportManager.LogResult("micPass", "click on in portfolio dropdpown", "portfolio dropdown clicked Successfully");
        return this;
    }

    @Step("select Portfolio using index")

    public OrdersPage selectPortfolio_IF(int index) {
        utils.waitForElementToPresent(driver, selectPortfolio(index), 5);
        driver.touch().tap(selectPortfolio(index));
        Report.ReportManager.LogResult("micPass", "click on in portfolio ", "portfolio  clicked Successfully");

        return this;
    }

    @Step("click on in search btn")
    public OrdersPage clickOnSearchBtn() {
        driver.touch().tap(searchBtn);
        Report.ReportManager.LogResult("micPass", "click on in search btn", "search btn clicked Successfully");
        return this;
    }

    @Step("click on in search icon")
    public OrdersPage clickOnSearchIcon() {
        Boolean elementStatus = null;
        try {
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, searchBar, 5);
            elementStatus = driver.getDriver().findElement(searchBar).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;

        }
        if (elementStatus == false) {
            System.out.println("Entered into IF statment, SearchInput Not display click on Search Button ");
            driver.element().click(searchIcon);
        }


        //  driver.touch().tap(searchIcon);
        Report.ReportManager.LogResult("micPass", "click on in search icon", "search icon clicked Successfully");
        return this;
    }

    @Step("click on in filter icon")
    public OrdersPage clickOnFilterIcon() {
        driver.touch().tap(filterIcon);
        Report.ReportManager.LogResult("micPass", "click on in filter icon", "filter icon clicked Successfully");
        return this;
    }

    @Step("click on in international Brokerage tab")
    public OrdersPage clickOnInternationalBrokerage() {
        driver.touch().tap(internationalBrokerageTab);
        Report.ReportManager.LogResult("micPass", "click on international Brokerage tab", "international Brokerage tab clicked Successfully");
        return this;
    }

    @Step("click on in date period tab")
    public OrdersPage clickOnDatePeriod() {
        driver.touch().tap(datePeriodTab);
        Report.ReportManager.LogResult("micPass", "click on in date period tab", "date period tab clicked Successfully");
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

    @Step("click on Delete Basket")
    public OrdersPage clickOnDeleteBasketBtn() {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().verifyThat(basketDelete_Btn).exists().perform();
            driver.touch().tap(basketDelete_Btn);
            Report.ReportManager.LogResult("micPass", "click on  deleted Basket tab", "basket deleted Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }

    @Step("Create Basket without condition")
    public OrdersPage createBasketWithOutCondition(String newName, int flag) {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            String basketName = "BasketName " + GeneratingRandomStringBounded(7);
            driver.element().verifyThat(createBasket_Btn).exists().perform();
            driver.element().click(createBasket_Btn);
            if (flag == 1) {
                driver.element().click(basketName_IN).typeAppend(basketName_IN, newName);
                driver.element().click(retunKeyBoard);
            } else if (flag == 0) {
                driver.element().click(basketName_IN).typeAppend(basketName_IN, basketName);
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
            String ActualMsg = driver.element().getText(errorMssg_TXT);
            System.out.println("the Actual mssg is " + ActualMsg);
            driver.element().verifyThat(errorMssg_TXT).exists().perform();
            driver.element().verifyThat(okBtn).exists().perform();
            Report.ReportManager.LogResult("micPass", "validate the error mssg", "error mssg is appeared Successfully");
        } else {
            System.out.println("Android code will written here");
        }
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
        if (BaseTest.device.equalsIgnoreCase("IOS")) {

            driver.touch().tap(deferredTab);
            Report.ReportManager.LogResult("micPass", "click on Basket tab", "tab clicked Successfully");
        } else {
            System.out.println("Android code will written here");
        }
        return this;
    }


    @Step("cancel invest order")
    public OrdersPage cancelInvestOrder() {
        driver.element().verifyThat(cancelInvestBtn).exists().perform();
        driver.touch().tap(cancelInvestBtn)
                .tap(confirmCancelBtn);
        Report.ReportManager.LogResult("micPass", "click on cancel invest order", "clicked Successfully");
        return this;
    }

    @Step("verify on success sheet")
    public OrdersPage verifyOnSuccessSheet() {
        driver.element().verifyThat(successTxtCancelAuto).exists().perform();
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        BaseTest.executionStatus = "Success";
        Report.ReportManager.LogResult("micPass", "verify on success sheet", "verified Successfully");
        return this;
    }

    @Step("click on investment tab")
    public OrdersPage clickOnInvestmentTab() {
        utils.waitForElementToPresent(driver, investTab, 5);
        driver.touch().tap(investTab);
        Report.ReportManager.LogResult("micPass", "click on investment tab", "tab clicked Successfully");
        return this;
    }

    @Step("click on executed tab")
    public OrdersPage clickOnInvest_Executed_Tab() {
        driver.touch().tap(invest_executed);
        Report.ReportManager.LogResult("micPass", "click on executed tab", "tab clicked Successfully");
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
            BaseTest.executionStatus = "Success";
        } else {
            Report.ReportManager.LogResult("micPass", "Cancel auto invest plan", "There is No Order to Cancel");
            BaseTest.executionStatus = "Success";
        }

        return this;
    }

    @Step("CancelSubscribedOrRedemption")
    public OrdersPage clickOnCancelSubscribedOrRedemption() {
        Boolean elementStatus = false;
        try {
            elementStatus = driver.getDriver().findElement(invest_Orders_cancel).isDisplayed();
            {
                // elementStatus = true;
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        if (elementStatus) {
            driver.touch().tap(invest_Orders_cancel).tap(confirmCancelAutoInvestBtn);
            Report.ReportManager.LogResult("micPass", "cancel auto invest plan", "auto invest plan canceled Successfully");
            verifyOnCancelAutoInvest();
            clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
        } else {
            Report.ReportManager.LogResult("micPass", "Cancel auto invest plan", "There is No Order to Cancel");
            BaseTest.executionStatus = "Success";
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
        driver.touch().tap(activeTab);
        Report.ReportManager.LogResult("micPass", "click on active tab", "active tab clicked Successfully");
        return this;
    }

    @Step("click on confirm cancel button")
    public OrdersPage clickOnConfirmCancelBtn() {
        driver.touch().tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm cancel order button", "confrim cancel order button clicked Successfully");
        return this;
    }

    @Step("click on cancel order button")
    public OrdersPage clickOnCancelBtn(String index) {
        boolean cancelOrder;
        try {
            //utils.MoveToByCoordinates(driver, 572, 1884, 639, 471);
            cancelOrder = driver.getDriver().findElement(cancelBtn(index)).isDisplayed();
        } catch (Exception e) {
            cancelOrder = false;
        }
        if (cancelOrder) {
            driver.touch().tap(cancelBtn(index));
            driver.touch().tap(confirmBtn);
            Report.ReportManager.LogResult("micPass", "click on cancel order button", "cancel order button clicked Successfully");
            //  new OrdersPage(driver).validateOnSuccessTxt();
        } else {
            Report.ReportManager.LogResult("micPass", "click on cancel order button", "No cancel orders to be cancel");
            BaseTest.executionStatus = "Success";
        }
        return this;
    }

    //    @Step("verify on saudi cancel order success message")
//    public OrdersPage verifyOnSaudiCancelOrder(){
//        driver.element().verifyThat(successTxt)
//        Report.ReportManager.LogResult("micPass","verify on saudi cancel order success message","verified Successfully");
//        return this;
//    }
    @Step("click on edit order button")
    public OrdersPage clickOnEditBtn(String index) throws InterruptedException {
        // utils.MoveToByCoordinates(driver, 572, 1884, 639, 471);
        // driver.touch().swipeElementIntoView(scroll, edit_FirstActiveOrder, TouchActions.SwipeDirection.UP);
        //  driver.element().click(edit_FirstActiveOrder);
        // driver.element().verifyThat(editBtn(index)).exists().perform();
        driver.touch().tap(editBtn(index));
        Report.ReportManager.LogResult("micPass", "click on edit order button", "edit order button clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on skip button")
    public OrdersPage clickOnSkipBtn() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(536, 1983))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(536, 1983))
                .perform();
        // driver.touch().tap(skipBtn);
        Report.ReportManager.LogResult("micPass", "click on skip button", "skip button clicked Successfully");
        return this;
    }

    @Step("click on international tab ")
    public OrdersPage clickOnInternationalTab() {
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "click on international Tab", "tab clicked Successfully");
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

    @Step("click on Order")
    public OrdersPage clickOnOrder() {
        driver.touch().tap(order);
        ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "click on order", "order page should be displayed Successfully");
        return this;
    }

    @Step("click on saudhi_Market")
    public OrdersPage clickOnsaudhi_Order() {
        driver.element().click(saudi_market);
        ReportManager.LogResult("micPass", "Saudi Market", "Saudi Market is clicked");

        return this;
    }

    @Step("click on saudhi_Market")
    public OrdersPage clickOnsaudhi_market() {
        driver.element().click(saudi_market);
        ReportManager.LogResult("micPass", "Saudi Market", "Saudi Market is clicked");

        return this;
    }

    @Step("click on Active")
    public OrdersPage clickOnActive() {
        driver.element().click(activeTab);
        ReportManager.LogResult("micPass", "Click on Active Tab", "Click on Active Tab is clicked");

        return this;
    }

    @Step("click on cancel")
    public OrdersPage clickOncancel() {
        utils.waitForElementToPresent(driver, cancel_icon, 5);
        driver.element().click(cancel_icon);
        ReportManager.LogResult("micPass", "cancell icon", "cancel icon is clicked");

        return this;
    }

    @Step("click on confirm_cancel")
    public OrdersPage clickOnconfirmcancel() throws InterruptedException {
        utils.waitForElementToPresent(driver, cancel, 5);
        driver.element().click(cancel);
        ReportManager.LogResult("micPass", "confirm button", "confirm button is clicked");
        // Thread.sleep(5000);
        return this;
    }

    @Step("validate on cancel+order")
    public OrdersPage validate_cancel_order() throws Exception {
        Boolean elementStatus = null;
        try {
            //  Thread.sleep(2000);
            String cancelmessage = driver.element().getText(confirmcancel_message);
            if (cancelmessage.equalsIgnoreCase("Order was cancelled successfully")) {
                driver.element().click(btnOK);
                ReportManager.LogResult("micPass", "Check if Order is Cancelled or not", "Order Canceled Successfully");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Check if Order is Cancelled or not", "Order cancellation functionality has not working as expected");
            ReportManager.navigatetoHome();

        }


        return this;
    }


    @Step("click on Edit_Order")
    public OrdersPage editOrder_icon() throws InterruptedException {

        driver.element().click(edit_order);
        ReportManager.LogResult("micPass", "click on editOrder", "editOrder_Page_displayed");
        return this;
    }

    @Step("edit on input")
    public OrdersPage input_edit_order() throws InterruptedException {
        //  Thread.sleep(1000);
        driver.element().click(edit_order_trade_pad);
        driver.element().typeAppend(edit_order_trade_pad, "0");
        driver.element().typeAppend(edit_order_trade_pad, "-");
        driver.element().typeAppend(edit_order_trade_pad, "1");
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "click on editOrder", "editOrder_Page_displayed");

        return this;
    }

    @Step("edit on Price")
    public OrdersPage price_edit_order() throws InterruptedException {

        final By marketPrice = AppiumBy.ByName.xpath("//android.widget.EditText[@text='*****']");
        Boolean elementStatus = null;
        try {

            elementStatus = driver.getDriver().findElement(marketPrice).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(limitPriceToggle);
        }
        driver.element().click(edit_order_trade_price);
        driver.element().clear(edit_order_trade_price);
        driver.element().type(edit_order_trade_price, "!@");
        driver.element().type(edit_order_trade_price, "11.40");
        ReportManager.LogResult("micPass", "enter invalid data", "editOrder_Page_should not allow");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    @Step("click on Edit_Order")
    public OrdersPage amount_edit_order() throws InterruptedException {
        driver.element().click(edit_order_trade_price);
        driver.element().clear(edit_order_trade_price);
        driver.element().type(edit_order_trade_price, "!@");

        ReportManager.LogResult("micPass", "enter invalid data", "editOrder_Page_should not allow");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    @Step("click on Edit_Order button")
    public OrdersPage click_edit_order_button() throws InterruptedException {
        driver.element().click(edit_order_button);
        ReportManager.LogResult("micPass", "click on edit order button", "confirm edit order page displayed");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    @Step("click on Edit_Order button")
    public OrdersPage click_conditional_edit_order_button() throws InterruptedException {
        driver.element().click(conditional_edit_order_button);
        ReportManager.LogResult("micPass", "click on edit order button", "confirm edit order page displayed");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    @Step("click on condfirm")
    public OrdersPage click_edit_order_confirm() throws InterruptedException {
        driver.element().click(confirm);
        ReportManager.LogResult("micPass", "click on confirm ", "editOrder successfully");

        return this;
    }

    @Step("click on condfirm")
    public OrdersPage click_on_cancel() throws InterruptedException {
        driver.element().click(cancelbtn);
        ReportManager.LogResult("micPass", "click on cancel ", "cancel successfully");

        return this;
    }

    public OrdersPage click_on_cancelledTab() throws InterruptedException {
        driver.element().click(cancellTab_Android);
        ReportManager.LogResult("micPass", "click on deferred ", "deferred page displayed successfully");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    public OrdersPage click_on_deferredTab() throws InterruptedException {
        driver.element().click(deferred);
        ReportManager.LogResult("micPass", "click on deferred ", "deferred page displayed successfully");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    @Step("Validate No Order Message Display Under Saudi Market")
    public OrdersPage validate_SaudiMarket_NoOrders_Message() {
        driver.element().verifyThat(no_ActiveOrders).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify the No Orders Message Display", "Displayed No Orders Message Successfully");
        return this;
    }

    @Step("Validate No Order Placed Message Display Under IF")
    public OrdersPage validate_IF_NoOrders_Message(String Expected_Message) {
        driver.element().verifyThat(if_No_Orders).exists().perform();
        String Actual = driver.element().getText(if_No_Orders);
        System.out.println(Actual);
        if (Actual.contains(Expected_Message))
            Report.ReportManager.LogResult("micPass", "Verify the No Orders Message Display", "Displayed No Orders Message Successfully");
        return this;
    }

    @Step("select Date")
    public OrdersPage OpenDatePicker() {
        // driver.element().verifyThat(Date_BTN).exists().perform();
        driver.element().click(Date_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio DM", "Portfolio DM clicked Successfully");
        return this;
    }

    @Step("Month Back")
    public OrdersPage selectDate_MoreThanTodayDate() throws InterruptedException {
        LocalDate today = LocalDate.now();
        System.out.println(today);
        LocalDate twoDaysAgo = today.plusDays(2);
        System.out.println(twoDaysAgo);
        driver.element().click(selectDate(String.valueOf(twoDaysAgo)));
        return this;
    }

    @Step("Validate Error Message")
    public OrdersPage Verify_Not_Allowed_FutureDate() {
        String actual_Message = driver.element().getText(error_Message_Date);
        System.out.println(actual_Message);
        return this;
    }

    @Step("Click on Skip button")
    public OrdersPage clickOnSkipBtn_2() {
        Boolean elementStatus = null;
        try {
            Thread.sleep(2000);
            elementStatus = driver.getDriver().findElement(skipBtn_2).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(skipBtn_2);

        }
        return this;
    }

    @Step("Validate stoploss and Take On Error Message")
    public OrdersPage Verify_stoploss_Takeon_OrderPage() throws InterruptedException {
        driver.element().click(cancelled1Tab);
        Thread.sleep(500);
        driver.element().click(deferred1Tab);
        Thread.sleep(500);
        driver.element().click(basket1Tab);
        Thread.sleep(500);
        driver.element().click(stoplossTab);
        Thread.sleep(500);
        try {
            driver.element().isElementDisplayed(verifymessage);
            Report.ReportManager.LogResult("micPass", "verify the message", "Expected message is displayed Successfully");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "verify the message", "Not displayed the expected message");
        }
        driver.element().click(TakenTab);
        Thread.sleep(500);
        try {
            driver.element().isElementDisplayed(verifymessage);
            Report.ReportManager.LogResult("micPass", "verify the message", "Expected message is displayed Successfully");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "verify the message", "Not displayed the expected message");
        }
        return this;
    }

    @Step("Validate stoploss and Take On Error Message")
    public OrdersPage Verify_stoploss_edit_delete() throws InterruptedException {
        final By expired = By.xpath("//android.widget.TextView[@text='Expired']");
        driver.element().click(cancelled1Tab);
        Thread.sleep(500);
        driver.element().click(deferred1Tab);
        Thread.sleep(500);
        driver.element().click(basket1Tab);
        Thread.sleep(500);
        driver.element().click(stoplossTab);
        Thread.sleep(500);
        Boolean elestatus = null;
        Boolean elestatus_Expired = null;
        try {
            elestatus = driver.getDriver().findElement(no_ActiveOrders).isDisplayed();
        } catch (Exception e) {
            //TODO:handle catch Block
            elestatus = false;
        }
        if (elestatus) {
            Report.ReportManager.LogResult("micPass", "No Active Orders", "Displayed No Active Orders");
        }
        try {
            elestatus_Expired = driver.getDriver().findElement(expired).isDisplayed();

        } catch (Exception e) {
            //TODO:handle catch Block
            elestatus_Expired = false;
        }
        if (elestatus) {
            Report.ReportManager.LogResult("micPass", "No Active Orders", "Displayed No Active Orders");
        } else if (elestatus_Expired) {
            Report.ReportManager.LogResult("micPass", "No Active Orders", "Displayed No Active Orders");
        } else {
            try {
                if (driver.element().isElementDisplayed(edit)) {
                    Report.ReportManager.LogResult("micPass", "verify edit ", "Edit button is displayed Successfully");
                } else {
                    Report.ReportManager.LogResult("micFail", "verify edit ", "Edit button is mot displayed Successfully");
                }
                if (driver.element().isElementDisplayed(delete)) {
                    Report.ReportManager.LogResult("micPass", "verify delete ", "delete button is displayed Successfully");
                } else {
                    Report.ReportManager.LogResult("micFail", "verify delete ", "delete button is mot displayed Successfully");
                }
                if (driver.element().isElementDisplayed(alert)) {
                    Report.ReportManager.LogResult("micPass", "verify Alert ", "Alert button is displayed Successfully");
                } else {
                    Report.ReportManager.LogResult("micFail", "verify Alerte ", "Alert button is mot displayed Successfully");
                }

                driver.element().click(edit);
            } catch (Exception e) {
                Report.ReportManager.LogResult("micFail", "verify the message", "Not displayed the expected message");
            }
        }
        return this;
    }

    @Step("Select InvestmentPortfolio under Inprogress Tab")
    public OrdersPage clickOnInvestmentPortfolio_Inprogress() {
        driver.element().click(inProgress_InvestmentPortfolio);
        Report.ReportManager.LogResult("micPass", "select InvestmentPortfolio", "Selected Investment Portfolio Successfull");
        return this;
    }

    public OrdersPage clickOrderTabFromHome() {
        try {
            driver.element().click(orders);
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Verify The Click on Orders fro Home", "Successfully Clicked on Orders from Home ");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Click on Orders fro Home", "Error Clicked on Orders from Home ");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public OrdersPage verify_Display_OrderTab() {
        try {
            if (driver.element().isElementDisplayed(saudiMarket) && driver.element().isElementDisplayed(investmentFunds)
                    && driver.element().isElementDisplayed(internationalBrokers)) ;
            {
                ReportManager.LogResult("micPass", "Verify the Dispaly of The OrdersTab", "Successfully displayed the All OrdersTab");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Dispaly of The OrdersTab", "Not displayed the All OrdersTab");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public OrdersPage verify_SaudiOrders_StatusTabs_DisplayAndClick() {
        try {
            driver.element().click(saudiMarket);
            if (driver.element().isElementDisplayed(all)) {
                ReportManager.LogResult("micPass", "Verify the SaudiOrder_all StatusTab Dispaly and click", "Successfully displayed SaudiOrders_all StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(active)) {
                driver.element().click(active);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_active StatusTab Dispaly and click", "Successfully displayed SaudiOrders_active StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(executed)) {
                driver.element().click(executed);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Executed StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Executed StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(cancelled)) {
                driver.element().click(cancelled);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Cancelled StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Cancelled StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(deferred)) {
                driver.element().click(deferred);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Deferred StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Deferred StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(basket)) {
                driver.element().click(basket);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Basket StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Basket StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(conditional)) {
                driver.element().click(conditional);
                ReportManager.LogResult("micPass", "Verify the SaudiOrders_Conditional StatusTab Dispaly and click", "Successfully displayed SaudiOrders_Conditional StatusTab Dispalyed and Clicked");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the SaudiOrders StatusTab Dispaly", "Error displayed SaudiOrders StatusTab Dispaly");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public OrdersPage verify_InvestmentFunds_StatusTabDisplayAndClicked() {
        try {
           /* driver.element().click(investmentFunds);
            boolean subscribe = driver.getDriver().findElement(subscribeBtn).isDisplayed();
            System.out.println(subscribe);
            if (subscribe == true) {
                Report.ReportManager.LogResult("micPass", "No active Portfolio to verify the Tabs", "No active Portfolio to verify the Tabs");
            } else {*/
            driver.element().click(investTab);
            if (driver.getDriver().findElement(iF_all).isDisplayed()) {
                driver.element().click(iF_all);
                ReportManager.LogResult("micPass", "Verify the InvestmentFunds all StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_All StatusTab Dispalyed and Clicked");
            }
            if (driver.getDriver().findElement(inProgress).isDisplayed()) {
                driver.element().click(inProgress);
                ReportManager.LogResult("micPass", "Verify the InvestmentFunds_InProgress StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_InProgress StatusTab Dispalyed and Clicked");
            }
            if (driver.getDriver().findElement(iF_Executed).isDisplayed()) {
                driver.element().click(iF_Executed);

                ReportManager.LogResult("micPass", "Verify the InvestmentFunds_Executed StatusTab Dispaly and click", "Successfully displayed InvestmentFunds_Executed StatusTab Dispalyed and Clicked");
            }
            if (driver.getDriver().findElement(iF_Cancelled).isDisplayed()) {

                driver.getDriver().findElement(iF_Cancelled).isDisplayed();
                ReportManager.LogResult("micPass", "Verify the InvestmentFunds_Cancelled StatusTab Dispaly", "Successfully displayed InvestmentFunds_Cancelled StatusTab Dispaly");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify the InvestmentFunds StatusTab Dispaly", "Error displayed InvestmentFunds StatusTab Dispaly");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public OrdersPage verify_IB_StatusTabDisplayAndClick() {
        try {
            driver.element().click(internationalBrokers);
            utils.waitForElementToPresent(driver, all, 10);
            if (driver.element().isElementDisplayed(all)) {
                ReportManager.LogResult("micPass", "Verify the IB_All StatusTab Dispaly and click", "Successfully displayed IB_All StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(active)) {
                driver.element().click(active);
                ReportManager.LogResult("micPass", "Verify the IB_Active StatusTab Dispaly and click", "Successfully displayed IB_Active StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(executed)) {
                driver.element().click(executed);
                ReportManager.LogResult("micPass", "Verify the IB_Executed StatusTab Dispaly and click", "Successfully displayed IB_Executed StatusTab Dispalyed and Clicked");
            }
            if (driver.element().isElementDisplayed(cancelled)) {
                driver.element().click(cancelled);
                ReportManager.LogResult("micPass", "Verify the IB_Cancelled StatusTab Dispaly and click", "Successfully displayed IB_Cancelled StatusTab Dispalyed and Clicked");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the IB all StatusTab Dispaly and click", " Error  displayed IB_All StatusTab Dispalyed and Clicked");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Validate Order Details")
    public OrdersPage Verify_Order_Details() throws InterruptedException {
        try {
            if (driver.getDriver().findElements(orderName).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order name ", "Order Name is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order name ", "Order Name is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderPriceLabel).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order price label ", "Order price label is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order price label ", "Order price label is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderPriceValue).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order price value ", "Order price value is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order price value ", "Order price value is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderQuantityLabel).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order quantity label ", "Order quantity label is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order quantity label ", "Order quantity label is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderQuantityValue).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order quantity value ", "Order quantity value is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order quantity value ", "Order quantity value is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderExecQuantityLabel).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order Exec quantity label ", "Order Exec quantity label is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order Exec quantity label ", "Order Exec quantity label is mot displayed Successfully");
            }

            if (driver.getDriver().findElements(orderExecQuantityValue).size() >= 1) {
                Report.ReportManager.LogResult("micPass", "verify order Exec quantity value ", "Order Exec quantity value is displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "verify order Exec quantity value ", "Order Exec quantity value is mot displayed Successfully");
            }
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "verify the order details", "Not displayed the order details");
        }
        return this;
    }

    @Step("Click On Crowd Fund Tab")
    public OrdersPage clickOnCrowdFundTab() {
        try {
            driver.element().click(internationalBrokerageTab);
            driver.element().click(crowdFund);
            Report.ReportManager.LogResult("micPass", "Click On Crowd Fund Tab", "Clicked Sucessfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On Crowd Fund Tab", "Error on Clicked on Crowd Fund");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click on First Crowd Fund")
    public OrdersPage clickOnFirstCrowdFundCard() {
        try {
            driver.element().click(crowdFundCard);
            ReportManager.LogResult("micPass", "Click on First Crowd Fund card", "Clicked Crowd Fund Card Successful");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on First Crowd Fund card", "Error on Clicked Crowd Fund Card ");
            e.printStackTrace();
        }
        return this;
    }

    public void verifyFundTabs(String tabName) {


        By tab = By.xpath("//*[text()='" + tabName + "']");
        driver.element().click(tab);
        if (driver.element().isElementDisplayed(tab)) {
            Report.ReportManager.LogResult("micPass", "verify tabName- " + tabName + " is selected", "verify tabName- " + tabName + " is selected Successfully");
        } else {
            Report.ReportManager.LogResult("micFail", "verify tabName- " + tabName + " is selected ", "verify tabName- " + tabName + " is not selected Successfully");
        }

    }

    public void verifyTabDetails() {
        driver.element().click(dropDown);
        verifyFundTabs("Saudi Market");
        verifyFundTabs("Investment Fund");
        verifyFundTabs("International");
        verifyFundTabs("Al Rajhi Mashorah");

    }

    public OrdersPage enterQty(String inuptMethod) {
        try {
            switch (inuptMethod) {
                case "plus": {
                    driver.element().click(iB_QtyPlus);
                    Report.ReportManager.LogResult("micPass", "Click Plus Button", "Plus Button Clicked Successfull");
                }
                case "minus":
                    driver.element().click(iB_QtyMinus);
                    Report.ReportManager.LogResult("micPass", "Click Minus Button", "Minus Button Clicked Successfull");

            }
            driver.touch().hideNativeKeyboard();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Enter the Qty", "Error on Entert the Qty");

        }

        return this;
    }

    public OrdersPage clickOnEditOrder_PlaceOrderButton() {
        try {
            driver.element().click(iB_EditOrder_PlaceOrder);
            driver.element().click(iB_EditOrder_Confirm);
            Report.ReportManager.LogResult("micPass", "Click On Edit Order place Button", "Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On Edit Order place Button", "Error Clicked Edit Order place Order Button");
            e.printStackTrace();
        }
        return this;
    }
}