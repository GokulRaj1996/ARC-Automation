package Pages.Superapp.IOS;

import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import java.util.Random;

public class ManageAutoSubsPage {

    private final SHAFT.GUI.WebDriver driver;
    /// constructor ///

    public ManageAutoSubsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    /// locators ///

    private By autoSubPlan(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_auto_subscription_card_" + index);
    }

    private final By amountInput = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_order_auto_invest_input_value");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By saveBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_order_btn_save_edit_order_auto_invest");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By cancelAutoSubBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_order_btn_cancel_edit_order_auto_invest");
    private final By cancelListBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_auto_subscribe0_bin");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By confirmCancelListBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/first_button");
    private final By doneCancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/done");
    private final By doneCancelListBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By editFirstAutoCard = AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_auto_subscribe0_pen");
    private final By amountInputIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_order_auto_invest_input_value");
    private final By clearInput = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_order_auto_invest_input_value_close");
    private final By hideKeyboard = AppiumBy.accessibilityId("Horizontal scroll bar, 1 page");
    private final By acknowledgeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By termsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_test_check_box");

    private By autoSubPlanCards(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_auto_subscribe" + index);
    }

    /// Actions ///

    @Step("Validate on success text")
    public ManageAutoSubsPage validateOnSuccessTxt(String feedbackTxt) {
        driver.element().verifyThat(successTxt).text().isEqualTo(feedbackTxt);
        Report.ReportManager.LogResult("micPass", "Validate on success text", "success text validated Successfully");
        return this;
    }

    @Step("Click on My investment portfolios")
    public ManageAutoSubsPage clickOnAutoSubPlan(String index) {
        driver.touch().tap(autoSubPlan(index));
        Report.ReportManager.LogResult("micPass", "click on auto subscription plan", "auto sub plan Clicked Successfully");
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage clickOnDoneBtn() {
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage verifyOnCancelFeedBackSheet() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Your auto-subscription plan has been canceled.");
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage clickOnDoneCancelBtn() {
        driver.touch().tap(doneCancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage clickOnDoneCancelListBtn() {
        driver.element().verifyThat(doneCancelListBtn).exists().perform();
        driver.touch().tap(doneCancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        return this;
    }

    @Step("Click on cancel auto-sub button")
    public ManageAutoSubsPage clickOnCancelAutoSubBtn() {
        driver.element().verifyThat(cancelAutoSubBtn).exists().perform();
        driver.touch().tap(cancelAutoSubBtn);
        Report.ReportManager.LogResult("micPass", "click on cancel auto subscription button", "cancel auto sub button Clicked Successfully");
        return this;
    }

    @Step("Click on cancel auto-sub button")
    public ManageAutoSubsPage clickOnCancelListedBtn() {
        driver.element().verifyThat(cancelListBtn).exists().perform();
        driver.touch().tap(cancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on cancel auto subscription button", "cancel auto sub button Clicked Successfully");
        return this;
    }


    @Step("Click on confirm cancel auto-sub button")
    public ManageAutoSubsPage clickOnConfirmCancelListBtn() {
        driver.element().verifyThat(confirmCancelListBtn).exists().perform();
        driver.touch().tap(confirmCancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm cancel auto subscription button", "confirm cancel auto sub button Clicked Successfully");
        return this;
    }

    @Step("enter amount")
    public ManageAutoSubsPage enterAmount() {
        driver.element().type(amountInput, "50")
                .touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "enter amount", "amount entered Successfully");
        return this;
    }

    @Step("Click on save button")
    public ManageAutoSubsPage clickOnSaveBtn() throws InterruptedException {
        driver.element().verifyThat(saveBtn).exists().perform();
        driver.touch().tap(saveBtn);
        Report.ReportManager.LogResult("micPass", "click on save button", "save button clicked successfully");
        return this;
    }

    @Step("Click on terms button")
    public ManageAutoSubsPage clickOnTerms() throws InterruptedException {
        utils.tapOnElement(driver,acknowledgeBtn,10);
        driver.touch().tap(termsBtn)
                .tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "Click on terms button", "clicked successfully");
        return this;
    }

    @Step("verify on auto sub card")
    public ManageAutoSubsPage verifyOnAutoSubCard() {
        driver.verifyThat().element(autoSubPlanCards("0")).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on auto sub card", "auto sub plan verified successfully");
        return this;
    }

    @Step("verify on auto sub card")
    public ManageAutoSubsPage verifyOnAutoSubCardIOS() {
        driver.verifyThat().element(editFirstAutoCard).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on auto sub card", "auto sub plan verified successfully");
        return this;
    }

    @Step("edit first auto sub card")
    public ManageAutoSubsPage editFirstAutoSubIOS() throws InterruptedException {
        driver.element().verifyThat(editFirstAutoCard).exists().perform();
        driver.element().click(editFirstAutoCard);
//        utils.tapByLocation(driver, editFirstAutoCard);
        utils.tapOnElement(driver,clearInput,10);
        Random random = new Random();
        // Generate a random integer between 1 and 30 (inclusive)
        int min = 1;
        int max = 30;
        int randomInt = random.nextInt(max - min + 1) + min;
        driver.element().typeAppend(amountInputIOS, String.valueOf(randomInt))
                .touch().tap(hideKeyboard);
        Report.ReportManager.LogResult("micPass", "edit first auto sub plan", "auto sub plan edited successfully");
        return this;
    }

    @Step("Click on first auto sub card")
    public ManageAutoSubsPage clickOnFirstAutoSubCardIOS() {
        driver.element().verifyThat(editFirstAutoCard).exists().perform();
        driver.touch().tap(editFirstAutoCard);
        driver.element().verifyThat(amountInputIOS).exists().perform();
        Report.ReportManager.LogResult("micPass", "click on first auto sub plan", "auto sub plan clicked successfully");
        return this;
    }


}
