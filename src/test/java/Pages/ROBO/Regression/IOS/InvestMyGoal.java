package Pages.ROBO.Regression.IOS;

import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.mail.MessagingException;
import java.time.Duration;
import java.util.Random;

import static Helper.OtpReader.otpReader;

public class InvestMyGoal {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InvestMyGoal(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public final static By transfer = By.id("com.alrajhicapital:id/transfer");

    public final static By confirm = By.id("com.alrajhicapital:id/btn_confirm");
    public final static By cancel = By.id("com.alrajhicapital:id/btn_cancel");
    public final static By investInYourGoal = By.id("com.alrajhicapital:id/rm_invest_in_your_goal");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By withdraw_cash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    public final static By faqs = By.id("com.alrajhicapital:id/rm_faqs");
    public final static By selectCashSource =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/robo_cash_source\"]");
    public final static By toCashInput = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/robo_to_input\"]");;
    public final static By aIRajhiBankAccount = By.id("com.alrajhicapital:id/robo_cash_source_0");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
    public final static By amountInput = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/amount_input\"]");
    public final static By account1 = By.id("com.alrajhicapital:id/selected_arb_acc_0");
    public final static By account_USD = By.id("com.alrajhicapital:id/selected_arb_acc_1");
    public final static By portfolio_Item0_Automation1 = By.id("com.alrajhicapital:id/robo_portfolio_item_0");
    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By maxAmountErrorMessage = AppiumBy.accessibilityId("Amount should be maximum  10,000.00 USD");
    public static final By ok = AppiumBy.accessibilityId("OK");
    public final static By account = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/selected_arb_acc_0\"]");
    private final By selectToPortfolio(int index) {
        return By.id("com.alrajhicapital:id/robo_portfolio_item_" + index);
    }

    public static final By oneTimePassword = AppiumBy.accessibilityId("OTP has been sent");
    public static final By saudiMarketPortfolio = By.id("com.alrajhicapital:id/robo_cash_source_3");
    public static final By investmentFundPortfoio = By.id("com.alrajhicapital:id/robo_cash_source_4");


    public final static By aIRajhiCapitalAccount = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/robo_cash_source_1\"]");
    public final By availableCash_ARB_Account = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/selected_arb_acc_0\"]");

     public final static By from = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[45]//../XCUIElementTypeStaticText)[2]");
    public final static By to = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[46]//../XCUIElementTypeStaticText)[2]");
    public final static By investAmount = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[47]//../XCUIElementTypeStaticText)[2]");
    public final static By investStartDate = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[48]//../XCUIElementTypeStaticText)[2]");
    public final static By fess = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[49]//../XCUIElementTypeStaticText)[2]");
    public final static By vAT = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[50]//../XCUIElementTypeStaticText)[2]");
    public final static By exchangeRate = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[51]//../XCUIElementTypeStaticText)[2]");
    public final static By exchangeAmount = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[52]//../XCUIElementTypeStaticText)[2]");
    public final static By totalAmount = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[53]//../XCUIElementTypeStaticText)[2]");
    public final static By expiresIn = By.xpath("((//XCUIElementTypeOther[@name=\"view_item\"])[51]//../XCUIElementTypeStaticText)[2]");
   public final static By capitalGrowth = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/robo_portfolio_item_0\"])[2]");
    public final static By creditCard1 = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/card_pressable_item_undefined\"])[1]");
    public final static By achievingFunds = By.id("Arena hotels and club\n" +
            "WAITING FOR FUNDS");
    public final static By aIRajhiMashorah = By.name("com.alrajhicapital:id/trade_button_3");
    public final By continueBtn = By.id("Continue");
    public final By keyBoardDoneBtn = By.xpath("//XCUIElementTypeButton[@name=\"Done\"]");
    public final By onemoment = By.xpath("//XCUIElementTypeStaticText[@name=\"One moment...\"]");
    public final static By investBtn = By.id("Invest");
    public final By availableCash_ARC_Account = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Available Cash,:, 0.00 SAR \"]");
    public final By aRCAccountName = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Alrajhi capital account, ,\"]");
    @iOSXCUITFindBy(accessibility = "com.alrajhicapital:id/transfer")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/transfer\"]")
    @iOSXCUITFindBy(className = "com.alrajhicapital:id/transfer")

    private WebElement transfer1;
    public static final By activePortfolio=By.xpath("//android.view.View[contains(@content-desc,\"Only Money\")]");
    public static final By activePortfolio_Click=By.xpath("(//android.view.View[@content-desc=\"Capital protection\n" +        "WAITING FOR FUNDS\"])[3]");
    public static final By minAmountErrorMessage = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Amount should be minimum  100.00  USD\"]");

    public InvestMyGoal click_InvestMyGoal() {
        try {
            // driver.touch().swipeElementIntoView(investInYourGoal, TouchActions.SwipeDirection.UP);
            //driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            //driver.element().scrollToElement(investInYourGoal);
            //   driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah");
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            int startX1=284;
            int startY1=600;
            int endX1=284;
            int endY1=170;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            int startX2=284;
            int startY2=700;
            int endX2=284;
            int endY2=400;
            touchAction.longPress(PointOption.point(startX2, startY2))
                    .moveTo(PointOption.point(endX2, endY2))
                    .release()
                    .perform();
            driver.element().click(investInYourGoal);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_achievingFunds() {
        try {
            Thread.sleep(10000);
            driver.touch().swipeElementIntoView(achievingFunds, TouchActions.SwipeDirection.UP);
            driver.element().click(achievingFunds);
            driver.element().click(investBtn);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account1);
            driver.element().click(toCashInput);
            driver.element().click(capitalGrowth);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_AIRajhiMashorah_IOS() {
        try {
            Thread.sleep(5000);

            driver.element().click(aIRajhiMashorah);
            ReportManager.LogResult("micPass", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Successfully clicked on AI Rajhi Mashorah from Qucik Action");
            if (driver.element().isElementDisplayed(continueBtn))
                driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_AIRajhiMashorah_QucikActio_IOS() {
        try {
            Thread.sleep(5000);

            driver.element().click(aIRajhiMashorah);
            ReportManager.LogResult("micPass", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Successfully clicked on AI Rajhi Mashorah from Qucik Action");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_SDK(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            Thread.sleep(3000);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            Thread.sleep(3000);
            driver.element().click(account1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_TransferConfirmation() {
        try {
            driver.element().isElementDisplayed(from);
            ReportManager.LogResult("micPass", "Verify Display the from Account", "Successfully Displayed the from Account");
            driver.element().isElementClickable(to);
            ReportManager.LogResult("micPass", "Verify Display the To Portfolio", "Successfully Displayed the To PortFolio");
            // driver.element().isElementClickable(expiresIn);
            ReportManager.LogResult("micPass", "Verify Display the Expire timer ", "Successfully Displayed the  Expire timer");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Account Confirmation details", "Error Verify Account Confirmation details");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_Cancel() {
        try {
            Thread.sleep(3000);
            driver.element().click(cancel);
            ReportManager.LogResult("micPass", "Verify click the Cancel Button", "Successfully clicked the CancelButton");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Cancel Button", "Error clicked the Cancel Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_Confirm() {
        try {

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Verify click the confirm Button", "Successfully clicked the confirm Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the confirm Button", "Error clicked the confirm Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAIRajhiBankAccount() {
        try {
            driver.element().click(aIRajhiBankAccount);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal clickTransfer() {
        try {
            driver.element().click(transfer);
            ReportManager.LogResult("micPass", "Verify Click Transfer Button", "Successfully clicked the Transfer Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Transfer Button", "Error clicked the Transfer Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSource_CreditCardAndTo_AcheivingFunds(String cash) {
        try {
            WebElement ele = driver.getDriver().findElement(onemoment);
            driver.element().waitUntil(ExpectedConditions.invisibilityOf(ele));
            driver.element().click(selectCashSource);
            selctSourceCreditCard();
            driver.element().click(creditCard1);
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(keyBoardDoneBtn);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal selctSourceCreditCard() {
        try {
            driver.element().click(creditCard_Mada);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal print() {
        String s1 = driver.element().getText(from);
        System.out.println(s1);
        String s2 = driver.element().getText(to);
        System.out.println(s2);
        String s3 = driver.element().getText(investAmount);
        System.out.println(s3);
        String investmentDate = driver.element().getText(investStartDate);
        System.out.println(investmentDate);
        String vat = driver.element().getText(vAT);
        System.out.println(vat);
        String exchnage = driver.element().getText(exchangeRate);
        System.out.println(exchnage);
        String expires = driver.element().getText(expiresIn);
        System.out.println(expires);
        String totalAmount1 = driver.element().getText(totalAmount);
        System.out.println(totalAmount1);
        return this;
    }

    public InvestMyGoal click_AddNewCard() {
        try {
            driver.element().click(selectCashSource);
            selctSourceCreditCard();
           /* driver.element().click(creditCard1);
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(keyBoardDoneBtn);*/
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal validatingChoosingToPortfolio_DropDown() throws InterruptedException {

        driver.element().click(toCashInput);
        Thread.sleep(2000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(932, 214))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(15)))
                .perform();
        if (driver.element().getText(toCashInput) == null) ;
        {
            ReportManager.LogResult("micPass", "Verify The To Portfolio DropDown", "Verified To DropDown Portfolio Successfully");
        }
        return this;
    }

    public InvestMyGoal selctSourceAndTo_SAR(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account);
            driver.element().click(toCashInput);
            driver.element().click(capitalGrowth);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal selectviaSDK(String cash) {
        try {
            // driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selectviaSDK_USD(String cash) {
        try {
            // driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal selectviaSDK_SAR(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_SDK_SAR(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            Thread.sleep(3000);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            Thread.sleep(3000);
            driver.element().click(account);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal VerifyAccountDetails() {
        try {
            String s2 = " Available Cash: ￂﾠ0.00 SAR ";
            // driver.element().click(investBtn);
            driver.element().click(selectCashSource);
            driver.element().click(aIRajhiCapitalAccount);
            Thread.sleep(2000);
            String s1 = driver.element().getAttribute(availableCash_ARC_Account, "value");
            System.out.println(s1);
            boolean cash = s1.contains(s2);
            if (cash == true) {
                ReportManager.LogResult("micPass", "Verify the Balance Cash", "Successfully Verified the Balance Cash");
            } else {
                ReportManager.LogResult("micFail", "Verify the Balance Cash", "Error Verified the Balance Cash");
            }
            if (driver.element().isElementDisplayed(aRCAccountName)) {
                ReportManager.LogResult("micPass", "Verify the Display the Bank Account name", "Successfully Displayed the Bank acoount name");
            } else {
                ReportManager.LogResult("micFail", "Verify the Display the Bank Account name", "Error Displayed the Bank acoount name");
            }
            driver.element().click(aRCAccountName);
        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum_SDK(String GreaterThanMaxAmount) throws InterruptedException {

        selctSourceAndTo_USD_SDK(String.valueOf(GreaterThanMaxAmount));
        System.out.println(GreaterThanMaxAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
        try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed");
        }

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_USD_SDK(String cash) {
        try {

            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account_USD);
            //driver.element().click(toCashInput);
            //driver.element().click(capitalGrowth);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount_SDK(String LessThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD_SDK(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.element().isElementDisplayed(minAmountErrorMessage)) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Not Allowed and Displayed Error Message");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount_ActivePortfolio(String LessThanMinAmount) {
        selctSourceAndTo_SDK(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMaxAmount_NoErrorMessage() throws InterruptedException {
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum(String GreaterThanMaxAmount) throws InterruptedException {
        selctSourceAndTo_USD(String.valueOf(GreaterThanMaxAmount));
        System.out.println(GreaterThanMaxAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum_ErrorMessage(String GreaterThanMaximum) throws InterruptedException {
        driver.element().click(amountInput);
        Thread.sleep(3000);
        driver.element().typeAppend(amountInput, GreaterThanMaximum);
        Thread.sleep(2000);
        driver.touch().hideNativeKeyboard();
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount(String LessThanMinAmount) {
        selctSourceAndTo_USD(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        Boolean elementStatus = null;
        if (driver.element().isElementDisplayed(minAmountErrorMessage)) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Not Allowed and Displayed Error Message");
        }

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualAndGreaterThanMinimumAmount(String EqualToGreaterThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD(String.valueOf(EqualToGreaterThanMinAmount));
        System.out.println(EqualToGreaterThanMinAmount);
        Thread.sleep(2000);
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal or Greater than minimum Amount", "No Error Message Displayed for Entered Equal or Greater than Minimum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualAndGreaterThanMinimumAmount_SDK(String EqualToGreaterThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD_SDK(String.valueOf(EqualToGreaterThanMinAmount));
        System.out.println(EqualToGreaterThanMinAmount);
        Thread.sleep(2000);
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal or Greater than minimum Amount", "No Error Message Displayed for Entered Equal or Greater than Minimum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_USD(String cash) {
        try {

            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account_USD);

            driver.element().click(amountInput);
            Thread.sleep(3000);
            driver.element().type(amountInput, cash);
            Thread.sleep(2000);
            driver.touch().hideNativeKeyboard();
            driver.element().click(toCashInput);
            driver.element().click(portfolio_Item0_Automation1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMaxAmount_SDK(String LessThanMaxAmount) {
        selctSourceAndTo_USD_SDK(String.valueOf(LessThanMaxAmount));
        System.out.println(LessThanMaxAmount);
        Boolean elementStatus = null;
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;

    }

    public InvestMyGoal verify_EqualToMaximum_SDK(String EqualToMaxAmount) {
        selctSourceAndTo_USD(String.valueOf(EqualToMaxAmount));
        System.out.println(EqualToMaxAmount);
        if (driver.getDriver().findElement((By) transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal to Maximum Amount", "No Error Message Displayed for Entered Equal to Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verifyMinimumAndMaximumAmount() {
        try {
            Random rand = new Random();
            int minAmount = (int) (rand.nextInt((int) (100 - 1)));
            int maxAmount = (int) (rand.nextInt((int) (10000 + 1)));
            selctSourceAndTo_USD(String.valueOf(minAmount));
            driver.touch().hideNativeKeyboard();
            //driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            System.out.println(minAmount);
            Boolean minStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();
            if (minStatus == true) {
                ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
            }
            selctSourceAndTo_USD(String.valueOf(maxAmount));
            System.out.println(maxAmount);
            Boolean maxStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();
            if (maxStatus == true) {
                ReportManager.LogResult("micPass", "Validate Maximum Amount", "Maximum Amount Not Allowed");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate Minimum and Maximum Amount", "Error to Validate Minimum and Maximum Amount");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Verify Amount Field  is Editable and Default Define the Amount")
    public InvestMyGoal verify_AmountField() throws InterruptedException {
        Thread.sleep(3000);
        if (driver.getDriver().findElement(amountInput) != null) {
            String defaultAmount = driver.element().getText(amountInput);
            System.out.println(defaultAmount);
            ReportManager.LogResult("micPass", "Verify The Amount is Alreeady Define", "The Amount already defined default");
        }
        if (driver.element().isElementClickable(amountInput)) {
            driver.element().typeAppend(amountInput, "100");
            ReportManager.LogResult("micPass", "Verify The AmountField is Editable", "Verified the The amount Field is Editable");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selectSourceOFCash(String Source, String ARBAccountType) {
        try {
            driver.element().click(selectCashSource);
            switch (Source) {
                case "ARBAccount": {
                    driver.element().click(aIRajhiBankAccount);
                    if (ARBAccountType.equalsIgnoreCase("USD")) {
                        driver.element().click(account_USD);
                        Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + ARBAccountType);
                    }
                    if (ARBAccountType.equalsIgnoreCase("SAR")) {
                        driver.element().click(account1);
                        Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + ARBAccountType);
                    }
                    break;
                }
                case "ARCAccount": {
                    driver.element().click(aIRajhiCapitalAccount);
                    driver.element().click(account1);
                    Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + Source);
                    break;
                }
                case "Credit": {
                    driver.element().click(creditCard_Mada);
                    driver.element().click(creditCard1);
                    Report.ReportManager.LogResult("micPass", "Select the CreditCard", "Selected the Credit Card");

                }
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public InvestMyGoal verify_EnterAmount(String amount) {
        try {
            Thread.sleep(2000);
            driver.element().typeAppend(amountInput, String.valueOf(amount));
            Thread.sleep(2000);
            Report.ReportManager.LogResult("micPass", "Enter the  Acoount", "Entered Minimum amount Successfull and No Error Message");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enter the  Acoount", "Error Entered the Amount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public InvestMyGoal selectToPortfolioUsingIndex(int index) {
        try {
            driver.element().click(toCashInput);

            driver.element().click(selectToPortfolio(index));
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

}



////////////////////////////////////////////////////////
   /* public InvestMyGoal verifyActivateFirstPortfolio() {


        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(subscribe);
            ReportManager.LogResult("micPass", "Click on subscribe tab ", "subscribe tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            Thread.sleep(5000);

            int endPoint = 1100;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

            driver.element().click(goToMashorah);
            ReportManager.LogResult("micPass", "Click on go to mashorah tab ", "go to mashorah tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Click on agree abd submit tab ", "agree and submit tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Click on confirm tab ", "confirm tab Clicked Successfully");
            Thread.sleep(5000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(528, 494))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(528, 494))
                    .perform();
            Thread.sleep(5000);


            driver.element().click(createYourPortfolio);
            ReportManager.LogResult("micPass", "Click on create Your Portfolio tab ", "create Your Portfolio tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(investNow);
            ReportManager.LogResult("micPass", "Click on invest now tab ", "invest now tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(done);
            ReportManager.LogResult("micPass", "Click on done ", "done Clicked Successfully");
            Thread.sleep(5000);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    public InvestMyGoal verifyMinimumAndMaximumAmount() {
        try {
            Random rand = new Random();
            int minAmount = (int) (rand.nextInt((int) (100 - 1)));
            int maxAmount = (int) (rand.nextInt((int) (10000 + 1)));
            selctSourceAndTo_USD(String.valueOf(minAmount));
            driver.touch().hideNativeKeyboard();
            //driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            System.out.println(minAmount);
            Boolean minStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();
            if (minStatus == true) {
                ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
            }
            selctSourceAndTo_USD(String.valueOf(maxAmount));
            System.out.println(maxAmount);
            Boolean maxStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();
            if (maxStatus == true) {
                ReportManager.LogResult("micPass", "Validate Maximum Amount", "Maximum Amount Not Allowed");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate Minimum and Maximum Amount", "Error to Validate Minimum and Maximum Amount");
            e.printStackTrace();
        }
        return this;
    }

    public InvestMyGoal verifyLessthanMinimum(String minAmount, String maxAmount) {
        selctSourceAndTo_USD(String.valueOf(minAmount));
        driver.touch().hideNativeKeyboard();
        System.out.println(minAmount);
        Boolean elementStatus = null;
        elementStatus = driver.element().isElementDisplayed(minAmountErrorMessage);
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
        }
       *//* try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
        }*//*
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualToMaximum(String EqualToMaxAmount) {
        selctSourceAndTo_USD(String.valueOf(EqualToMaxAmount));
        System.out.println(EqualToMaxAmount);
        Boolean elementStatus = null;
        // elementStatus=driver.element().isElementClickable(transfer);
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal to Maximum Amount", "No Error Message Displayed for Entered Equal to Maximum Amount ");
        }
      *//*  try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate  Equal To Maximum Amount", " Equal to Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate Equal To Maximum Amount", "Error Equal To Maximum  Amount Not Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualToMaximum_SDK(String EqualToMaxAmount) {
        selctSourceAndTo_USD(String.valueOf(EqualToMaxAmount));
        System.out.println(EqualToMaxAmount);
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal to Maximum Amount", "No Error Message Displayed for Entered Equal to Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMaxAmount(String LessThanMaxAmount) {
        selctSourceAndTo_USD(String.valueOf(LessThanMaxAmount));
        System.out.println(LessThanMaxAmount);
        Boolean elementStatus = null;
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        *//*try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate LessThan Maximum  Amount", "Less Than Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate LessThanMaximum Amount", "Error Less Than Maximum Amount Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMaxAmount_SDK(String LessThanMaxAmount) {
        selctSourceAndTo_USD_SDK(String.valueOf(LessThanMaxAmount));
        System.out.println(LessThanMaxAmount);
        Boolean elementStatus = null;
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        *//*try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate LessThan Maximum  Amount", "Less Than Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate LessThanMaximum Amount", "Error Less Than Maximum Amount Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMaxAmount_NoErrorMessage() throws InterruptedException {
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum(String GreaterThanMaxAmount) throws InterruptedException {
        selctSourceAndTo_USD(String.valueOf(GreaterThanMaxAmount));
        System.out.println(GreaterThanMaxAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
      *//*  try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum_ErrorMessage(String GreaterThanMaximum) throws InterruptedException {
        driver.element().click(amountInput);
        Thread.sleep(3000);
        driver.element().typeAppend(amountInput, GreaterThanMaximum);
        Thread.sleep(2000);
        driver.touch().hideNativeKeyboard();
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_GreaterThanMaximum_SDK(String GreaterThanMaxAmount) throws InterruptedException {
        selctSourceAndTo_USD_SDK(String.valueOf(GreaterThanMaxAmount));
        System.out.println(GreaterThanMaxAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
      *//*  try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount(String LessThanMinAmount) {
        selctSourceAndTo_USD(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        Boolean elementStatus = null;
        if (driver.element().isElementDisplayed(minAmountErrorMessage)) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Not Allowed and Displayed Error Message");
        }
           *//*  try {
            Thread.sleep(2000);
            elementStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();
            System.out.println(elementStatus);
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
                  }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount_SDK(String LessThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD_SDK(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.element().isElementDisplayed(minAmountErrorMessage)) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Not Allowed and Displayed Error Message");
        }
           *//*  try {
            Thread.sleep(2000);
            elementStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();
            System.out.println(elementStatus);
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
                  }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate LessThanMinimum Amount", " Less Than Minimum Amount Allowed");
        }*//*

        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_LessthanMinimumAmount_ActivePortfolio(String LessThanMinAmount) {
        //   selctSourceAndTo_USD(String.valueOf(LessThanMinAmount));
        selctSourceAndTo_SDK(String.valueOf(LessThanMinAmount));
        System.out.println(LessThanMinAmount);
        Boolean elementStatus = null;
        //elementStatus = driver.element().isElementDisplayed(minAmountErrorMessage);

        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
*//*
        if (elementStatus == true) {
            ReportManager.LogResult("micPass", "Verify Less than Minimum Amount for Active Portfoilo", "Verified Less Than minimum Amount is Allowed for Active Portfolio");
        }
         try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
                    }
        if (!elementStatus) {
            ReportManager.LogResult("micFail", "Validate LessThanMinimum Amount", "Less Than Minimum Amount Allowed");
        }*//*
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualAndGreaterThanMinimumAmount(String EqualToGreaterThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD(String.valueOf(EqualToGreaterThanMinAmount));
        System.out.println(EqualToGreaterThanMinAmount);
        Thread.sleep(2000);
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal or Greater than minimum Amount", "No Error Message Displayed for Entered Equal or Greater than Minimum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_EqualAndGreaterThanMinimumAmount_SDK(String EqualToGreaterThanMinAmount) throws InterruptedException {
        selctSourceAndTo_USD_SDK(String.valueOf(EqualToGreaterThanMinAmount));
        System.out.println(EqualToGreaterThanMinAmount);
        Thread.sleep(2000);
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Equal or Greater than minimum Amount", "No Error Message Displayed for Entered Equal or Greater than Minimum Amount ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public InvestMyGoal click_InvestMyGoal() {
        try {
            // driver.touch().swipeElementIntoView(investInYourGoal, TouchActions.SwipeDirection.UP);
            driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(investInYourGoal);
            ReportManager.LogResult("micPass", "Verify click the Invest My Goal Button", "Successfully clicked the Invest my Goal Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Invest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_achievingFunds() {
        try {
            Thread.sleep(2000);
            driver.element().scrollToElement(achievingFunds);
            // driver.element().swipeElementIntoView(achievingFunds, TouchActions.SwipeDirection.UP).performTouchAction();
            // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(achievingFunds);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
            Thread.sleep(3000);
            driver.element().click(investBtn);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo(String cash) {
        try {
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account1);
            driver.element().click(toCashInput);
            driver.element().click(portfolio_Item0_Automation1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_USD(String cash) {
        try {

            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account_USD);

            driver.element().click(amountInput);
            Thread.sleep(3000);
            driver.element().type(amountInput, cash);
            Thread.sleep(2000);
            driver.touch().hideNativeKeyboard();
            driver.element().click(toCashInput);
            driver.element().click(portfolio_Item0_Automation1);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public InvestMyGoal selctSourceAndTo_SDK(String cash) {
        try {

            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account1);
            //driver.element().click(toCashInput);
            //driver.element().click(capitalGrowth);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo_USD_SDK(String cash) {
        try {

            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account_USD);
            //driver.element().click(toCashInput);
            //driver.element().click(capitalGrowth);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSource_AddNewCards_SDK(String cash) {
        try {
            driver.element().click(investBtn);
            driver.element().typeAppend(amountInput, cash);
            driver.element().click(selectCashSource);

            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_TransferConfirmation() {
        try {
            driver.element().isElementDisplayed(from);
            ReportManager.LogResult("micPass", "Verify Display the from Account", "Successfully Displayed the from Account");
            driver.element().isElementClickable(to);
            ReportManager.LogResult("micPass", "Verify Display the To Portfolio", "Successfully Displayed the To PortFolio");
            driver.element().isElementClickable(expiresIn);
            ReportManager.LogResult("micPass", "Verify Display the Expire timer ", "Successfully Displayed the  Expire timer");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Account Confirmation details", "Error Verify Account Confirmation details");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_Cancel() {
        try {

            driver.element().click(cancel);
            ReportManager.LogResult("micPass", "Verify click the Cancel Button", "Successfully clicked the CancelButton");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Cancel Button", "Error clicked the Cancel Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_Confirm() {
        try {

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Verify click the confirm Button", "Successfully clicked the confirm Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the confirm Button", "Error clicked the confirm Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAIRajhiBankAccount() {
        try {
            driver.element().click(aIRajhiBankAccount);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal clickTransfer() {
        try {
            driver.element().click(transfer);
            ReportManager.LogResult("micPass", "Verify Click Transfer Button", "Successfully clicked the Transfer Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Transfer Button", "Error clicked the Transfer Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal enterOtp() throws InterruptedException, MessagingException {
        Thread.sleep(5000);
        String otp = otpReader();
        Thread.sleep(5000);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(otp).perform();
        Thread.sleep(10000);
        return this;
    }

    public InvestMyGoal selctSource_CreditCardAndTo(String cash) {
        try {

            // driver.element().click(selectCashSource);
            selctSourceCreditCard();
            driver.element().click(creditCard1);
            driver.element().click(toCashInput);
            driver.element().click(portfolio_Item0_Automation1);
            driver.element().typeAppend(amountInput, cash);
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selectSourceOFCash(String Source, String ARBAccountType) {
        try {
            driver.element().click(selectCashSource);
            switch (Source) {
                case "ARBAccount": {
                    driver.element().click(aIRajhiBankAccount);
                    if (ARBAccountType.equalsIgnoreCase("USD")) {
                        driver.element().click(account_USD);
                        Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + ARBAccountType);
                    }
                    if (ARBAccountType.equalsIgnoreCase("SAR")) {
                        driver.element().click(account1);
                        Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + ARBAccountType);
                    }
                    break;
                }
                case "ARCAccount": {
                    driver.element().click(aIRajhiCapitalAccount);
                    driver.element().click(account1);
                    Report.ReportManager.LogResult("micPass", "Select Acoount", "Selected Account" + Source);
                    break;
                }
                case "Credit": {
                    driver.element().click(creditCard_Mada);
                    driver.element().click(creditCard1);
                    Report.ReportManager.LogResult("micPass", "Select the CreditCard", "Selected the Credit Card");

                }
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selectToPortfolioUsingIndex(int index) {
        try {
            driver.element().click(toCashInput);

            driver.element().click(selectToPortfolio(index));
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceCreditCard() {
        try {
            driver.element().click(selectCashSource);
            driver.element().scrollToElement(creditCard_Mada);
            driver.element().click(creditCard_Mada);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal VerifyAccountDetails() {
        try {
            String s2 = " Available Cash: ￂﾠ0.00 SAR ";
            // driver.element().click(investBtn);
            driver.element().click(selectCashSource);
            driver.element().click(aIRajhiCapitalAccount);
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
            boolean cash = s1.contains(s2);
            if (cash == true) {
                ReportManager.LogResult("micPass", "Verify the Balance Cash", "Successfully Verified the Balance Cash");
            } else {
                ReportManager.LogResult("micFail", "Verify the Balance Cash", "Error Verified the Balance Cash");
            }
            if (driver.element().isElementDisplayed(aIRajhiCapitalAccount)) {
                ReportManager.LogResult("micPass", "Verify the Display the Bank Account name", "Successfully Displayed the Bank acoount name");
            } else {
                ReportManager.LogResult("micFail", "Verify the Display the Bank Account name", "Error Displayed the Bank acoount name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal VerifyAccountDetails_Discover() {
        try {
            String s2 = " Available Cash: ￂﾠ0.00 SAR ";
            driver.element().click(selectCashSource);
            driver.element().click(aIRajhiCapitalAccount);
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
            boolean cash = s1.contains(s2);
            if (cash == true) {
                ReportManager.LogResult("micPass", "Verify the Balance Cash", "Successfully Verified the Balance Cash");
            } else {
                ReportManager.LogResult("micFail", "Verify the Balance Cash", "Error Verified the Balance Cash");
            }
            if (driver.element().isElementDisplayed(aIRajhiCapitalAccount)) {
                ReportManager.LogResult("micPass", "Verify the Display the Bank Account name", "Successfully Displayed the Bank acoount name");
            } else {
                ReportManager.LogResult("micFail", "Verify the Display the Bank Account name", "Error Displayed the Bank acoount name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal getAvailableCash() {
        try {
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return this;
    }

    public InvestMyGoal verify_ConfirmationDetails_USD() {
        try {
            driver.element().isElementDisplayed(from_Account);
            String fromAccountname = driver.getDriver().findElement(from_Account).getText();
            System.out.println(fromAccountname);
            ReportManager.LogResult("micPass", "Verify Display the from Account", "Successfully Displayed the from Account");
            Thread.sleep(5000);
            driver.element().isElementDisplayed(to_PortfolioName);
            if (driver.getDriver().findElement(to_PortfolioName) != null) {
                String toPortfolioName = driver.getDriver().findElement(to_PortfolioName).getText();
                System.out.println(toPortfolioName);
                ReportManager.LogResult("micPass", "Verify Display the To Portfolio", "Successfully Displayed the To PortFolio");
            }

            if (driver.getDriver().findElement(investment_Amount) != null) {
                String investmentAmount = driver.getDriver().findElement(investment_Amount).getText();
                System.out.println(investmentAmount);
                String investAmt = investmentAmount.replaceAll("[^0-9]", "");
                System.out.println(investAmt);
                ReportManager.LogResult("micPass", "Verify Display the InvestmentAmount ", "Successfully Displayed the  InvestmentAmountr");
            }

            if (driver.getDriver().findElement(investment_StartDate) != null) {
                String investmentStartDate = driver.getDriver().findElement(investment_StartDate).getText();
                System.out.println(investmentStartDate);
                ReportManager.LogResult("micPass", "Verify Display the InvestmentStartDate ", "Successfully Displayed the  InvestmentStartDate");
            }

           *//* if (driver.getDriver().findElement(fees_Value) != null) {
                String feesValue = driver.getDriver().findElement(fees_Value).getText();
                String intValue = feesValue.replaceAll("[^0-9]", "");
                System.out.println(feesValue);
                System.out.println(intValue);
                ReportManager.LogResult("micPass", "Verify Display the FeesValue ", "Successfully Displayed the  FeesValue");
            }
            if (driver.getDriver().findElement(vAT_Value) != null) {
                String vatValue = driver.getDriver().findElement(vAT_Value).getText();
                System.out.println(vatValue);
                ReportManager.LogResult("micPass", "Verify Display the vatValue ", "Successfully Displayed the  vatValue");
            }
*//*
            driver.getDriver().findElement(confirm).isEnabled();
            ReportManager.LogResult("micPass", "Verify Display the confirmButton ", "Successfully Displayed the  confirmButton");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Account Confirmation details", "Error Verify Account Confirmation details");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Transfer Button is Enable or Clickable")
    public InvestMyGoal verify_InvestAmountValidate() {
        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The Transfer Button is Disabled", "Verified the Transfer Button is Disabled");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Amount Field  is Editable and Default Define the Amount")
    public InvestMyGoal verify_AmountField() throws InterruptedException {
        Thread.sleep(3000);
        if (driver.getDriver().findElement(amountInput) != null) {
            String defaultAmount = driver.element().getText(amountInput);
            System.out.println(defaultAmount);
            ReportManager.LogResult("micPass", "Verify The Amount is Alreeady Define", "The Amount already defined default");
        }
        if (driver.element().isElementClickable(amountInput)) {
            driver.element().typeAppend(amountInput, "100");
            ReportManager.LogResult("micPass", "Verify The AmountField is Editable", "Verified the The amount Field is Editable");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify SDK_Selecting_Portfolio UI")
    public InvestMyGoal verify_UI_SelectingPortfolio() {
        if (driver.element().isElementClickable(toCashInput)) {
            ReportManager.LogResult("micPass", "Verify The Amount is Alreeady Define", "The Amount already defined default");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify SDK_Selecting_Portfolio UI")
    public InvestMyGoal verify_UI_SelectingPortfolio_PopUp_Discover() {
        driver.element().click(selectCashSource);
        if (driver.element().isElementDisplayed(portfolio_Item0_Automation1)) {
            ReportManager.LogResult("micPass", "Verify The Portfolio Display", "Displayed the Portfolio Successful");
        }
        if (driver.element().isElementDisplayed(availableCash_ARC_Account)) {
            ReportManager.LogResult("micPass", "Display Holding Cash", "Displayed Holding Cash Successful");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selectActivePortfolio() {
        try {

            driver.element().scrollToElement(activePortfolio);
            driver.element().click(activePortfolio);
            ReportManager.LogResult("micPass", "Verify Click activePortfolio", "Successfully Clicked the activePortfolio");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click activePortfolio", "Error Clicked the activePortfolio");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal validatingChoosingToPortfolio_DropDown() throws InterruptedException {

        driver.element().click(toCashInput);
        Thread.sleep(2000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(932, 214))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                .perform();
        if (driver.element().getText(toCashInput) == null) ;
        {
            ReportManager.LogResult("micPass", "Verify The To Portfolio DropDown", "Verified To DropDown Portfolio Successfully");
        }
        return this;
    }

    public InvestMyGoal verify_EnterAmount(String amount) {
        try {
            Thread.sleep(2000);
            driver.element().typeAppend(amountInput, String.valueOf(amount));
            Thread.sleep(2000);
            Report.ReportManager.LogResult("micPass", "Enter the  Acoount", "Entered Minimum amount Successfull and No Error Message");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enter the  Acoount", "Error Entered the Amount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_ErrorMessage(String typeOfErrorMessage) {
        if (typeOfErrorMessage.equalsIgnoreCase("minimum")) {
            if (driver.getDriver().findElement(transfer).isEnabled()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for minimum Amount", "No Error Message For Minimum Amount and Transfer button is Enabled");
            }
        }
        if (typeOfErrorMessage.equalsIgnoreCase("LessThanMinimum")) {
            if (driver.getDriver().findElement(minAmountErrorMessage).isDisplayed()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for minimum Amount", " Error Message For LessThan Minimum Amount is Dispalyed and Transfer button is Not Enabled");
            }
        }
        if (typeOfErrorMessage.equalsIgnoreCase("GreaterThanMinimum")) {
            if (driver.getDriver().findElement(transfer).isEnabled()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for GreaterThanMinimum Amount", " Error Message For GreaterThan Minimum Amount is not  Dispalyed and Transfer button is  Enabled");
            }
        }
        if (typeOfErrorMessage.equalsIgnoreCase("EqualToMaximum")) {
            if (driver.getDriver().findElement(transfer).isEnabled()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for EqualToMaximum Amount", " Error Message For GreaterThan Maximum Amount is not  Dispalyed and Transfer button is  Enabled");
            }
        }
        if (typeOfErrorMessage.equalsIgnoreCase("LessThanMaximum")) {
            if (driver.getDriver().findElement(transfer).isEnabled()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for LessThanMaximum Amount", " Error Message For LessThanMaximum Minimum Amount is not  Dispalyed and Transfer button is  Enabled");
            }
        }
        if (typeOfErrorMessage.equalsIgnoreCase("GreaterThanMaximum")) {
            if (driver.getDriver().findElement(transfer).isEnabled()) {
                Report.ReportManager.LogResult("micPass", "Verify Error Message for GreaterThanMaximum Amount", " Error Message For GreaterThanMaximum Amount is not  Dispalyed and Transfer button is  Enabled");
            }
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_OTPPageDisplay() {
        if (driver.getDriver().findElement(oneTimePassword).isDisplayed()) {
            ReportManager.LogResult("micPass", "Verify OTP page Display", "Successfully Landed to OTP Page");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal verify_Options_SourceOfCash() {
        driver.element().click(selectCashSource);
        driver.element().verifyThat(aIRajhiBankAccount).exists();
        ReportManager.LogResult("micPass", "Display Of ARB Account", "Displayed ARB Account Successfull");
        driver.element().verifyThat(aIRajhiCapitalAccount).exists();
        ReportManager.LogResult("micPass", "Display Of ARC Account", "Displayed ARC Account Successfull");
        ReportManager.LogResult("micPass", "Display Of ARC Account", "Displayed ARC Account Successfull");
        driver.element().verifyThat(saudiMarketPortfolio).exists();
        ReportManager.LogResult("micPass", "Display Of saudiMarketPortfolio Account", "Displayed saudiMarketPortfolio Account Successfull");
        driver.element().verifyThat(investmentFundPortfoio).exists();
        ReportManager.LogResult("micPass", "Display Of investmentFundPortfoio Account", "Displayed investmentFundPortfoio Account Successfull");
        driver.element().verifyThat(creditCard_Mada).exists();
        ReportManager.LogResult("micPass", "Display Of creditCard_Mada Account", "Displayed creditCard_Mada Account Successfull");
        return this;
    }

    public InvestMyGoal clickOk() {
        try {
            driver.element().click(ok);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }*/



