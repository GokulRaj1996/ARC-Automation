package Pages.Superapp.Android;

import Helper.OtpReader;
import Helper.utils;
import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.util.Random;

public class InternalTransferpage {

    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InternalTransferpage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators //////////////

    private final By international = By.xpath("//android.widget.TextView[@text='International']");
    private final By saudiMarket = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    private final By internalTransferBtn = By.xpath("//android.widget.TextView[@text=\"Internal Transfer\"]");
    public static final By withDrawBTN = By.id("com.alrajhicapital:id/button_1");
    public static final By AddCashBTN = By.id("com.alrajhicapital:id/button_0");
    public static final By transferBtn = By.xpath("//android.widget.TextView[@text='Transfer']");
    public static final By internationalPortfolio = By.xpath("//android.widget.TextView[@text='International Portfolios']");
    public static final By IntTransfer = By.id("com.alrajhicapital:id/button_2");
    public static final By srcAccount = By.xpath("//android.widget.TextView[@text='C004110951 - USD']");
    public static final By screenLoader = By.xpath("//android.widget.Image[@text=\"processing\"]");
    public static final By withDrawBTNPFD = By.id("com.alrajhicapital:id/withdraw_button");
    public static final By withDrawBTNPFDIF = By.id("com.alrajhicapital:id/withdraw");
    public static final By AddCashBTNPFD = By.id("com.alrajhicapital:id/add_cash_button");
    public static final By AddCashBTNPFDAM = By.id("com.alrajhicapital:id/add_cash");
    public static final By IntTransferPFD = By.id("com.alrajhicapital:id/transfer_button");
    public static final By OTPSubmit = By.xpath("//android.widget.Button[@text=\"submit\"]");
    public static final By selectSRCARC = By.id("com.alrajhicapital:id/source_card_arc_account");
    public static final By selectSRCLB = By.id("com.alrajhicapital:id/source_card_saudi_market");
    public static final By selectSRCAM = By.id("com.alrajhicapital:id/source_card_investment_fund");
    public static final By selectSRCIB = By.id("com.alrajhicapital:id/source_card_international_market");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/transfer_option_0");
    public static final By DescBeneficiaries = By.id("com.alrajhicapital:id/source_card_beneficiary_account");
    public static final By DescCards = By.id("com.alrajhicapital:id/source_card_credit_cards");
    public static final By DescARBAccounts = By.id("com.alrajhicapital:id/source_card_arb_account");
    public static final By amountInputField = By.id("com.alrajhicapital:id/ucm_amount_input");
    public static final By withDrawCashBTN = By.id("com.alrajhicapital:id/withdraw_cash_ucm");
    public static final By transferCashBTN = By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[1]");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By OTPCard = By.xpath("//android.widget.EditText");
    public static final By selectBenfARB = By.xpath("//android.widget.TextView[@text='ARB']");
    public static final By confirmBTN = By.id("com.alrajhicapital:id/confirm_button");
    public static final By successMessage = By.xpath("//android.widget.TextView[contains(@text,'successfully')]");
    public static final By doneBTN = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By gotoDashboard = By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By scroller = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By availableCash = By.xpath("(//android.widget.TextView[contains(@text,'USD')])[2]");

    private By selectMarket(String market) {
        return By.id("com.alrajhicapital:id/" + market + "_pill");
    }

    private By selectPortfolio(String portfolio) {
        return By.id("com.alrajhicapital:id/home_" + portfolio + "_portfolio_card_0");
    }

    private By selectDesc(String Descname) {
        return By.xpath("//android.widget.TextView[@text='" + Descname + "']");
    }

    private By successMessage(String CardType) {
        return By.xpath("//android.widget.TextView[contains(@text,'" + CardType + "')]");
    }

