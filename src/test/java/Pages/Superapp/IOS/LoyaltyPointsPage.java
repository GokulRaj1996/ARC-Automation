package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import static Helper.OtpReader.otpReader;

public class LoyaltyPointsPage {

    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public LoyaltyPointsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///

    private final By partialRedeemTab = AppiumBy.accessibilityId("com.alrajhicapital:id/loyalty_partial_redeem_button");
    private final By fullRedeemTab = AppiumBy.accessibilityId("com.alrajhicapital:id/loyalty_full_redeem_button");
    private final By toPortfolioList = AppiumBy.accessibilityId("com.alrajhicapital:id/loyalty_to_portfolio_dropdown_dropdown");
    private final By confirmCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/loyalty_confirmation_checkbox");
    private final By redeemBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/loyalty_redeem_button");
    private final By amountInput = AppiumBy.accessibilityId("com.alrajhicapital:id/form_input");
    private By selectPortfolio(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_cash_transfer_screen_to_dropdown_all_options_"+index);
    }

    /// Actions ///

    @Step("click on partial redeem")
    public LoyaltyPointsPage clickOnPartialRedeemTab(){
        driver.touch().tap(partialRedeemTab);
        ReportManager.LogResult("micPass","Tap on partial Redeem Tab","partial Redeem Tab Clicked Sucessfully");
        return this;
    }
    @Step("enter redeem amount")
    public LoyaltyPointsPage enterRedeemAmount(String amount){
        driver.element().typeAppend(amountInput,amount);
        return this;
    }
    @Step("Select redeem portfolio")
    public LoyaltyPointsPage selectRedeemPortfolio(String index){
        driver.touch().tap(toPortfolioList)
                .tap(selectPortfolio(index));
        ReportManager.LogResult("micPass","Tap on to Portfolio List and selectPortfolio(index)","to Portfolio List and selectPortfolio(index) Clicked Sucessfully");

        return this;
    }
    @Step("Click on confirm check box")
    public LoyaltyPointsPage clickOnCheckBox(){
        driver.touch().tap(confirmCheckBox);
        ReportManager.LogResult("micPass","Tap on confirm CheckBox","confirm CheckBox Clicked Sucessfully");

        return this;
    }
    @Step("Click on redeem button")
    public LoyaltyPointsPage clickOnRedeemBtn(){
        ReportManager = new ReportManager(driver);

        driver.touch().tap(redeemBtn);
        ReportManager.LogResult("micPass","Tap on redeem Btn","redeem Btn Clicked Sucessfully");

        return this;
    }
    @Step("enter otp")
    public LoyaltyPointsPage enterOtp() throws InterruptedException, MessagingException {
//        Thread.sleep(5000);
        String otp = otpReader(driver,"NotUCM");
        Thread.sleep(5000);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(otp).perform();
        Thread.sleep(5000);
        return this;
    }







}
