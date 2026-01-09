package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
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

    //private final By amountInput = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_order_auto_invest_input_value");
    private final By doneBtn = AppiumBy.id("com.alrajhicapital:id/investment_order_btn_cancel_edit_order_auto_invest");
    private final By saveBtn = By.id("com.alrajhicapital:id/investment_order_btn_save_edit_order_auto_invest");
    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/title_text");
    private final By cancelAutoSubBtn = By.id("com.alrajhicapital:id/investment_order_btn_cancel_edit_order_auto_invest");
    private final By cancelListBtn = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_bin");
    private final By confirmCancelBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private final By confirmCancelListBtn = By.id("com.alrajhicapital:id/first_button");
    private final By doneCancelBtn = By.id("com.alrajhicapital:id/done");
    private final By doneCancelListBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By editFirstAutoCard = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_pen");
    private final By amountInput = By.id("com.alrajhicapital:id/edit_order_auto_invest_input_value");
    private final By clearInput = By.id("com.alrajhicapital:id/edit_order_auto_invest_input_value");
    private final By hideKeyboard = By.id("Horizontal scroll bar, 1 page");
    private final By edit_Button = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_pen");
    public final By delete_Button = By.id("com.alrajhicapital:id/if_orders_auto_subscribe0_bin");

    public final By confirm_CheckBox = By.id("com.alrajhicapital:id/confirm_test_check_box");
    public final By modal_FirstButton_Confirm = By.id("com.alrajhicapital:id/modal_first_button");

    private By autoSubPlanCards(String index) {
        return By.id("com.alrajhicapital:id/if_orders_auto_subscribe" + index);
    }

    /// Actions ///

    @Step("Validate on success text")
    public ManageAutoSubsPage validateOnSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Your Auto subscribe order has been successfully updated");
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
        driver.element().verifyThat(successTxt).exists().perform();
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage clickOnDoneCancelBtn() {
        driver.touch().tap(doneCancelBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on done btn")
    public ManageAutoSubsPage clickOnDoneCancelListBtn() {
        driver.element().verifyThat(doneCancelListBtn).exists().perform();
        driver.touch().tap(doneCancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on done btn", "done btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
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
    public ManageAutoSubsPage clickOnCancelListedBtn() throws InterruptedException {
        //   Thread.sleep(5000);
        utils.waitForElementToPresent(driver, cancelListBtn, 5);
        driver.element().verifyThat(cancelListBtn).exists().perform();
        driver.touch().tap(cancelListBtn);
        Report.ReportManager.LogResult("micPass", "click on cancel auto subscription button", "cancel auto sub button Clicked Successfully");
        return this;
    }

    @Step("Click on confirm cancel auto-sub button")
    public ManageAutoSubsPage clickOnConfirmCancelAutoSubBtn() {
        driver.element().verifyThat(confirmCancelBtn).exists().perform();
        driver.touch().tap(confirmCancelBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm cancel auto subscription button", "confirm cancel auto sub button Clicked Successfully");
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
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on save button")
    public ManageAutoSubsPage clickOnSaveBtn() {
        driver.element().verifyThat(saveBtn).exists().perform();
        driver.touch().tap(saveBtn);
        Report.ReportManager.LogResult("micPass", "click on save button", "save button clicked successfully");
        return this;
    }

    @Step("verify on auto sub card")
    public ManageAutoSubsPage verifyOnAutoSubCard() {
        final By noOrdersAvailable = By.id("com.alrajhicapital:id/_no_orders_available");

        Boolean eleStatus = null;

        try {
            eleStatus = driver.getDriver().findElement(autoSubPlanCards("0")).isDisplayed();
        } catch (Exception e) {
//TODO:  Handle Catch Block
        }
        if (eleStatus) {
            Report.ReportManager.LogResult("micPass", "verify on auto sub card", "auto sub plan verified successfully");
        } else {
          //  driver.element().isElementDisplayed(noOrdersAvailable);
            ReportManager.LogResult("micPass", "Display No Orders Available", "No Orders Available");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("verify on auto sub card")
    public ManageAutoSubsPage verifyOnAutoSubCardIOS() {
        driver.verifyThat().element(editFirstAutoCard).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on auto sub card", "auto sub plan verified successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("edit first auto sub card")
    public ManageAutoSubsPage editFirstAutoSub() {
//
        Random rand = new Random();
        int RN = rand.nextInt(10);
        //driver.element().verifyThat(editFirstAutoCard).exists().perform();
        driver.element().click(editFirstAutoCard);
        //driver.element().verifyThat(amountInput).exists().perform();
        driver.element().clear(clearInput);
        utils.waitForElementToPresent(driver,amountInput,5);
        driver.element().type(amountInput, "2");
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "edit first auto sub plan", "auto sub plan edited successfully");
        return this;
    }

    @Step("Click on first auto sub card")
    public ManageAutoSubsPage clickOnFirstAutoSubCard() {
        driver.element().verifyThat(editFirstAutoCard).exists().perform();
        driver.touch().tap(editFirstAutoCard);
        driver.element().verifyThat(amountInput).exists().perform();
        Report.ReportManager.LogResult("micPass", "click on first auto sub plan", "auto sub plan clicked successfully");
        return this;
    }

    @Step("Click on Delete Subscribe")
    public ManageAutoSubsPage clickOnDeleteSubscribe() {
        driver.touch().tap(delete_Button);
        Report.ReportManager.LogResult("micPass", "click on Delete auto sub plan", "Delete auto sub plan clicked successfully");
        return this;
    }

    @Step("Click on Confirm CheckBox")
    public ManageAutoSubsPage clickOnConfirmCheckBox() {
        driver.touch().tap(confirm_CheckBox);
        Report.ReportManager.LogResult("micPass", "click on Confirm Check Box", "confirm Check Box clicked successfully");
        return this;
    }

    @Step("Click on Confirm Button")
    public ManageAutoSubsPage clickOnConfirmButton() {
        driver.touch().tap(modal_FirstButton_Confirm);
        Report.ReportManager.LogResult("micPass", "click on Confirm Button", "Confirm Button clicked successfully");
        return this;
    }


}
