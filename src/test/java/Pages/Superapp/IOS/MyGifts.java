package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class MyGifts {

    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public MyGifts(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////

     private final By sendGift_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/send_gift_press");
     private final By enterRecipientData_Input = AppiumBy.accessibilityId("com.alrajhicapital:id/contact_picker_view");
     private final By enterRecipientData_Input2 = AppiumBy.accessibilityId("(+966)  recipient_mobile_number_input");
     private final By proceed_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_step_1_button");
     private final By proceed_step2_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_step_3_button");
     private final By submit_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/recipient_number_picker_confirm_btn");
     private final By selectFund_dropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/gift_fund_products_press_0_input");
     private final By giftMessage_input = AppiumBy.accessibilityId("com.alrajhicapital:id/gift_message_press");
     private final By giftDescription_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/_gift_description");
     private final By confirm_step3_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/gifts_btn_confirm");
     private final By confirm_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
     private final By title_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
     private final By done_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
     private final By giftStatus_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/_gift_status");
     private final By receivedGifts_tab = AppiumBy.accessibilityId("com.alrajhicapital:id/_gift_tab_name_1");
     private final By claim_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/_claim_btn");
//     private final By portfolio_list = AppiumBy.accessibilityId("com.alrajhicapital:id/_gift_portfolio_card_btn");
     private final By confirmPortfolio_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
     private final By mobileError_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/recipient_mobile_number_input_error");
     private final By amountError_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/from_amount_error");
     private final By amount_input = AppiumBy.accessibilityId("com.alrajhicapital:id/from_amount");
     private final By close_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_lms_stepper_close_button");
     private final By ok_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_feedback_container");

     private  By funds_list(int index){
         return AppiumBy.accessibilityId("com.alrajhicapital:id/gift_fund_products_press_"+ index);
     }
     private  By portfolio_list(int index){
         return AppiumBy.accessibilityId("com.alrajhicapital:id/_gift_product_item_btn_"+ index);
     }
     private  By mobile_list(int index){
         return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_btn "+ index);
     }
     private  By prices_options(int index){
         return AppiumBy.accessibilityId("com.alrajhicapital:id/prices_"+ index);
     }

    ////////// Actions //////////

    @Step("Click on select fund drop down")
    public MyGifts clickOnGiftFundDropDown() throws InterruptedException {
        driver.element().verifyThat(selectFund_dropDown).exists().perform();
        utils.tapOnElement(driver,selectFund_dropDown,5);
        Report.ReportManager.LogResult("micPass","Click on select fund drop down","Clicked Successfully");
        return this;
    }
    @Step("Click on confirm btn")
    public MyGifts clickOnConfirmPortfolioBtn() throws InterruptedException {
        driver.element().verifyThat(confirmPortfolio_btn).exists().perform();
        utils.tapOnElement(driver,confirmPortfolio_btn,5);
        Report.ReportManager.LogResult("micPass","Click on confirm btn","Clicked Successfully");
        return this;
    }
    @Step("Click on Acknowledge btn")
    public MyGifts clickOnAcknowledgeBtn() throws InterruptedException {
        utils.tapOnElement(driver,confirmPortfolio_btn,5);
        Report.ReportManager.LogResult("micPass","Click on Acknowledge btn","Clicked Successfully");
        return this;
    }
    @Step("Click on received tab")
    public MyGifts clickOnReceivedGiftsTab() throws InterruptedException {
        driver.element().verifyThat(receivedGifts_tab).exists().perform();
        utils.tapOnElement(driver,receivedGifts_tab,5);
        Report.ReportManager.LogResult("micPass","Click on received tab","Clicked Successfully");
        return this;
    }
    @Step("Click on claim btn")
    public MyGifts clickOnClaimBtn() throws InterruptedException {
        driver.element().verifyThat(claim_btn).exists().perform();
        driver.element().click(claim_btn);
        Report.ReportManager.LogResult("micPass","Click on claim btn","Clicked Successfully");
        return this;
    }
    @Step("Click on portfolio from list")
    public MyGifts selectPortfolio(int index) throws InterruptedException {
        driver.element().verifyThat(portfolio_list(index)).exists().perform();
        driver.element().click(portfolio_list(index));
        Report.ReportManager.LogResult("micPass","Click on portfolio from list","Clicked Successfully");
        return this;
    }
    @Step("verify feedback title")
    public MyGifts verifyFeedbackTitle(String message) throws InterruptedException {
        driver.element().verifyThat(title_txt).text().contains(message);
        Report.ReportManager.LogResult("micPass","verify feedback title","verified Successfully");
        return this;
    }
    @Step("verify error text")
    public MyGifts verifyMobileErrorTxt(String message) throws InterruptedException {
        driver.element().verifyThat(mobileError_txt).text().contains(message);
        Report.ReportManager.LogResult("micPass","verify error text","verified Successfully");
        return this;
    }
    @Step("verify error text")
    public MyGifts verifyAmountErrorTxt(String message) throws InterruptedException {
        driver.element().verifyThat(amountError_txt).text().contains(message);
        Report.ReportManager.LogResult("micPass","verify error text","verified Successfully");
        return this;
    }
    @Step("verify gift status")
    public MyGifts verifyGiftStatus(String message) throws InterruptedException {
        driver.element().verifyThat(giftStatus_txt).text().contains(message);
        Report.ReportManager.LogResult("micPass","verify gift status","verified Successfully");
        return this;
    }
    @Step("click on done btn")
    public MyGifts clickOnDoneBtn() throws InterruptedException {
        driver.element().verifyThat(done_btn).exists().perform();
        driver.element().click(done_btn);
        Report.ReportManager.LogResult("micPass","click on done btn","clicked Successfully");
        return this;
    }
    @Step("click on close btn")
    public MyGifts clickOnCloseBtn() {
        driver.element().verifyThat(close_btn).exists().perform();
        driver.element().click(close_btn)
                .click(ok_btn);
        Report.ReportManager.LogResult("micPass","click on close btn","clicked Successfully");
        return this;
    }
    @Step("enter Otp")
    public MyGifts enterOtp() throws InterruptedException {
        OtpReader.sendAction(driver,"1234");
        Report.ReportManager.LogResult("micPass","enter Otp","entered Successfully");
        return this;
    }
    @Step("enter gift message")
    public MyGifts enterGiftMessage(String message) throws InterruptedException {
        driver.element().verifyThat(giftMessage_input).exists().perform();
        driver.element().typeAppend(giftMessage_input,message);
        utils.tapByLocation(driver,200,600);
        Report.ReportManager.LogResult("micPass","enter gift message","entered Successfully");
        return this;
    }
    @Step("select fund from drop down")
    public MyGifts selectFund(int index) throws InterruptedException {
        driver.element().verifyThat(funds_list(index)).exists().perform();
        driver.element().click(funds_list(index));
        Report.ReportManager.LogResult("micPass","select fund from drop down","Clicked Successfully");
        return this;
    }
    @Step("click on confirm btn")
    public MyGifts clickOnConfirmStep3Btn() throws InterruptedException {
        driver.element().verifyThat(confirm_step3_btn).exists().perform();
        driver.element().click(confirm_step3_btn);
        Report.ReportManager.LogResult("micPass","click on confirm btn","Clicked Successfully");
        return this;
    }
    @Step("click on confirm btn")
    public MyGifts clickOnConfirmBtn() throws InterruptedException {
        driver.element().verifyThat(confirm_btn).exists().perform();
        driver.element().click(confirm_btn);
        Report.ReportManager.LogResult("micPass","click on confirm btn","Clicked Successfully");
        return this;
    }
    @Step("Click on price option")
    public MyGifts clickOnPricesOption(int index) throws InterruptedException {
        driver.element().verifyThat(prices_options(index)).exists().perform();
        driver.element().click(prices_options(index));
        Report.ReportManager.LogResult("micPass","Click on price option","Clicked Successfully");
        return this;
    }
    @Step("enter amount")
    public MyGifts enterAmount(String amount) throws InterruptedException {
        driver.element().verifyThat(amount_input).exists().perform();
        driver.element().typeAppend(amount_input,amount);
        driver.element().click(prices_options(0));
        Report.ReportManager.LogResult("micPass","enter amount","entered Successfully");
        return this;
    }
    @Step("Click on send gift btn")
    public MyGifts clickOnSendGiftBtn(){
        driver.element().verifyThat(sendGift_btn).exists().perform();
        driver.touch().tap(sendGift_btn);
        Report.ReportManager.LogResult("micPass","Click on send gift btn","Clicked Successfully");
        return this;
    }
    @Step("enter Recipient Mobile Number")
    public MyGifts enterRecipientMobileNumber(String mobileNumber) throws InterruptedException {
        driver.element().verifyThat(enterRecipientData_Input).exists().perform();
        driver.element().click(enterRecipientData_Input);
        driver.element().typeAppend(enterRecipientData_Input,mobileNumber);
        utils.tapByLocation(driver,200,600);
        Report.ReportManager.LogResult("micPass","enter Recipient Mobile Number","entered Successfully");
        return this;
    }
    @Step("click on proceed btn")
    public MyGifts clickOnProceedBtn(){
        driver.element().verifyThat(proceed_btn).exists().perform();
        driver.element().click(proceed_btn);
        Report.ReportManager.LogResult("micPass","click on proceed btn","clicked Successfully");
        return this;
    }
    @Step("click on proceed btn")
    public MyGifts clickOnProceedStep2Btn(){
        driver.element().verifyThat(proceed_step2_btn).exists().perform();
        driver.element().click(proceed_step2_btn);
        Report.ReportManager.LogResult("micPass","click on proceed btn","clicked Successfully");
        return this;
    }
    @Step("click on user option")
    public MyGifts selectUser(int index){
        driver.element().verifyThat(mobile_list(index)).exists().perform();
        driver.element().click(mobile_list(index));
        Report.ReportManager.LogResult("micPass","click on user option","clicked Successfully");
        return this;
    }
    @Step("click on submit btn")
    public MyGifts clickOnSubmit(){
        driver.element().verifyThat(submit_btn).exists().perform();
        driver.element().click(submit_btn);
        Report.ReportManager.LogResult("micPass","click on submit btn","clicked Successfully");
        return this;
    }


}
