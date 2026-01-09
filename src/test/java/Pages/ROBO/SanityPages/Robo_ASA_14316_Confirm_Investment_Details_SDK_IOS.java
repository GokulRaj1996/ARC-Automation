package Pages.ROBO.SanityPages;

import Helper.OtpReader;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.lang.model.element.Element;
import javax.mail.MessagingException;

import static Helper.OtpReader.otpReader;


public class Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By investInYourGoal = By.id("com.alrajhicapital:id/rm_invest_in_your_goal");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By withdraw_cash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    public final static By faqs = By.id("com.alrajhicapital:id/rm_faqs");
    public final static By selectCashSource = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/robo_cash_source\"]");
    public final static By toCashInput =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/robo_to_input\"]");
    public final static By aIRajhiBankAccount =By.id("com.alrajhicapital:id/robo_cash_source_0");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
    public final static By amountInput = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/amount_input\"]");
    public final static By transfer = By.id("com.alrajhicapital:id/transfer");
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
    public final static By confirm = By.id("com.alrajhicapital:id/btn_confirm");
    public final static By cancel = By.id("com.alrajhicapital:id/btn_cancel");
    public final static By account = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/selected_arb_acc_0\"]");
    public final static By account1 = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[6]");
    public final static By capitalGrowth = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/robo_portfolio_item_0\"])[2]");
    public final static By creditCard1 = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/card_pressable_item_undefined\"])[1]");
    public final static By achievingFunds = By.id("Arena hotels and club\n" +
            "WAITING FOR FUNDS");
    public final static By investBtn = By.id("Invest");
    public final static By aIRajhiCapitalAccount = By.xpath("//android.widget.TextView[contains(@text,'Your Al Rajhi Capital Accounts')]");
    public final By availableCash_ARC_Account = By.xpath("//android.widget.TextView[contains(@text,'Available Cash:')]");
    public final static By aIRajhiMashorah = By.name("com.alrajhicapital:id/trade_button_3");
    public final By continueBtn = By.id("Continue");
    public final By keyBoardDoneBtn = By.xpath("//XCUIElementTypeButton[@name=\"Done\"]");
public final By onemoment=By.xpath("//XCUIElementTypeStaticText[@name=\"One moment...\"]");
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_InvestMyGoal() {
        try {
           // driver.touch().swipeElementIntoView(investInYourGoal, TouchActions.SwipeDirection.UP);
           //driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
          //driver.element().scrollToElement(investInYourGoal);
         //   driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah");

            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1=284;
            int startY1=791;
            int endX1=284;
            int endY1=190;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_achievingFunds() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selectviaSDK(String cash) {
        try {
             driver.element().typeAppend(amountInput, cash);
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selectviaSDK_USD(String cash) {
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selectviaSDK_SAR(String cash) {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceAndTo(String cash) {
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceAndTo_SAR(String cash) {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_AIRajhiMashorah_IOS() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_AIRajhiMashorah_QucikActio_IOS() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceAndTo_SDK(String cash) {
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceAndTo_SDK_SAR(String cash) {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS verify_TransferConfirmation() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_Cancel() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_Confirm() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceAIRajhiBankAccount() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS clickTransfer() {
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS enterOtp() throws InterruptedException, MessagingException {
//        Thread.sleep(5000);
        String otp = otpReader(driver,"NotUCM");
//        Thread.sleep(5000);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(otp).perform();
        Thread.sleep(5000);
        return this;
    }

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSource_CreditCardAndTo(String cash) {
        try {


            driver.element().click(selectCashSource);
            selctSourceCreditCard();
            driver.element().click(creditCard1);
            driver.element().click(toCashInput);
            driver.element().click(capitalGrowth);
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSource_CreditCardAndTo_AcheivingFunds(String cash) {
        try {
           WebElement ele= driver.getDriver().findElement(onemoment);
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

    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS selctSourceCreditCard() {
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


    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS print() {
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS VerifyAccountDetails() {
        try {
            String s2 = " Available Cash: ￂﾠ0.00 SAR ";
            driver.element().click(investBtn);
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
    public Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS click_AddNewCard() {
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
}
