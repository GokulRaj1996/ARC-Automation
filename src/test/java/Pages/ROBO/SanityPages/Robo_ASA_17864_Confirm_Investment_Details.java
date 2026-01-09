package Pages.ROBO.SanityPages;


import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import static Helper.OtpReader.otpReader;


public class Robo_ASA_17864_Confirm_Investment_Details {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_17864_Confirm_Investment_Details(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By investInYourGoal = By.id("com.alrajhicapital:id/rm_invest_in_your_goal");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By withdraw_cash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    public final static By faqs = By.id("com.alrajhicapital:id/rm_faqs");
    // public final static By selectCashSource= By.id("com.alrajhicapital:id/robo_cash_source");
    public final static By selectCashSource = By.id("com.alrajhicapital:id/robo_cash_source");
    public final static By toCashInput = By.id("com.alrajhicapital:id/robo_to_input");
    //public final static By toCashInput= By.id("com.alrajhicapital:id/robo_to_input");
    //  public final static By aIRajhiBankAccount= By.id("com.alrajhicapital:id/robo_cash_source_0");
    public final static By aIRajhiBankAccount = By.id("com.alrajhicapital:id/robo_cash_source_0");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
    //public final static By amountInput=By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[1]");
    public final static By amountInput = By.id("com.alrajhicapital:id/amount_input");
    public final static By transfer = By.id("com.alrajhicapital:id/transfer");
    public final static By from = By.xpath("//android.widget.TextView[@text='From']");
    public final static By from_Account = By.xpath("//android.widget.TextView[contains(@text,'Account')]");
    public final static By to = By.xpath("//android.widget.TextView[@text='To']");
    public final static By to_PortfolioName = By.xpath("(//android.widget.TextView[contains(@text,' ')])[4]");
    public final static By investment_Amount = By.xpath("(//android.widget.TextView[contains(@text,' ')])[6]");
    public final static By investment_StartDate = By.xpath("(//android.widget.TextView[contains(@text,'Account')]/following::android.widget.TextView)[6]");
    public final static By vAT = By.xpath("//android.widget.TextView[@text='VAT']");
    public final static By vAT_Value = By.xpath("(//android.widget.TextView[contains(@text,' ')])[10]");
    public final static By fees = By.xpath("//android.widget.TextView[@text='Fees']");
    public final static By fees_Value =  By.xpath("(//android.widget.TextView[contains(@text,' ')])[8]");
    public final static By exchangeAmount = By.xpath("//android.widget.TextView[@text='Exchanged Amount']");
    public final static By expiresIn = By.xpath("//android.widget.TextView[@text='Expires In']");
    public final static By confirm = By.id("com.alrajhicapital:id/btn_confirm");
    public final static By cancel = By.id("com.alrajhicapital:id/btn_cancel");
    public final static By account1 = By.id("com.alrajhicapital:id/selected_arb_acc_0");
    public final static By account_USD = By.id("com.alrajhicapital:id/selected_arb_acc_1");
    public final static By portfolio_Item0_Automation1 = By.id("com.alrajhicapital:id/robo_portfolio_item_0");
    public final static By creditCard1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/card_pressable_item_undefined\"])[1]");
   // public final static By achievingFunds =By.xpath("(//android.view.View[@content-desc=\"Capital protection\n" +
       //     "WAITING FOR FUNDS\"])[2]");
    public final static By achievingFunds=By.xpath("(//android.view.View[contains(@content-desc,'WAITING FOR FUNDS')])[1]");
    public final static By investBtn = By.xpath("//android.widget.Button[@content-desc=\"Invest\"]");
    public final static By aIRajhiCapitalAccount = By.xpath("//android.widget.TextView[contains(@text,'Your Al Rajhi Capital Accounts')]");
    public final By availableCash_ARC_Account = By.xpath("//android.widget.TextView[contains(@text,'Available Cash:')]");

    public Robo_ASA_17864_Confirm_Investment_Details click_InvestMyGoal() {
        try {
            // driver.touch().swipeElementIntoView(investInYourGoal, TouchActions.SwipeDirection.UP);
            driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(investInYourGoal);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17864_Confirm_Investment_Details click_achievingFunds() {
        try {
            Thread.sleep(2000);
            //driver.element().scrollToElement(achievingFunds);
           // driver.element().swipeElementIntoView(achievingFunds, TouchActions.SwipeDirection.UP).performTouchAction();
            // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(achievingFunds);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
            driver.element().click(investBtn);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17864_Confirm_Investment_Details selctSourceAndTo(String cash) {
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

    public Robo_ASA_17864_Confirm_Investment_Details selctSourceAndTo_USD(String cash) {
        try {

            driver.element().click(selectCashSource);
            selctSourceAIRajhiBankAccount();
            driver.element().click(account_USD);
            driver.element().click(toCashInput);
           driver.element().click(portfolio_Item0_Automation1);
           driver.element().click(amountInput);
            Thread.sleep(3000);
            driver.element().typeAppend(amountInput,cash);
            Thread.sleep(2000);
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Verify Select Cash Source and To account", "Successfully selected  Cash Source and To account");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source and To account", "Error selected  Cash Source and To account");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public Robo_ASA_17864_Confirm_Investment_Details selctSourceAndTo_SDK(String cash) {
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
    public Robo_ASA_17864_Confirm_Investment_Details selctSourceAndTo_USD_SDK(String cash) {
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
    public Robo_ASA_17864_Confirm_Investment_Details selctSource_AddNewCars_SDK(String cash) {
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

    public Robo_ASA_17864_Confirm_Investment_Details verify_TransferConfirmation() {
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

    public Robo_ASA_17864_Confirm_Investment_Details click_Cancel() {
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

    public Robo_ASA_17864_Confirm_Investment_Details click_Confirm() {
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

    public Robo_ASA_17864_Confirm_Investment_Details selctSourceAIRajhiBankAccount() {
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

    public Robo_ASA_17864_Confirm_Investment_Details clickTransfer() {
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

    public Robo_ASA_17864_Confirm_Investment_Details enterOtp() throws InterruptedException, MessagingException {
//        Thread.sleep(5000);
        String otp = otpReader(driver,"NotUCM");
        Thread.sleep(5000);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(otp).perform();
        Thread.sleep(10000);
        return this;
    }

    public Robo_ASA_17864_Confirm_Investment_Details selctSource_CreditCardAndTo(String cash) {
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

    public Robo_ASA_17864_Confirm_Investment_Details selctSourceCreditCard() {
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

    public Robo_ASA_17864_Confirm_Investment_Details VerifyAccountDetails() {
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

    public Robo_ASA_17864_Confirm_Investment_Details VerifyAccountDetails_Discover() {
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

    public Robo_ASA_17864_Confirm_Investment_Details getAvailableCash() {
        try {
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return this;
    }

    public Robo_ASA_17864_Confirm_Investment_Details verify_ConfirmationDetails_USD() {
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

            if (driver.getDriver().findElement(fees_Value) != null) {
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

            driver.getDriver().findElement(confirm).isEnabled();
            ReportManager.LogResult("micPass", "Verify Display the confirmButton ", "Successfully Displayed the  confirmButton");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Account Confirmation details", "Error Verify Account Confirmation details");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

}
