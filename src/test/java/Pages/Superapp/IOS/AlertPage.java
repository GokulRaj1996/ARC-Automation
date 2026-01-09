package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AlertPage {
    private SHAFT.GUI.WebDriver driver;

    public AlertPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By reachedTab = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_tab_1");
    private final By selectStockBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_stocks_to_alert");
    private final By fourthStock = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_item_3");
    private final By createAlertBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_options_sheet_create_new_alerts");
    private final By deleteAlertBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_options_sheet_create_new_alerts");
    private final By threeDotBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By confirmDeleteBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By pushBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_0");
    private final By inboxBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_1");
    private final By emailBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_2");
    private final By smsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_3");
    private final By typeDrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_field_dropdown");
    private final By typePriceOption = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    private final By operatorDrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_operator_dropdown");
    private final By operatorGreaterOption = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    private final By valueInput = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_value_input");
    private final By dateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_expiration_dropdown");
    private final By dateBtn2 = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\"])[3]");
    private final By saveDateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    private final By saveAlertBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_save_button");
    private final By doneDrpDwnBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_selection_drawer_field_operator_done_button");
    private static final By NotNowBTN = AppiumBy.xpath("//XCUIElementTypeButton[@name='Not Now']");
    private final By GoToPortfolioBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/go_to_portfolio_button");
    private final By caneclDeleteBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_delete_confirmation_sheet_cancel_button");
    private final By activeTab = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_tab_0");
    private final By deleteAlerts3DotsOption = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_options_sheet_delete_alerts");
    private final By firstChBox = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_item_0");
    private final By delete_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_main_screen_delete_button");
    private final By deleteConfirmation_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    private final By feedbackSubtitle = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");

    private By tradeBtn(String index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/alert_item_"+index+"_trade_button");
    }
    private By editBtn(String index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/alert_item_"+index+"_pen_button");
    }
    private By deleteBtn(String index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/alert_item_"+index+"_bin_button");
    }

    //////////// Actions //////////////

    @Step("verify trade-edit-delete btns")
    public AlertPage verifyActiveAlertBtns() {
        driver.element().verifyThat(tradeBtn("0")).exists().perform();
        driver.element().verifyThat(editBtn("0")).exists().perform();
        driver.element().verifyThat(deleteBtn("0")).exists().perform();
        ReportManager.LogResult("micPass", "verify trade-edit-delete btns", "btns verified Successfully");
        return this;
    }
    @Step("delete alert")
    public AlertPage deleteAlert() {
        driver.element().verifyThat(deleteBtn("0")).exists().perform();
        driver.touch().tap(deleteBtn("0")).tap(confirmDeleteBtn);
        driver.element().verifyThat(feedbackSubtitle).text().contains("successfully");
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        ReportManager.LogResult("micPass", "delete alert", "alert deleted Successfully");
        return this;
    }

    @Step("delete alert from the 3Dots delete option")
    public AlertPage deleteAlert3Dots() {
        driver.element().click(deleteAlerts3DotsOption);
        driver.element().click(firstChBox);
        driver.element().verifyThat(delete_Btn).exists().perform();
        driver.element().click(delete_Btn);
        driver.element().click(deleteConfirmation_Btn);
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.element().click(doneBtn);
        ReportManager.LogResult("micPass", "delete alert from the 3Dots delete option", "alert deleted Successfully");
        return this;
    }

    @Step("click on edit alert btn")
    public AlertPage clickOnEditAlertBtn() {
        driver.element().verifyThat(editBtn("0")).exists().perform();
        driver.touch().tap(editBtn("0"));
        ReportManager.LogResult("micPass", "click on edit alert btn", "btn clicked Successfully");
        return this;
    }
    @Step("verify on feedback message")
    public AlertPage verifyOnFeedbackMessage(String feedbackMessage) {
        driver.element().verifyThat(feedbackSubtitle).text().isEqualTo(feedbackMessage);
        driver.element().click(doneBtn);
        ReportManager.LogResult("micPass", "verify on feedback message", "verified Successfully");
        return this;
    }
    @Step("click on cancel btn")
    public AlertPage clickOnCancelDeleteBtn() {
        driver.element().verifyThat(caneclDeleteBtn).exists().perform();
        driver.touch().tap(caneclDeleteBtn);
        ReportManager.LogResult("micPass", "click on cancel btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on trade alert btn")
    public AlertPage clickOnTradeAlertBtn() {
        driver.touch().tap(tradeBtn("0"));
        ReportManager.LogResult("micPass", "click on trade alert btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on delete alert btn")
    public AlertPage clickOnDeleteAlertBtn() {
        driver.touch().tap(deleteBtn("0"));
        driver.element().verifyThat(confirmDeleteBtn).exists().perform();
        ReportManager.LogResult("micPass", "click on delete alert btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on save alert btn")
    public AlertPage clickOnAlertSaveBtn() {
        driver.touch().tap(saveAlertBtn);
        ReportManager.LogResult("micPass", "save alert", "saved Successfully");

        return this;
    }
    @Step("click on done alert btn")
    public AlertPage clickOnDoneBtn() {
        driver.touch().tap(doneBtn);
        ReportManager.LogResult("micPass", "save alert", "saved Successfully");

        return this;
    }

    @Step("Validate that the created alert added in the active tab")
    public AlertPage ValidateTheActiveAlert() {
        driver.touch().tap(activeTab);
        driver.element().verifyThat(tradeBtn("0")).exists().perform();
        ReportManager.LogResult("micPass", "alert added in the active tab", "alert is added Successfully");

        return this;
    }


    @Step("select stock")
    public AlertPage selectAlertStock() {
        driver.element().verifyThat(fourthStock).exists().perform();
        driver.touch().tap(fourthStock).tap(selectStockBtn);
        ReportManager.LogResult("micPass", "select alert stock", "stock selected Successfully");
        return this;
    }
    @Step("edit alert channels")
    public AlertPage editAlertChannels() {
        driver.touch().tap(inboxBtn).tap(emailBtn);
        ReportManager.LogResult("micPass", "select alert channels", "channels selected Successfully");
        return this;
    }
    @Step("select alert channels")
    public AlertPage selectAlertChannels() {
        driver.touch().tap(pushBtn).tap(smsBtn);
        ReportManager.LogResult("micPass", "select alert channels", "channels selected Successfully");
        return this;
    }
    @Step("select alert date")
    public AlertPage selectAlertExpDate() throws InterruptedException {
        Thread.sleep(3000);
//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(210, 740))
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();
        driver.touch().tap(dateBtn).tap(saveDateBtn);
        ReportManager.LogResult("micPass", "select expiration date", "date selected Successfully");
        return this;
    }
    @Step("enter alert value")
    public AlertPage enterAlertValue() {
        driver.element().typeAppend(valueInput,"1000").click(typeDrpDwn);
        ReportManager.LogResult("micPass", "enter alert value", "value entered Successfully");
        return this;
    }
    @Step("enter alert value")
    public AlertPage enterAlertValue(String value) {
        driver.element().typeAppend(valueInput,value).click(typeDrpDwn);
        ReportManager.LogResult("micPass", "enter alert value", "value entered Successfully");
        return this;
    }
    @Step("Select Alert operator")
    public AlertPage selectAlertOperator() {
        driver.element().verifyThat(operatorDrpDwn).exists().perform();
        driver.touch().tap(operatorDrpDwn).tap(operatorGreaterOption);
        ReportManager.LogResult("micPass", "select alert operator(greater)", "alert operator selected Successfully");
        return this;
    }
    @Step("Select Alert type")
    public AlertPage selectAlertType() {
        driver.touch().tap(typeDrpDwn).tap(typePriceOption);
        ReportManager.LogResult("micPass", "select alert type(price)", "price selected Successfully");
        return this;
    }
    @Step("Click on reached tab")
    public AlertPage clickOnReachedBtn() {
        driver.element().verifyThat(reachedTab).exists().perform();
        driver.touch().tap(reachedTab);
        ReportManager.LogResult("micPass", "Click on reached tab", "reached tab clicked Successfully");
        return this;
    }

    @Step("validate on trade button")
    public AlertPage verifyTradeBtn() {
        driver.element().verifyThat(tradeBtn("0")).exists().perform();
        driver.touch().tap(tradeBtn("0"));
        ReportManager.LogResult("micPass", "Click on trade btn", "trade btn clicked Successfully");
        return this;
    }

    @Step("validate on delete button")
    public AlertPage verifyDeleteBtn() {
        driver.element().verifyThat(deleteBtn("0")).exists().perform();
        driver.touch().tap(deleteBtn("0")).tap(confirmDeleteBtn);
        ReportManager.LogResult("micPass", "click on delete btn", "click on delete btn clicked Successfully");
        return this;
    }
    @Step("click on 3 dot button")
    public AlertPage clickOn3DotBtn() {
        driver.touch().tap(threeDotBtn);
        ReportManager.LogResult("micPass", "click on 3 dot btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on create alert button")
    public AlertPage clickOnCreateAlertBtn() {
        driver.element().verifyThat(createAlertBtn).exists().perform();
        driver.touch().tap(createAlertBtn);
        ReportManager.LogResult("micPass", "click on create alert button", "btn clicked Successfully");
        return this;
    }

    @Step("Close rating PopUp")
    public AlertPage clickOnNotNowtBtn() {
        driver.element().verifyThat(NotNowBTN).exists().perform();
        driver.touch().tap(NotNowBTN);
        ReportManager.LogResult("micPass", "click on Not Now button", "btn clicked Successfully");
        return this;
    }
    @Step("Click on Go To Portfolio Button")
    public AlertPage clickOnGoToPortfolioBtn() {
        driver.element().verifyThat(GoToPortfolioBTN).exists().perform();
        driver.touch().tap(GoToPortfolioBTN);
        ReportManager.LogResult("micPass", "click on Go To Portfolio button", "btn clicked Successfully");
        return this;
    }


}


