package Pages.ROBO.Regression.Android;

import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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

    //public final static By investInYourGoal = By.id("com.alrajhicapital:id/rm_invest_in_your_goal");
    public final static By investInYourGoal = By.xpath("//android.widget.TextView[@text='Invest in your goals']");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By withdraw_cash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    public final static By faqs = By.id("com.alrajhicapital:id/rm_faqs");
    public final static By selectCashSource = By.id("com.alrajhicapital:id/robo_cash_source");
    public final static By toCashInput = By.id("com.alrajhicapital:id/robo_to_input");
    public final static By aIRajhiBankAccount = By.id("com.alrajhicapital:id/robo_cash_source_0");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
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
    public final static By fees_Value = By.xpath("(//android.widget.TextView[contains(@text,' ')])[8]");
    public final static By exchangeAmount = By.xpath("//android.widget.TextView[@text='Exchanged Amount']");
    public final static By expiresIn = By.xpath("//android.widget.TextView[@text='Expires In']");
    public final static By confirm = By.id("com.alrajhicapital:id/btn_confirm");
    public final static By cancel = By.id("com.alrajhicapital:id/btn_cancel");
    public final static By account1 = By.id("com.alrajhicapital:id/selected_arb_acc_0");
    public final static By account_USD = By.id("com.alrajhicapital:id/selected_arb_acc_1");
    public final static By portfolio_Item0_Automation1 = By.id("com.alrajhicapital:id/robo_portfolio_item_0");
    public final static By creditCard1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/card_pressable_item_undefined\"])[1]");
    public final static By achievingFunds = By.xpath("(//android.view.View[contains(@content-desc,'WAITING FOR FUNDS')])[1]");
    public final static By investBtn = By.xpath("//android.widget.Button[@content-desc=\"Invest\"]");
    public final static By aIRajhiCapitalAccount = By.xpath("//android.widget.TextView[contains(@text,'Your Al Rajhi Capital Accounts')]");
    public final By availableCash_ARC_Account = By.xpath("//android.widget.TextView[contains(@text,'Available Cash:')]");
    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");
    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By goToMashorah = By.xpath("//android.widget.TextView[@text='Go to Mashorah']");
    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");
    public static final By createYourPortfolio = By.xpath("//android.widget.Button[@content-desc='Create your portfolio']");
    public static final By investNow = By.xpath("//android.widget.Button[@text='Invest Now']");
    public static final By done = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By minAmountErrorMessage = By.xpath("//android.widget.TextView[@content-desc=\"Amount should be minimum  100.00  USD\"]");
    public static final By maxAmountErrorMessage = AppiumBy.accessibilityId("Amount should be maximum  10,000.00 USD");
    //public static final By activePortfolio = By.xpath("//android.view.View[contains(@content-desc,\"Only Money\")]");
    public static final By activePortfolio_Click = By.xpath("(//android.view.View[@content-desc=\"Capital protection\n" +
            "WAITING FOR FUNDS\"])[3]");
    public static final By activePortfolio = By.xpath("//*[contains(@content-desc,'Only Money RR')]");
    public static final By ok = AppiumBy.accessibilityId("OK");

    private final By selectToPortfolio(int index) {
        return By.id("com.alrajhicapital:id/robo_portfolio_item_" + index);
    }

    public static final By oneTimePassword = AppiumBy.accessibilityId("OTP has been sent");
    public static final By saudiMarketPortfolio = By.id("com.alrajhicapital:id/robo_cash_source_3");
    public static final By investmentFundPortfoio = By.id("com.alrajhicapital:id/robo_cash_source_4");
    public final static By crossIcon = By.xpath("//android.widget.ImageView");
    public final static By crossIcon_1 = By.xpath("(//android.widget.ImageView)[2]");
    public final static By home_Portfolio = By.xpath("(//android.widget.ImageView)[1]");
    @AndroidFindBy(accessibility = "One moment...")
    private WebElement pageLoader;

    public InvestMyGoal verifyActivateFirstPortfolio() {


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
            selctSourceAndTo_USD(String.valueOf(12000));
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
       /* try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
        }*/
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
      /*  try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate  Equal To Maximum Amount", " Equal to Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate Equal To Maximum Amount", "Error Equal To Maximum  Amount Not Allowed");
        }*/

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
        /*try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate LessThan Maximum  Amount", "Less Than Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate LessThanMaximum Amount", "Error Less Than Maximum Amount Allowed");
        }*/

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
        /*try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            ReportManager.LogResult("micPass", "Validate LessThan Maximum  Amount", "Less Than Maximum Amount Allowed ");
        }
        if (elementStatus) {
            ReportManager.LogResult("micFail", "Validate LessThanMaximum Amount", "Error Less Than Maximum Amount Allowed");
        }*/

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
        //  selctSourceAndTo_USD(String.valueOf(GreaterThanMaxAmount));
        selctSourceAndTo_USD(GreaterThanMaxAmount);
        System.out.println(GreaterThanMaxAmount);
        Boolean elementStatus = null;
        Thread.sleep(2000);
        if (driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed()) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed and Error Message Displayed");
        }
      /*  try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            }
        if (elementStatus) {
            ReportManager.LogResult("micPass", "Validate GreaterThan Maximum Amount", "Greater Than Maximum  Amount Not Allowed");
        }*/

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
        // Thread.sleep(2000);
        new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(maxAmountErrorMessage));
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
        Boolean elementStatus = null;

        if (driver.getDriver().findElement(transfer).isEnabled()) {
            ReportManager.LogResult("micPass", "Verify The enter the Less than Maximum Amount", "No Error Message Displayed for Entered Less than Maximum Amount ");
        }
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
            //driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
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
            driver.element().scrollToElement(achievingFunds);
            driver.element().click(achievingFunds);
            ReportManager.LogResult("micPass", "Verify click the Inc=vest My Goal Button", "Successfully clicked the Invest my Goal Button");
            Thread.sleep(2000);
            driver.element().click(investBtn);
            pageLoading_OneMomemt();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click the Inc=vest My Goal Button", "Error clicked the Invest my Goal Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal selctSourceAndTo(String cash) {
        try {
            Thread.sleep(2000);
            driver.element().typeAppend(amountInput, cash);
            Thread.sleep(2000);
            driver.element().click(selectCashSource);
            Thread.sleep(2000);
            selctSourceAIRajhiBankAccount();
            Thread.sleep(2000);
            driver.element().click(account1);
            Thread.sleep(2000);
            driver.element().click(toCashInput);
            Thread.sleep(2000);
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
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20));
            Thread.sleep(2000);
            //wait.until(ExpectedConditions.elementToBeClickable(selectCashSource));
            driver.element().click(selectCashSource);
            Thread.sleep(3000);
            //  wait.until(ExpectedConditions.elementToBeClickable(selectCashSource));
            selctSourceAIRajhiBankAccount();
            Thread.sleep(3000);
            //  wait.until(ExpectedConditions.elementToBeClickable(account_USD));
            driver.element().click(account_USD);
            Thread.sleep(3000);
            // wait.until(ExpectedConditions.elementToBeClickable(amountInput));
            driver.element().click(amountInput);
            Thread.sleep(3000);
            driver.element().typeAppend(amountInput, cash);
            Thread.sleep(2000);
            //wait.until(ExpectedConditions.elementToBeClickable(toCashInput));
            driver.touch().hideNativeKeyboard();
            driver.element().click(toCashInput);
            Thread.sleep(2000);
            //  wait.until(ExpectedConditions.elementToBeClickable(portfolio_Item0_Automation1));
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
            driver.element().isElementClickable(exchangeAmount);
            ReportManager.LogResult("micPass", "Verify Display the exchange-amount exist or Not ", "Successfully Displayed the exchange-amount");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Account Confirmation details", "Error Verify Account Confirmation details");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestMyGoal click_Cancel() {
        try {
            Thread.sleep(2000);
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
//        Thread.sleep(5000);
//        String otp = otpReader();
//        Thread.sleep(5000);
//        Actions actions = new Actions(driver.getDriver());
//        actions.sendKeys(otp).perform();
//        Thread.sleep(10000);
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
            driver.element().click(availableCash_ARC_Account);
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
            driver.element().click(availableCash_ARC_Account);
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
            driver.getDriver().findElement(to_PortfolioName).isDisplayed();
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

           /* if (driver.getDriver().findElement(fees_Value) != null) {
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
*/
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
        driver.element().click(aIRajhiBankAccount).click(account_USD);
        return this;
    }

    public InvestMyGoal clickOk() {
        try {
            driver.element().click(ok);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestMyGoal backToHome_Invest() throws InterruptedException {
        try {
            new TopBar(driver).clickOnBackBtn();
            driver.element().click(home_Portfolio);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestMyGoal pageLoading_OneMomemt() {

        for (int i = 0; i < 10; i++) {
            try {
                if (driver.getDriver().findElement((By) pageLoader).isDisplayed()) {
                    Thread.sleep(10000);
                }
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                break;

            }
        }
        return this;
    }
}