    private By iBGetCurrencyLocater(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'" + IBCurrency + "')])[1]");
    }

    private By iBGetCurrencyLocatertoClick(String IBCurrency) {
        return By.xpath("//android.widget.TextView[contains(@text,'" + IBCurrency + "')]");
    }

    public void clickOk() throws Exception {
        final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
        //System.out.println("insideClickok_UCMTRANS");
        Boolean elementStatus = null;
        try {
            //Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(okBTN).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        // System.out.println("OK Status-"+elementStatus);
        if (elementStatus) {
            driver.element().click(okBTN);
        }
    }

    @Step("Click on WithDraw Button")
    public InternalTransferpage clickOnWithDrawButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawBTN);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        return this;
    }

    @Step("Click on AddCash Button")
    public InternalTransferpage clickOnAddCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(AddCashBTN);
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on InternalTransfer Button")
    public InternalTransferpage clickOnInternalTransferButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(IntTransfer);
        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                "Internal Transfer Button Clicked");
        return this;
    }

    @Step("Click on International portfolio Button")
    public InternalTransferpage clickOnInternationalPortfolioButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(internationalPortfolio);
        ReportManager.LogResult("micPass", "Click on International portfolio Button",
                "International portfolio Button Clicked");
        return this;
    }

    @Step("Click on Source Account Button")
    public InternalTransferpage clickOnSRCAccount() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(srcAccount);
        ReportManager.LogResult("micPass", "Click on SRC Account Button",
                "SRC Account Button Clicked");
        return this;
    }

    @Step("Select the Source ARC")
    public InternalTransferpage selectTheSourceARC(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCARC);
        ReportManager.LogResult("micPass", "Select the Source",
                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source ARC")
    public InternalTransferpage selectTheDestinationARC(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCARC);
        ReportManager.LogResult("micPass", "Select the Destination",
                "Al Rajhi Capital Account is Selected as " + TransactionType + " Destination");
        return this;
    }

    @Step("Select the Source LB")
    public InternalTransferpage selectTheSourceLB(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCLB);
        ReportManager.LogResult("micPass", "Select the Source",
                "Saudi market is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source AM")
    public InternalTransferpage selectTheSourceAM(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCAM);
        ReportManager.LogResult("micPass", "Select the Source",
                "Investment Fund is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source IB")
    public InternalTransferpage selectTheSourceIB(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCIB);
        ReportManager.LogResult("micPass", "Select the Source",
                "International Portfolios is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source IB")
    public InternalTransferpage selectTheSourceInternationalPortfolios(String Destination, String TransactionType, String IBCurrency) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(selectSRCIB);
        ReportManager.LogResult("micPass", "Select the Source", "International Portfolios is Selected as " + TransactionType + " TransactionType");
        //driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
        driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
       // Thread.sleep(5000);
        String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
        System.out.println(Locatertext);
        driver.element().touch().swipeElementIntoView(Locatertext);
        driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
        ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Portfolio")
    public InternalTransferpage selectThePortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to AllPortfolio")
    public InternalTransferpage NavigatetoAllPortfolio() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("all"), TouchActions.SwipeDirection.LEFT);
        driver.element().click(selectMarket("all"));
        ReportManager.LogResult("micPass", "Navigate to ALL Portfolio Filter", "ALL Portfolio Filter Selected Successfully");
        return this;
    }

    @Step("Navigate to LBPortfolio")
    public InternalTransferpage NavigatetoLBPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("sm"), TouchActions.SwipeDirection.LEFT);
        driver.element().click(selectMarket("sm"));
        ReportManager.LogResult("micPass", "Select the Source",
                "Saudi market is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("sm"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to AMPortfolio")
    public InternalTransferpage NavigatetoAMPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("if"), TouchActions.SwipeDirection.LEFT);
        driver.element().click(selectMarket("if"));
        ReportManager.LogResult("micPass", "Select the Source",
                "Investment Fund is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("if"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to IBPortfolio")
    public InternalTransferpage NavigatetoIBPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("ib"), TouchActions.SwipeDirection.LEFT);
        driver.element().click(selectMarket("ib"));
        ReportManager.LogResult("micPass", "Select the Source",
                "International Portfolios is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("ib"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Enter the Transaction Amount")
    public InternalTransferpage EnterTransactionAmount(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Random rand = new Random();
        int RN = rand.nextInt(99) + 100;
       // Thread.sleep(5000);
        utils.waitForElementToPresent(driver,amountInputField,5);
        driver.element().typeAppend(amountInputField, Integer.toString(RN));
        ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as " + Integer.toString(RN) + " SAR");
        return this;
    }

    @Step("Enter the Transaction Amount")
    public InternalTransferpage EnterTransactionAmountError(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().typeAppend(amountInputField, "500000000");
        ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as 500000000 SAR");
        return this;
    }

    @Step("Click on WithDraw Button")
    public InternalTransferpage clickOnWithDrawButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawBTNPFD);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        return this;
    }

    @Step("Click on WithDraw Button")
    public InternalTransferpage clickOnWithDrawButtonPFDIF() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawBTNPFDIF);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        return this;
    }

    @Step("Click on AddCash Button")
    public InternalTransferpage clickOnAddCashButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(AddCashBTNPFD);
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on AddCash Button")
    public InternalTransferpage clickOnAddCashButtonPFDAM() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(AddCashBTNPFDAM);
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on saudi market Button")
    public InternalTransferpage clickOnsaudiMarket() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(saudiMarket);
        ReportManager.LogResult("micPass", "Click on saudi market Button", "saudi market Button Clicked");
        return this;
    }

    @Step("Click on International Button")
    public InternalTransferpage clickOnInternational() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(international);
        ReportManager.LogResult("micPass", "Click on international Button", "international Button Clicked");
        return this;
    }

    @Step("Click on InternalTransfer Button")
    public InternalTransferpage clickOnInternalTransferButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(IntTransferPFD);
        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                "Internal Transfer Button Clicked");
        return this;
    }

    @Step("Select the Destination Beneficiaries")
    public InternalTransferpage selectTheDestinationBeneficiaries(String Destination, String TransactionType, String Descname) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(DescBeneficiaries);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        driver.element().click(selectDesc(Descname));
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        return this;
    }

    @Step("Select the Destination Cards")
    public InternalTransferpage selectTheDestinationCards(String Destination, String TransactionType, String Descname) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(DescCards);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        driver.element().click(selectDesc(Descname));
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        return this;
    }

    @Step("Select the Destination ARB Accounts")
    public InternalTransferpage selectTheDestinationARBAccounts(String Destination, String TransactionType, String Descname) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(DescARBAccounts);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        driver.element().click(selectDesc(Descname));
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        return this;
    }

    @Step("Select the Scorce ARB Accounts")
    public InternalTransferpage selectTheScorceARBAccounts(String Destination, String TransactionType, String Descname) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(DescARBAccounts);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        driver.element().click(selectDesc(Descname));
        ReportManager.LogResult("micPass", "Select Scorce as " + Descname, Descname + " Selected as Scorce");
        return this;
    }

    @Step("Select the Destination Saudi Market Portfolios")
    public InternalTransferpage selectTheDestinationSaudiMarketPortfolios(String Destination, String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(selectSRCLB);
        ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Destination Investment Funds Portfolios")
    public InternalTransferpage selectTheDestinationInvestmentFundsPortfolios(String Destination, String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination);
        driver.element().click(selectSRCAM);
        ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Destination International Portfolios")
    public InternalTransferpage selectTheDestinationInternationalPortfolios(String Destination, String TransactionType, String IBCurrency) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(Destination, TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(selectSRCIB);
        ReportManager.LogResult("micPass", "Select the Destination", "International Portfolios is Selected as " + TransactionType + " TransactionType");
        //driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
        driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
      //  Thread.sleep(5000);

        String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
        System.out.println(Locatertext);
        driver.element().touch().swipeElementIntoView(Locatertext);
        driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
        ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
        return this;
    }

    @Step("Click on WithDrawCash Button")
    public InternalTransferpage clickOnWithDrawCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawCashBTN);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked Successfully");
        return this;
    }

    @Step("Click on transfer Button")
    public InternalTransferpage clickOnTransferButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(transferCashBTN);
        ReportManager.LogResult("micPass", "Click on transfer Button", "transfer Button Clicked Successfully");
        return this;
    }

    @Step("Click on TransferCash Button")
    public InternalTransferpage clickOnTransferCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(transferCashBTN);
        ReportManager.LogResult("micPass", "Click on Transfer Cash Button", "Transfer Cash Button Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm Button")
    public InternalTransferpage clickOnConfirmButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(confirmBTN);
        ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
        return this;
    }

    @Step("Enter OTP")
    public InternalTransferpage EnterOTP(String OTP) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        if (!OTP.equalsIgnoreCase("None")) {

            Actions actions = new Actions(driver.getDriver());

            if (OTP.equalsIgnoreCase("Actual")) {
                Thread.sleep(20000);
                actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
            } else if (OTP.equalsIgnoreCase("CVV")) {
                Thread.sleep(5000);
                actions.sendKeys("123").perform();
                ReportManager.LogResult("micPass", "Enter CVV", "CVV Entered Successfully");
                driver.element().type(OTPCard, "123123");
                ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
                driver.element().click(OTPSubmit);
                ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
                Thread.sleep(20000);
                for (int i = 0; i < 10; i++) {
                    try {
                        if (driver.getDriver().findElement(screenLoader).isDisplayed()) {
                            Thread.sleep(10000);
                            System.out.println("InsideCondition");
                        }
                    } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                        break;

                    }
                }
            } else {
                Thread.sleep(5000);
                actions.sendKeys(OTP).perform();
            }
        }
        return this;
    }

    @Step("Validate Transaction")
    public InternalTransferpage ValidateTransaction(String TransactionType) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        Boolean elementstus;
        clickOk();
        elementstus = driver.element().isElementDisplayed(successMessage);
        if (elementstus == true) {
            ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            clickOk();
            if (TransactionType.equalsIgnoreCase("WithDraw") || TransactionType.equalsIgnoreCase("AddCash-SuperAppDashboard")) {
                driver.element().click(doneBTN);
                BaseTest.executionStatus = "Success";
            } else if (TransactionType.equalsIgnoreCase("InternalTransfer") || TransactionType.equalsIgnoreCase("AddCash")) {
                driver.element().click(gotoDashboard);
                BaseTest.executionStatus = "Success";
            }
        } else {
            ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
        }
        return this;
    }

    @Step("Validate Error")
    public InternalTransferpage ValidateError(String TransactionType, String ErroMessage) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        Boolean elementstus;
        elementstus = driver.element().isElementDisplayed(successMessage(ErroMessage));
        if (elementstus == true) {
            ReportManager.LogResult("micPass", "Check if Error Message is Displayed or Not", "Error Message is Displayed Successfully");
            driver.element().click(backBTN);
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
            driver.element().click(backBTN);
        }
        return this;
    }

    public InternalTransferpage enterAmount(String cash, int customAmount) {
        try {
            String availableCashString = null;
            int amount = 0;
            availableCashString = driver.getDriver().findElement(availableCash).getText();
            //  String[] parts = quantityString.split(" ");
            String integerPart = availableCashString.replaceAll("\\D+", "");
            amount = Integer.parseInt(integerPart);
            System.out.println(amount);

            if (cash.equalsIgnoreCase("Custom")) {
                amount = customAmount;
                System.out.println(amount);
            } else {
                if (cash.equalsIgnoreCase("high")) {
                amount = amount + 10;
                System.out.println(amount);
            }
            }

            driver.element().typeAppend(amountInputField, String.valueOf(amount));
            ReportManager.LogResult("micPass", "Enter the Amount ", "Entered The Amount Successfull");
            driver.touch().hideNativeKeyboard();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
@Step("Enter SAR Amount")

public InternalTransferpage enterAmount_SAR(int amount)
{
    utils.waitForElementToPresent(driver,amountInputField,10);
    driver.element().typeAppend(amountInputField, String.valueOf(amount));
    Report.ReportManager.LogResult("micPass","Verify Enter the Amount in SAR","Amount entered is:"+amount+ "Successful");
    return this;
}
    @Step("validate on internal transfer page")
    public InternalTransferpage validateOnInternalTransfer() {
        ReportManager = new ReportManager(driver);

        driver.verifyThat().element(internalTransferBtn).exists().perform();
        ReportManager.LogResult("micPass", "Verify  on internal Transfer Btn", "Select the internal Transfer Btn");

        return this;
    }
}

