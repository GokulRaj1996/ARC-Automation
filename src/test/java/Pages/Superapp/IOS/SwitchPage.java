package Pages.Superapp.IOS;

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

public class SwitchPage {
    private SHAFT.GUI.WebDriver driver;

    public SwitchPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////////// Locators /////////
    private final By totalNoOfUnitsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_max_button");
    private final By switchToBtn = AppiumBy.accessibilityId("Switch TO, com.alrajhicapital:id/c");
    private final By fundsList = AppiumBy.xpath("//android.widget.ScrollView/android.view.ViewGroup");
    //    private  By selectFund (int index){
//        return By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+index+"]");
//    }
    private final By fund3 = AppiumBy.
            xpath("//android.view.ViewGroup[@content-desc=\"Al Rajhi GCC Equity Fund (صندوق الراجحي للأسهم الخليجية), 231.1395 SAR, com.alrajhicapital:id/a,  0.00%, Risk Level, Low, Min. Subscription, 0.00 SAR, Dividend, Semi Annual\"]/android.view.ViewGroup[1]/android.view.ViewGroup[1]");
    private final By selectBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    //private final By amountFld = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_amount_input");
    private final By amountFld = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_amount_input");
    private final By amountFldIOS = AppiumBy.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/if_amount_input\"]");
    private final By plusIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_icon");
    private final By placeOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By maxBtn = AppiumBy.accessibilityId("Max");
    private final By scrollableList = AppiumBy.className("android.widget.ScrollView");
    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_input");
    private final By switchToList = AppiumBy.accessibilityId("com.alrajhicapital:id/if_switch_switch_to_button");
    private final By filterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/search_right_icon_0");
    private final By lowRiskBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sorting_sheet_risk_item_1");
    private final By lowRiskBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_sorting_sheet_risk_item_1\"])[1]");
    private final By confirmFilterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_confirm_button");
    private final By selectSwitchToBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    private final By firstFundCheck = AppiumBy.accessibilityId("com.alrajhicapital:id/if_funds_product_fund_0");
    private final By firstFundCheckIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/from_product_checkbox_press");
    private final By secondFundCheck = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/order_card_test_check_box\"])[2]");
    private final By secondFundCheckIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/to_product_checkbox_press");
    private final By secondtermsText = AppiumBy.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Accept the Terms And Conditions of Al Rajhi Saving and Liquidity Fund - SAR\"]");
    private final By feedbackSheetMsg = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By scrollView = AppiumBy.accessibilityId("com.alrajhicapital:id/if_switch_scroll_view");
    // private final By termsFromCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/from_product_checkbox_press");
    private final By termsFromCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/from_product_checkbox_press");
    //private final By termsToCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/from_product_checkbox_press");
    private final By termsToCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/to_product_checkbox_press");
    private final By backToProductsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By backToProductsBtnAndroid = AppiumBy.xpath("//android.widget.TextView[@text='Back to the products page']");
    private final By switchFromBox = AppiumBy.accessibilityId("com.alrajhicapital:id/if_switch_switch_from_button");

    private By selectFund(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_funds_product_fund_" + index);
    }

    private By selectRisk(String risk) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_sorting_sheet_risk_item_" + risk);
    }

    private By selectCurrency(String currency) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_sorting_sheet_currency_item_" + currency);
    }

    ReportManager ReportManager;


    ////////// Actions //////////

    @Step("click on switch To button")
    public SwitchPage clickOnSwitchTo() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(switchToList).exists().perform();
        utils.tapOnElement(driver,switchToList,2);
        ReportManager.LogResult("micPass", "Click on switchToBtn", "switchToBtn Clicked Successfully");
        return this;
    }

    @Step("click on switch To button")
    public SwitchPage clickOnTotalNoOfUnits() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(totalNoOfUnitsBtn).exists().perform();
        driver.touch().tap(totalNoOfUnitsBtn);
        ReportManager.LogResult("micPass", "Click on total No. Of Units button", "button Clicked Successfully");
        return this;
    }

    @Step("click on accept terms")
    public SwitchPage clickOnBackToProductsBtn() {
        ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(backToProductsBtnAndroid).exists().perform();
            driver.touch().tap(backToProductsBtnAndroid);
            ReportManager.LogResult("micPass", "Click on back to products button", "Click on back to products button Clicked Successfully");

        } else {
            driver.element().verifyThat(backToProductsBtn).exists().perform();
            driver.touch().tap(backToProductsBtn);
            ReportManager.LogResult("micPass", "Click on back to products button", "Click on back to products button Clicked Successfully");
        }
        return this;
    }

    @Step("check terms and conditions")
    public SwitchPage checkTerms() {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        ReportManager = new ReportManager(driver);
        int startX1 = 851;
        int startY1 = 1420;
        int endX1 = 841;
        int endY1 = 846;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        // driver.element().touch().swipeElementIntoView("Accept the Terms And Conditions of Al Rajhi Saving and Liquidity Fund - USD", TouchActions.SwipeDirection.UP).performTouchAction();
        // driver.element().touch().swipeElementIntoView(termsFromCheckBox, TouchActions.SwipeDirection.UP).performTouchAction();
        driver.element().click(termsToCheckBox);
        driver.element().click(termsFromCheckBox);
        ReportManager.LogResult("micPass", "check terms and conditions", "check terms and conditions Clicked Successfully");

        return this;
    }

    @Step("check terms and conditions")
    public SwitchPage checkTermsIOS() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(firstFundCheckIOS).tap(secondFundCheckIOS);
        ReportManager.LogResult("micPass", "check terms and conditions", "check terms and conditions Clicked Successfully");

        return this;
    }

    @Step("select low filter")
    public SwitchPage selectFilter(String risk, String currency) {
        driver.touch().tap(filterBtn);
        if (currency.equalsIgnoreCase("SAR")) {
            driver.touch().tap(selectCurrency("1"));
        } else if (currency.equalsIgnoreCase("USD")) {
            driver.touch().tap(selectCurrency("2"));
        }
        if (risk.equalsIgnoreCase("low")) {
            driver.touch().tap(selectRisk("1"));
        } else if (risk.equalsIgnoreCase("medium")) {
            driver.touch().tap(selectRisk("2"));
        } else if (risk.equalsIgnoreCase("high")) {
            driver.touch().tap(selectRisk("3"));
        }
        driver.touch().tap(confirmFilterBtn);
        Report.ReportManager.LogResult("micPass", "Click on select low filter", "low filter Clicked Successfully");
        return this;
    }

    @Step("select low filter")
    public SwitchPage selectLowFilterIOS() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(filterBtn)
                .tap(lowRiskBtnIOS)
                .tap(confirmFilterBtn);
        ReportManager.LogResult("micPass", "Click on select low filter", "low filter Clicked Successfully");
        return this;
    }

    @Step("select switch to fund")
    public SwitchPage selectFunds(int index) {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(selectFund(String.valueOf(index))).tap(selectSwitchToBtn);
        ReportManager.LogResult("micPass", "Click on switchToBtn", "switchToBtn Clicked Successfully");
        return this;
    }

    @Step("Search for fund")
    public SwitchPage searchForFund() {
        driver.element().typeAppend(searchBar, "gcc");
        return this;
    }

    @Step("Select Switch to fund")
    public SwitchPage selectSwitchToFund() {
        driver.touch().tap(fund3)
                .tap(selectBtn);
        ReportManager.LogResult("micPass", "Click on fund3", "fund3 Clicked Sucessfully");
        ReportManager.LogResult("micPass", "Click on selectBtn", "selectBtn Clicked Sucessfully");

        return this;
    }

    @Step("Enter switch amount")
    public SwitchPage enterSwitchAmount() {

        driver.element().typeAppend(amountFld, "10").touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Enter switch amount", "amount entered Successfully");
        return this;
    }

    @Step("Click on switch from Box")
    public SwitchPage clickOnSwitchBox() {
        driver.element().verifyThat(switchFromBox).exists();
        driver.element().click(switchFromBox);
        ReportManager.LogResult("micPass", "Click on switch from Box", "Clicked Successfully");
        return this;
    }



    @Step("Enter switch amount")
    public SwitchPage enterSwitchAmountIOS(int amount) {
        driver.element().click(amountFld).typeAppend(amountFld, String.valueOf(amount)).click(plusIcon);
        ReportManager.LogResult("micPass", "Enter switch amount", "amount entered Successfully");
        return this;
    }

    @Step("Click on place order button")
    public SwitchPage clickOnPlaceOrderBtn() {
        driver.touch().tap(placeOrderBtn);
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Successfully");
        ReportManager.LogResult("micPass", "Click on confirmBtn", "confirmBtn Clicked Successfully");


        return this;
    }

    @Step("verify on feedback sheet message")
    public SwitchPage verifyOnFeedbackSheetMessage(String message) {
        driver.element().verifyThat(feedbackSheetMsg).text().isEqualTo(message);
        ReportManager.LogResult("micPass", "verify on feedback sheet message", "verified Sucessfully");
        return this;
    }
    @Step("Click on confirm button")
    public SwitchPage clickOnConfirmBtn() {
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Sucessfully");
        return this;
    }
    @Step("Click on confirm button")
    public SwitchPage clickOnAcknowledgeBtn() {
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Sucessfully");
        return this;
    }
    @Step("Click on First Fund Check")
    public SwitchPage chooseFirstFundCheck() {
        driver.element().verifyThat(firstFundCheck).exists();
        driver.touch().tap(firstFundCheck);
        ReportManager.LogResult("micPass", "check terms and conditions", "check terms and conditions Clicked Successfully");

        return this;
    }

}
