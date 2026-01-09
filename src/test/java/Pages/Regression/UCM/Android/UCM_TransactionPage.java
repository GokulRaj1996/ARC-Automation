package Pages.Regression.UCM.Android;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import javax.mail.MessagingException;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ibm.db2.jcc.am.by;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.gui.element.TouchActions.SwipeDirection;
import com.shaft.tools.io.internal.ReportManagerHelper;

import Helper.OtpReader;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.testng.thread.IThreadWorkerFactory;

public class UCM_TransactionPage {
    public static SHAFT.GUI.WebDriver driver;

    public UCM_TransactionPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager ReportManager = new ReportManager(driver);
    public static final By discoverMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By myPortfolioAM = By.id("com.alrajhicapital:id/if_my_portfolios");
    public static final By myPortfolioLB = By.id("com.alrajhicapital:id/sm_my_portfolios");
    public static final By myPortfolioIB = By.id("com.alrajhicapital:id/ib_my_portfolios");
    public static final By withDrawBTN = By.id("com.alrajhicapital:id/button_1");
    public static final By AddCashBTN = By.id("com.alrajhicapital:id/ucm_tab_0");
    public static final By IntTransfer = By.id("com.alrajhicapital:id/ucm_tab_1");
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
    public static final By DescARBAccounts = By.id("com.alrajhicapital:id/source_card_beneficiary_account");
    public static final By srcARBAccounts = By.id("com.alrajhicapital:id/source_card_arb_account");
    public static final By amountInputField = By.id("com.alrajhicapital:id/ucm_amount_input");
    public static final By withDrawCashBTN = By.id("com.alrajhicapital:id/withdraw_cash_ucm");
    public static final By transferCashBTN = By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[1]");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By OTPCard = By.xpath("//android.widget.EditText");
    public static final By OTPIOS = By.xpath("//XCUIElementTypeSecureTextField[@name=\"otp\"]");
    public static final By OTPSubmitIOS = By.xpath("//XCUIElementTypeButton[@name=\"submit\"]");
    public static final By selectBenfARB = By.xpath("//android.widget.TextView[@text='ARB']");
    public static final By confirmBTN = By.id("com.alrajhicapital:id/confirm_button");
    public static final By successMessage = By.id("com.alrajhicapital:id/title_text");
    public static final By successMessageIOS = By.name("com.alrajhicapital:id/homepage_tab_0");
    public static final By doneBTN = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By gotoDashboard = By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By surveyCloseBtn = By.id("com.alrajhicapital:id/close_survey_button");
    public static final By scroller = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
    public static final By availableCashAndroid = By.xpath("((//android.view.ViewGroup[contains(@resource-id,'com.alrajhicapital:id/transfer_option')])[2]/android.view.ViewGroup)[2]//android.view.ViewGroup/android.widget.TextView[@text='Available cash']/../android.widget.TextView[1]");
    public static final By ARCAvailableCash = By.xpath("((//android.widget.TextView[@text='Total Cash'])[2]/../android.widget.TextView)[2]");
    public static final By LBAvailableCash = By.id("com.alrajhicapital:id/sm_cash_item_0_value");
    public static final By hideKeyBoard = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Enter your Amount\"]");
    public static final By TotalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_value");
    public static final By Accounts_Cards = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_overview_accounts_cards_button");
    public static final By TotalCashValue = By.xpath("(//android.widget.TextView[@text='Total amount']/../android.widget.TextView)[2]");
    public static final By TotalCashValue_IOS1 = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Total amount\"]/following::XCUIElementTypeStaticText[contains(@value,'SAR')]");
    public static final By TotalCashValue_IOS = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Total amount\"]/following-sibling::XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press']");
    public static final By ExchangeRateValue = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"Total amount\"]/following-sibling::android.widget.TextView");
    public static final By viewMore = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/ib_cash_item_2_item_press\"]/following-sibling::android.view.ViewGroup");
    public static final By IBNavigate = By.id("com.alrajhicapital:id/ib_cash_item_2_item_press");
    public static final By withdraw_InternalTransfer = By.xpath("//android.widget.TextView[@text='Withdraw / Transfer']");
    public static final By addCashButton = By.xpath("(//android.widget.TextView[@text='Add Cash'])[2]");
    public static final By addCashSource = By.id("com.alrajhicapital:id/add_cash_source");
    public static final By addCashDestination = By.id("com.alrajhicapital:id/add_cash_destination");
    public static final By selectBtn = By.id("com.alrajhicapital:id/select_button");
    public static final By selectSRCARB = By.id("com.alrajhicapital:id/source_card_arb_account");
    public static final By OTP = By.xpath("//android.widget.EditText");
    public static final By OKBTN = By.xpath("//android.widget.TextView[@text=\"OK\"]");

    private By selectMarket(String market) {
        return By.id("com.alrajhicapital:id/" + market + "_pill");
    }

    private static By selectMasterCard = By.id("com.alrajhicapital:id/source_card_credit_cards_0");
    private static By slectMADACard = By.id("com.alrajhicapital:id/source_card_credit_cards_1");

    private By selectPortfolio(String portfolio) {
        return By.id("com.alrajhicapital:id/home_" + portfolio + "_portfolio_card_0");
    }

    private static final By selectSRCCARD = By.id("com.alrajhicapital:id/source_card_credit_cards");

    private By selectDesc(String Descname) {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            return By.id("com.alrajhicapital:id/transfer_option_" + Descname);
        } else {
            return By.id("com.alrajhicapital:id/transfer_option_" + Descname);
        }
    }

    private By selectaccount(String Index) {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            return By.id("com.alrajhicapital:id/transfer_option_" + Index);
        } else {
            return By.id("com.alrajhicapital:id/transfer_option_" + Index);
        }
    }

    private By selectSRCARCAccount(int Index) {
        return By.id("com.alrajhicapital:id/source_card_arc_account_" + Index);
    }

    private By selectSRCLBAccount(int Index) {
        return By.id("com.alrajhicapital:id/source_card_saudi_market_" + Index);
    }

    private By selectSRCAMAccount(int Index) {
        return By.id("com.alrajhicapital:id/source_card_investment_fund_" + Index);
    }

    private By selectSRCARBAccount(int Index) {
        return By.id("com.alrajhicapital:id/source_card_arb_account_" + Index);
    }

    private By selectSRCIBAccount(int Index) {
        return By.id("com.alrajhicapital:id/source_card_international_market_2" + Index);
    }

    private By successMessage(String CardType) {
        return By.xpath("//android.widget.TextView[contains(@text,'" + CardType + "')]");
    }

    private By selectCard(String Card) {
        //return By.id("com.alrajhicapital:id/source_card_"+Card);
        //return By.id("com.alrajhicapital:id/source_card_credit_cards");
        return By.xpath("//android.view.ViewGroup[@content-desc='Credit Card / Mada, Button']");
    }

    private By DescCard(String Card) {
        //return By.id("com.alrajhicapital:id/source_card_"+Card);
        //return By.id("com.alrajhicapital:id/source_card_credit_cards");
        return By.id("com.alrajhicapital:id/transfer_option_" + Card);
    }

    private By iBGetCurrencyLocater(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'" + IBCurrency + "')])[1]");
    }

    private By iBGetCurrencyLocaterAC(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'- " + IBCurrency + "')])[1]");
    }

    private By iBGetCurrencyLocatertoClick(String IBCurrency) {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            return By.xpath("//android.widget.TextView[contains(@text,'" + IBCurrency + "')]");
        } else {
            if (IBCurrency == "sar") {
                return By.xpath("(//XCUIElementTypeStaticText[@label='" + IBCurrency + "'])[1]");
            } else {
                return By.xpath("(//XCUIElementTypeStaticText[@label='" + IBCurrency + "'])[1]");
            }

        }
    }

    private By iBGetCurrencyAvailableCash(String IBCurrency) {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            return By.xpath("(//android.widget.TextView[contains(@text,'" + IBCurrency + "')]/../android.view.ViewGroup/android.widget.TextView)[1]");
        } else {
            if (IBCurrency == "sar") {
                return By.xpath("(//XCUIElementTypeStaticText[@label='" + IBCurrency + "'])[1]");
            } else {
                return By.xpath("(//XCUIElementTypeStaticText[@label='" + IBCurrency + "'])[1]");
            }

        }
    }

    public static void clickOk() throws Exception {
        final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
        //System.out.println("insideClickok_UCMTRANS");
        Boolean elementStatus = null;
        try {
            Thread.sleep(5000);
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

    public static void closeSurvey() throws Exception {
        final By surveyCloseBtn = By.id("com.alrajhicapital:id/close_survey_button");
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOfElementLocated(surveyCloseBtn));
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Boolean elementStatus = null;
        try {
            Thread.sleep(3000);
            elementStatus = driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
            //  elementStatus=driver.element().isElementDisplayed(surveyCloseBtn);
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(surveyCloseBtn);
            Thread.sleep(5000);
            driver.element().click(surveyCloseBtn);
        }
    }

    public static Boolean CheckElement(By By) throws Exception {
        final By surveyCloseBtn = By;
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(surveyCloseBtn));
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Boolean elementStatus = null;
        try {
            Thread.sleep(3000);
            elementStatus = driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        return elementStatus;
    }

    public static void clickNotNow() throws Exception {
        final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
        //System.out.println("insideClickok_UCMTRANS");
        Boolean elementStatus = null;
        try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(NotNow).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        // System.out.println("OK Status-"+elementStatus);
        if (elementStatus) {
            driver.element().click(NotNow);
        }
    }

    public static boolean VerifyElementStatus(By Locater) throws Exception {
        Boolean elementStatus = null;
        try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(Locater).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        return elementStatus;
    }

    @Step("Click on WithDraw Button")
    public UCM_TransactionPage clickOnWithDrawButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(withDrawBTN);
            ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        } else {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(209, 371)).perform();
            ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        }
        return this;
    }

    @Step("Click on AddCash Button")
    public UCM_TransactionPage clickOnAddCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(AddCashBTN);
        } else {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(80, 371)).perform();
        }
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on InternalTransfer Button")
    public UCM_TransactionPage clickOnInternalTransferButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(IntTransfer);
            ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                    "Internal Transfer Button Clicked");
        } else {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(345, 371)).perform();
        }
        return this;
    }

    @Step("Select the Source ARC")
    public UCM_TransactionPage selectTheSourceARC(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCARC);
        ReportManager.LogResult("micPass", "Select the Source",
                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Click on Discoer Menu")
    public UCM_TransactionPage ClickonDiscoverMenu() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(discoverMenu);
        ReportManager.clickGotit();
        ReportManager.LogResult("micPass", "Click on DiscoverMenu",
                "Discover Menu Clicked Successfully");
        return this;
    }

    @Step("Click on My Portfolio for AM")
    public UCM_TransactionPage SelectAMMYPortfolio() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(myPortfolioAM);
        ReportManager.LogResult("micPass", "Click on My Portfolio for AM",
                "My Portfolio for AM Clicked Successfully");
        return this;
    }

    @Step("Click on My Portfolio for IB")
    public UCM_TransactionPage SelectIBMYPortfolio() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(myPortfolioIB);
        ReportManager.LogResult("micPass", "Click on My Portfolio for AM",
                "My Portfolio for AM Clicked Successfully");
        return this;
    }

    @Step("Click on My Portfolio for LB")
    public UCM_TransactionPage SelectLBMYPortfolio() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(myPortfolioLB);
        ReportManager.LogResult("micPass", "Click on My Portfolio for AM",
                "My Portfolio for AM Clicked Successfully");
        return this;
    }

    @Step("Swipe the Screen")
    public UCM_TransactionPage SwipetheScreenIOS(String Direction) throws InterruptedException {
        final int ANIMATION_TIME = 200; // ms
        final HashMap<String, String> scrollObject = new HashMap<String, String>();

        switch (Direction) {
            case "DOWN": // from up to down (! differs from mobile:scroll)
                scrollObject.put("direction", "down");
                break;
            case "UP": // from down to up  (! differs from mobile:scroll)
                scrollObject.put("direction", "up");
                break;
            case "LEFT": // from right to left  (! differs from mobile:scroll)
                scrollObject.put("direction", "left");
                break;
            case "RIGHT": // from left to right  (! differs from mobile:scroll)
                scrollObject.put("direction", "right");
                break;
            default:
                throw new IllegalArgumentException("mobileSwipeScreenIOS(): dir: '" + Direction + "' NOT supported");
        }
        try {
            //driver.element().executeNativeMobileCommand("mobile:swipe", scrollObject);
            driver.element().executeNativeMobileCommand("mobile:swipe", scrollObject);
            Thread.sleep(ANIMATION_TIME); // always allow swipe action to complete
        } catch (Exception e) {
            System.err.println("mobileSwipeScreenIOS(): FAILED\n" + e.getMessage());

        }
        return this;
    }

    @Step("Tap on First Portfoloio")
    public UCM_TransactionPage TaponPortfolioAM() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(213, 464)).perform();
        ReportManager.LogResult("micPass", "Click on AM Portfolio",
                "AM Portfolio Clicked Successfully");
        return this;
    }

    @Step("Tap on First Portfoloio")
    public UCM_TransactionPage TaponPortfolioIB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(243, 425)).perform();
        ReportManager.LogResult("micPass", "Click on AM Portfolio",
                "IB Portfolio Clicked Successfully");
        return this;
    }

    @Step("Tap on First Portfoloio")
    public UCM_TransactionPage TaponPortfolioLB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(7000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(252, 165)).perform();
        //.tap(PointOption.point(252, 420)).perform();
        ReportManager.LogResult("micPass", "Click on AM Portfolio",
                "AM Portfolio Clicked Successfully");
        System.out.println("TaponPortfolioLB");
        return this;
    }

    @Step("Tap on First Portfoloio")
    public UCM_TransactionPage TaponPortfolioLB_LB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(7000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                //.tap(PointOption.point(252, 165)).perform();
                .tap(PointOption.point(252, 420)).perform();
        ReportManager.LogResult("micPass", "Click on AM Portfolio",
                "AM Portfolio Clicked Successfully");
        System.out.println("TaponPortfolioLB");
        return this;
    }

    @Step("Tap on Internal Transfer")
    public UCM_TransactionPage TaponInternalTransfer() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(344, 393)).perform();
        ReportManager.LogResult("micPass", "Click on Internal Transfer",
                "Internal Transfer Clicked Successfully");
        return this;
    }

    @Step("Tap on Internal Transfer")
    public UCM_TransactionPage TaponInternalTransferLB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(7000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(347, 420)).perform();
        ReportManager.LogResult("micPass", "Click on Internal Transfer",
                "Internal Transfer Clicked Successfully");
        System.out.println("TaponInternalTransfer");
        return this;
    }

    @Step("Tap on AddCash")
    public UCM_TransactionPage TaponAddCashLB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(91, 438)).perform();
        ReportManager.LogResult("micPass", "Click on Add Cash",
                "Add Cash Clicked Successfully");
        System.out.println("TaponAddCashLB");
        return this;
    }

    @Step("Tap on AddCash")
    public UCM_TransactionPage TaponAddCashAM() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(89, 393)).perform();
        ReportManager.LogResult("micPass", "Click on Add Cash",
                "Add Cash Clicked Successfully");
        System.out.println("TaponAddCashLB");
        return this;
    }

    @Step("Tap on AddCash")
    public UCM_TransactionPage TaponAddCashIB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(10000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(92, 425)).perform();
        ReportManager.LogResult("micPass", "Click on Add Cash",
                "Add Cash Clicked Successfully");
        System.out.println("TaponAddCashIB");
        return this;
    }

    @Step("Tap on Internal Transfer")
    public UCM_TransactionPage TaponInternalTransferIB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(10000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(341, 473)).perform();
        ReportManager.LogResult("micPass", "Click on Internal Transfer",
                "Internal Transfer Clicked Successfully");
        System.out.println("TaponInternalTransferIB");
        return this;
    }

    @Step("Tap on WithdrawCash")
    public UCM_TransactionPage TaponWithdrawCashLB() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(221, 438)).perform();
        ReportManager.LogResult("micPass", "Click on Withdraw Cash",
                "Add Withdraw Clicked Successfully");
        System.out.println("TaponWithdrawCashLB");
        return this;
    }

    @Step("Tap on WithdrawCash")
    public UCM_TransactionPage TaponWithdrawCashAM() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Thread.sleep(5000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(221, 393)).perform();
        ReportManager.LogResult("micPass", "Click on Withdraw Cash",
                "Withdraw Cash Clicked Successfully");
        System.out.println("TaponAddCashLB");
        return this;
    }


    @Step("Select the Source ARC")
    public UCM_TransactionPage selectTheDestinationARC(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCARC);
        ReportManager.LogResult("micPass", "Select the Destination",
                "Al Rajhi Capital Account is Selected as " + TransactionType + " Destination");
        return this;
    }

    @Step("Verify the Available Cash")
    public UCM_TransactionPage getAvailableCash() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        BaseTest.currentAvailableCash = driver.element().getText(availableCashAndroid);
        ReportManager.LogResult("micPass", "Verify the Available Cash",
                "Currnet Available Cash is " + BaseTest.currentAvailableCash);
        return this;
    }

    @Step("Select the Source LB")
    public UCM_TransactionPage selectTheSourceLB(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCLB);
        ReportManager.LogResult("micPass", "Select the Source",
                "Saudi market is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source AM")
    public UCM_TransactionPage selectTheSourceAM(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCAM);
        ReportManager.LogResult("micPass", "Select the Source",
                "Investment Fund is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source IB")
    public UCM_TransactionPage selectTheSourceIB(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectSRCIB);
        ReportManager.LogResult("micPass", "Select the Source",
                "International Portfolios is Selected as " + TransactionType + " Source");
        return this;
    }

    @Step("Select the Source IB")
    public UCM_TransactionPage selectTheSourceInternationalPortfolios(String Destination, String TransactionType, String IBCurrency) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
        }
        driver.element().click(selectSRCIB);
        ReportManager.LogResult("micPass", "Select the Source", "International Portfolios is Selected as " + TransactionType + " TransactionType");
        //driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
        //driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
        if (IBCurrency.equalsIgnoreCase("JPY")) {
            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
        }
        Thread.sleep(5000);
        String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
        System.out.println(Locatertext);
        driver.element().touch().swipeElementIntoView(Locatertext);
        driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
        ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Portfolio")
    public UCM_TransactionPage selectThePortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to AllPortfolio")
    public UCM_TransactionPage NavigatetoAllPortfolio() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("all"), SwipeDirection.LEFT);
        driver.element().click(selectMarket("all"));
        ReportManager.LogResult("micPass", "Navigate to ALL Portfolio Filter", "ALL Portfolio Filter Selected Successfully");
        return this;
    }

    @Step("Navigate to LBPortfolio")
    public UCM_TransactionPage NavigatetoLBPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        //driver.element().touch().swipeElementIntoView(scrollH, selectMarket("sm"), SwipeDirection.LEFT);
        driver.element().click(selectMarket("sm"));
        ReportManager.LogResult("micPass", "Select the Source",
                "Saudi market is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("sm"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to AMPortfolio")
    public UCM_TransactionPage NavigatetoAMPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("if"), SwipeDirection.LEFT);
        driver.element().click(selectMarket("if"));
        ReportManager.LogResult("micPass", "Select the Source",
                "Investment Fund is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("if"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Navigate to IBPortfolio")
    public UCM_TransactionPage NavigatetoIBPortfolio(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(scrollH, selectMarket("ib"), SwipeDirection.LEFT);
        driver.element().click(selectMarket("ib"));
        ReportManager.LogResult("micPass", "Select the Source",
                "International Portfolios is Selected as " + TransactionType + " Source");
        driver.element().click(selectPortfolio("ib"));
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Enter the Transaction Amount")
    public UCM_TransactionPage EnterTransactionAmount(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        Random rand = new Random();
        int RN = rand.nextInt(99) + 100;
        //int RN=rand.nextInt(9);
        Thread.sleep(5000);
        BaseTest.transactionAmount = Integer.toString(RN);
        driver.element().typeAppend(amountInputField, Integer.toString(RN));
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().click(hideKeyBoard);
        }
        ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as " + Integer.toString(RN) + " SAR");
        return this;
    }

    @Step("Enter the Transaction Amount")
    public UCM_TransactionPage EnterTransactionAmountError(String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().typeAppend(amountInputField, "500000000");
        ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as 500000000 SAR");
        return this;
    }

    @Step("Verify the TransactionAmount")
    public UCM_TransactionPage checkTransactionAmount(String TransactionType, String Currency) throws Exception {
        ReportManager ReportManager = new ReportManager(driver);
        if (!CheckElement(Accounts_Cards)) {
            driver.element().click(TotalCash);
        }

        String AvailablCash = null;
        if (TransactionType.equalsIgnoreCase("ARC")) {
            AvailablCash = driver.element().getText(ARCAvailableCash);
            String AvailableCash1[] = BaseTest.currentAvailableCash.split(" ");
            BaseTest.currentAvailableCash = AvailableCash1[0].replace(",", "");
            String AvailableCash2[] = AvailablCash.split(" ");
            AvailablCash = AvailableCash2[0].replace(",", "");
        } else if (TransactionType.equalsIgnoreCase("IB")) {
            driver.element().touch().swipeElementIntoView("International Brokerage - Available Cash");
            swipebyLocation(521, 2018, 521, 1563);
            List<WebElement> element = driver.getDriver().findElements(viewMore);
            element.getLast().click();
            driver.element().scrollToElement(iBGetCurrencyLocaterAC(Currency));
            Thread.sleep(5000);
            String Locatertext = driver.element().getText(iBGetCurrencyLocaterAC(Currency));
            System.out.println(Locatertext);
            driver.element().touch().swipeElementIntoView(Locatertext);
            AvailablCash = driver.element().getText(iBGetCurrencyAvailableCash(Locatertext));
            String AvailableCash1[] = BaseTest.currentAvailableCash.split(" ");
            BaseTest.currentAvailableCash = AvailableCash1[0].replace(",", "");
            String AvailableCash2[] = AvailablCash.split(" ");
            AvailablCash = AvailableCash2[0].replace(",", "");
        } else if (TransactionType.equalsIgnoreCase("LB")) {
            swipebyLocation(521, 1563, 521, 2018);
            Thread.sleep(5000);
            AvailablCash = driver.element().getText(LBAvailableCash);
            String AvailableCash1[] = BaseTest.currentAvailableCash.split(" ");
            BaseTest.currentAvailableCash = AvailableCash1[0].replace(",", "");
            String AvailableCash2[] = AvailablCash.split(" ");
            AvailablCash = AvailableCash2[0].replace(",", "");
        }
        String CalculatedAvailableCash = Float.toString(Float.parseFloat((BaseTest.currentAvailableCash)) + Float.parseFloat((BaseTest.transactionAmount)));
        System.out.println(Float.toString(Float.parseFloat(CalculatedAvailableCash) - Float.parseFloat(AvailablCash)));
        if (Float.parseFloat(CalculatedAvailableCash) - Float.parseFloat(AvailablCash) <= 1) {
            ReportManager.LogResult("micPass", "Verify the Available Cash After the Transaction ", "Current Available Cash Match with Expected - " + AvailablCash);
        } else {
            ReportManager.LogResult("micFail", "Verify the Available Cash After the Transaction ", "Current Available Cash Not Match with Expected - Actual " + AvailablCash + " and the Expcted is " + CalculatedAvailableCash);
        }
        driver.element().click(backBTN);
        return this;
    }

    @Step("Swipe By Location")
    public UCM_TransactionPage swipebyLocation(int StartX, int StartY, int endX, int endY) throws InterruptedException {
        Thread.sleep(4000);
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        var start = new Point(StartX, StartY);
        var end = new Point(endX, endY);
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(), start.getY()));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000),
                PointerInput.Origin.viewport(), end.getX(), end.getY()));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        appiumDriver.perform(List.of(swipe));
        return this;
    }

    @Step("Click on WithDraw Button")
    public UCM_TransactionPage clickOnWithDrawButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawBTNPFD);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        return this;
    }

    @Step("Click on WithDraw Button")
    public UCM_TransactionPage clickOnWithDrawButtonPFDIF() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawBTNPFDIF);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
        return this;
    }

    @Step("Click on AddCash Button")
    public UCM_TransactionPage clickOnAddCashButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(AddCashBTNPFD);
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on AddCash Button")
    public UCM_TransactionPage clickOnAddCashButtonPFDAM() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(AddCashBTNPFDAM);
        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
        return this;
    }

    @Step("Click on InternalTransfer Button")
    public UCM_TransactionPage clickOnInternalTransferButtonPFD() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(IntTransferPFD);
        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                "Internal Transfer Button Clicked");
        return this;
    }

    @Step("Select the Destination Beneficiaries")
    public UCM_TransactionPage selectTheDestinationBeneficiaries(String Destination, String TransactionType, String Descname, String Index) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
		/*if (BaseTest.device.equalsIgnoreCase("Android")){
			driver.element().touch().swipeElementIntoView(Destination);
		}*/
        driver.element().click(DescBeneficiaries);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(selectaccount(Index));
        } else {
            driver.element().click(selectDesc(Index));
        }
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        return this;
    }

    @Step("Select the Destination Cards")
    public UCM_TransactionPage selectTheDestinationCards(String Destination, String TransactionType, String Descname, String Index) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);

        if (Destination.equalsIgnoreCase("Credit Card / Mada")) {
            driver.element().click(By.id("com.alrajhicapital:id/source_card_credit_cards"));
        }
        driver.element().click(DescCard(Index));
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
		/*if (BaseTest.device.equalsIgnoreCase("Android")){
			driver.element().click(selectDesc(Descname));
		}else {
			driver.element().click(selectDesc(Index));
		}*/
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        return this;
    }

    @Step("Select the Destination ARB Accounts")
    public UCM_TransactionPage selectTheDestinationARBAccounts(String Destination, String TransactionType, String Descname, String Index) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
	/*	if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().touch().swipeElementIntoView(Destination);
		}*/
        driver.element().click(DescARBAccounts);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(selectDesc(Descname));
        } else {
            driver.element().click(selectDesc(Index));
        }
        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
        /*
         * driver.element().touch().swipeElementIntoView(Destination);
         * driver.element().click(DescARBAccounts);
         * ReportManager.LogResult("micPass","Click on "+Destination,
         * Destination+" Link Clicked"); driver.element().click(selectDesc(Descname));
         * ReportManager.LogResult("micPass","Select Destintion as "+Descname,
         * Descname+" Selected as Destination");
         */
        return this;
    }

    @Step("Select the Scorce ARB Accounts")
    public UCM_TransactionPage selectTheScorceARBAccounts(String Destination, String TransactionType, String Descname, String Index) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
        }
        driver.element().click(DescARBAccounts);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(selectDesc(Descname));
        } else {
            driver.element().click(selectDesc(Index));
        }
        ReportManager.LogResult("micPass", "Select Scorce as " + Descname, Descname + " Selected as Scorce");
        return this;
    }

    @Step("Select the Scorce ARB Accounts")
    public UCM_TransactionPage selectInvestScorceARBAccounts(String Destination, String TransactionType, String Descname, String Index) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
        }
        driver.element().click(srcARBAccounts);
        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(selectDesc(Index));
        } else {
            driver.element().click(selectDesc(Index));
        }
        ReportManager.LogResult("micPass", "Select Scorce as " + Descname, Descname + " Selected as Scorce");
        return this;
    }

    @Step("Select the Destination Saudi Market Portfolios")
    public UCM_TransactionPage selectTheDestinationSaudiMarketPortfolios(String Destination, String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
        }
        driver.element().click(selectSRCLB);
        ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Destination Investment Funds Portfolios")
    public UCM_TransactionPage selectTheDestinationInvestmentFundsPortfolios(String Destination, String TransactionType) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
        }
        driver.element().click(selectSRCAM);
        ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");
        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
        return this;
    }

    @Step("Select the Destination International Portfolios")
    public UCM_TransactionPage selectTheDestinationInternationalPortfolios(String Destination, String TransactionType, String IBCurrency) throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().touch().swipeElementIntoView(Destination);
            driver.element().click(selectSRCIB);
            ReportManager.LogResult("micPass", "Select the Destination", "International Portfolios is Selected as " + TransactionType + " TransactionType");
            //driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
            if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                    || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                Thread.sleep(5000);
                String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                System.out.println(Locatertext);
                driver.element().touch().swipeElementIntoView(Locatertext);
                driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
                ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
            } else if (IBCurrency.equalsIgnoreCase("JPY")) {
                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                Thread.sleep(5000);
                String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                System.out.println(Locatertext);
                driver.element().touch().swipeElementIntoView(Locatertext);
                driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
                ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
            } else if (IBCurrency.equalsIgnoreCase("SAR")) {
                driver.element().click(By.id("com.alrajhicapital:id/transfer_option_0"));
            }


        } else {
            driver.element().click(selectSRCIB);
            ReportManager.LogResult("micPass", "Select the Destination", "International Portfolios is Selected as " + TransactionType + " TransactionType");
            driver.element().click(iBGetCurrencyLocatertoClick(IBCurrency));
            ReportManager.LogResult("micPass", "Select the Portfolio", IBCurrency.toUpperCase() + " Postfolio Selected Successfully");
        }
        return this;
    }

    @Step("Click on WithDrawCash Button")
    public UCM_TransactionPage clickOnWithDrawCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(withDrawCashBTN);
        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked Successfully");
        return this;
    }

    @Step("Click on TransferCash Button")
    public UCM_TransactionPage clickOnTransferCashButton() throws InterruptedException {
        ReportManager ReportManager = new ReportManager(driver);
        driver.element().click(transferCashBTN);
        ReportManager.LogResult("micPass", "Click on Transfer Cash Button", "Transfer Cash Button Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm Button")
    public UCM_TransactionPage clickOnConfirmButton() throws Exception {
        ReportManager ReportManager = new ReportManager(driver);
        String AvailablCash = null;
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            if (CheckElement(ExchangeRateValue)) {
                AvailablCash = driver.element().getText(ExchangeRateValue);
            } else {

                AvailablCash = driver.element().getText(TotalCashValue);
            }
        } else {
            System.out.println("Enter into IOS");
            AvailablCash = driver.element().getText(TotalCashValue_IOS);
            Thread.sleep(1000);

        }

        String AvailableCash1[] = AvailablCash.split(" ");
        BaseTest.transactionAmount = AvailableCash1[0].replace(",", "");
        ReportManager.LogResult("micPass", "Verify the Transaction Amount after Deduction", "Transaction Amount after Deduction is " + AvailablCash.trim());
        driver.element().click(confirmBTN);
        ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
        return this;
    }

    @Step("Enter OTP")
    public UCM_TransactionPage EnterOTP(String OTP) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        if (!OTP.equalsIgnoreCase("None")) {

            Actions actions = new Actions(driver.getDriver());

            if (OTP.equalsIgnoreCase("Actual")) {
//				Thread.sleep(10000);
                //System.out.println(OtpReader.otpReader("UCM"));
                actions.sendKeys(OtpReader.otpReader(driver, "UCM")).perform();
            } else if (OTP.equalsIgnoreCase("CVV")) {
                Thread.sleep(5000);
                actions.sendKeys("123").perform();
                ReportManager.LogResult("micPass", "Enter CVV", "CVV Entered Successfully");
                if (BaseTest.device.equalsIgnoreCase("Android")) {
                    driver.element().type(OTPCard, "123123");
                    ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
                    driver.element().click(OTPSubmit);
                    ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
                } else {
                    driver.element().typeAppend(OTPIOS, "123123");
                    ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
                    driver.element().click(OTPSubmitIOS);
                    ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
                }

                Thread.sleep(10000);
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
                Thread.sleep(3000);
                actions.sendKeys(OTP).perform();
            }
        }
        return this;
    }

    @Step("Validate Transaction")
    public UCM_TransactionPage ValidateTransaction(String TransactionType) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        Boolean elementstus;
        closeSurvey();
        //closeSurvey();
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            clickOk();
            elementstus = driver.element().isElementDisplayed(successMessage);
        } else {
            Thread.sleep(10000);
            //System.out.println("InsideTapPixel");
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(200, 850)).perform();
            clickNotNow();
            if (TransactionType.equalsIgnoreCase("InternalTransfer") || TransactionType.equalsIgnoreCase("AddCash")) {
                Thread.sleep(3000);
                if (!VerifyElementStatus(transferCashBTN)) {
                    driver.element().click(backBTN);
                }

            }

            elementstus = driver.element().isElementDisplayed(successMessageIOS);

        }
        if (elementstus == true) {
            ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                clickOk();
                if (TransactionType.equalsIgnoreCase("WithDraw")
                        || TransactionType.equalsIgnoreCase("AddCash-SuperAppDashboard")) {
                    driver.element().click(doneBTN);
                    BaseTest.executionStatus = "Success";
                } else if (TransactionType.equalsIgnoreCase("InternalTransfer")
                        || TransactionType.equalsIgnoreCase("AddCash")) {
                    driver.element().click(gotoDashboard);
                    BaseTest.executionStatus = "Success";
                }
            } else {
                BaseTest.executionStatus = "Success";
            }

        } else {
            ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not",
                    "Error on WithDraw Amount");
        }
        return this;
    }

    @Step("Validate Error")
    public UCM_TransactionPage ValidateError(String TransactionType, String ErroMessage) throws InterruptedException, Exception {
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

    public UCM_TransactionPage select_USD(String Destination) throws InterruptedException {

        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(501, 1286)).perform();
        driver.element().click(By.id("com.alrajhicapital:id/transfer_option_1"));
        driver.element().click(transferCashBTN);
        return this;
    }

    @Step("Click On Withdraw/Transfer Button")
    public UCM_TransactionPage clickOnWithdraw_InternalTransfer() {
        try {
            driver.element().click(withdraw_InternalTransfer);
            Report.ReportManager.LogResult("micPass", "Click On Withdraw/Internal Transfer", "Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On Withdraw/Internal Transfer", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Add Cash Source Button")
    public UCM_TransactionPage clickOnAddCashSourceAndSelectSRCAccount(String TransactionType, String Source, String IBCurrency) {

        driver.element().click(addCashSource);
        Report.ReportManager.LogResult("micPass", "Click On addCashSource", "Clicked Successfull");
        try {
            switch (Source) {
                case "ARC": {
                    driver.element().click(selectSRCARC);
                    driver.element().click(selectSRCARCAccount(0));
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                    break;
                }
                case "LB": {
                    driver.element().click(selectSRCLB);
                    driver.element().click(selectSRCLBAccount(0));
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Saudi market is Selected as " + TransactionType + " Source");
                    break;
                }
                case "AM": {
                    driver.element().click(selectSRCAM);
                    driver.element().click(selectSRCAMAccount(0));
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Investment Fund is Selected as " + TransactionType + " Source");
                    break;
                }
                case "ARB": {
                    driver.element().click(selectSRCARB);
                    driver.element().click(selectSRCARBAccount(0));
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Investment Fund is Selected as " + TransactionType + " Source");
                    break;
                }
                case "Card": {
                    driver.element().click(selectSRCARB);
                    driver.element().click(selectSRCARBAccount(0));
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Investment Fund is Selected as " + TransactionType + " Source");
                    break;
                }
                case "IB": {
                    //driver.element().touch().swipeElementIntoView("International Portfolios");
                    Thread.sleep(2000);
                    driver.element().click(selectSRCIB);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "International Portfolios is Selected as " + TransactionType + " Source");
                    if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                            || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                        utils.MoveToByCoordinates(driver, 501, 1860, 508, 960);
                        driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                        driver.touch().swipeElementIntoView(IBCurrency);
                        Thread.sleep(5000);
                        String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                        System.out.println(Locatertext);
                        driver.element().touch().swipeElementIntoView(Locatertext);
                        driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));

                    }
					/*else if(IBCurrency.equalsIgnoreCase("EUR")){
						utils.MoveToByCoordinates(driver,501, 1833,508, 1790);

					}*/
                    else if (IBCurrency.equalsIgnoreCase("QAR")) {
                        //utils.MoveToByCoordinates(driver,501, 1833,508, 1750);
                        driver.element().click(By.id("com.alrajhicapital:id/transfer_option_3"));

                    } else if (IBCurrency.equalsIgnoreCase("USD")) {
						/*new TouchAction((PerformsTouchActions) driver.getDriver())
								.tap(PointOption.point(452, 1290)).perform();*/
                        driver.element().click(By.id("com.alrajhicapital:id/transfer_option_1"));
                    }

                    break;
                }
                default:
                    new TouchAction((PerformsTouchActions) driver.getDriver())
                            .tap(PointOption.point(525, 1050)).perform();
                    ReportManager.LogResult("micFail", "Verify the Source to Select",
                            Source + " is Invalid Source to Select");
            }
            clickOnSelectButton();

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On addCashSource", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Add Cash Destination Button")
    public UCM_TransactionPage clickOnAddCashDestinationAndSlectDestAccount(String TransactionType, String Destination, String Descname, String IBCurrency) {
        utils.waitForElementToPresent(driver, addCashDestination, 20);
        driver.element().click(addCashDestination);
        Report.ReportManager.LogResult("micPass", "Click On addCashDestination", "Clicked Successfull");

        try {
           // driver.element().touch().swipeElementIntoView(Destination);

            if (Destination.equalsIgnoreCase("Beneficiaries")) {
                driver.element().click(DescBeneficiaries);
                ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                driver.element().click(selectDesc(Descname));
                ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
            } else if (Destination.equalsIgnoreCase("ARB Accounts")) {
                driver.element().click(DescARBAccounts);
                ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                driver.element().click(selectDesc(Descname));
                ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
            } else if (Destination.equalsIgnoreCase("Saudi Market Portfolios")) {
                driver.element().click(selectSRCLB);

                ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
                // driver.element().click(selectPortfolio);
                utils.waitForElementToPresent(driver,selectSRCLBAccount(0),5);
                driver.element().click(selectSRCLBAccount(0));
                ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
            } else if (Destination.equalsIgnoreCase("Investment Funds Portfolios")) {
                driver.element().touch().swipeElementIntoView(Destination);
                driver.element().click(selectSRCAM);
                ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");
                // driver.element().click(selectPortfolio);
                driver.element().click(selectSRCAMAccount(0));
                ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
            } else if (Destination.equalsIgnoreCase("NonARB")) {
                driver.element().click(DescBeneficiaries);
                Report.ReportManager.LogResult("micPass", "Click on Beneficiaries", "Beneficiaries Link Clicked");
                driver.element().click(selectBenfARB);
            } else if (Destination.equalsIgnoreCase("ARC")) {
                driver.element().click(selectSRCARC);
                Report.ReportManager.LogResult("micPass", "Click on Beneficiaries", "Beneficiaries Link Clicked");
                driver.element().click(selectSRCARCAccount(0));

            } else if (Destination.equalsIgnoreCase("International Portfolios")) {
                driver.element().click(selectSRCIB);
                ReportManager.LogResult("micPass", "Select the Source", "International Portfolios is Selected as " + TransactionType + " TransactionType");
                //JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
                //js.executeScript("arguments[0].scrollIntoView(true);", driver.getDriver().findElement(iBGetCurrencyLocater(IBCurrency)));
                if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                        || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                    utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                } else if (IBCurrency.equalsIgnoreCase("EUR")) {
                    utils.MoveToByCoordinates(driver, 501, 1833, 508, 1790);
                } else if (IBCurrency.equalsIgnoreCase("QAR")) {
                    utils.MoveToByCoordinates(driver, 501, 1833, 508, 1750);
                }

                //driver.element().touch().swipeElementIntoView(curr,SwipeDirection.UP);
                //xyCoordinates();
                //driver.element().performTouchAction().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.UP);
                driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                driver.touch().swipeElementIntoView(IBCurrency);
                Thread.sleep(5000);
                String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                System.out.println(Locatertext);
                driver.element().touch().swipeElementIntoView(Locatertext);
                driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
                ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
            } else if (Destination.equalsIgnoreCase("Al Rajhi Capital Account")) {
                driver.element().click(selectSRCARC);
                ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");

            }
            clickOnSelectButton();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On addCashDestination", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Select Button")
    public UCM_TransactionPage clickOnSelectButton() {
        try {
            driver.element().click(selectBtn);
            Report.ReportManager.LogResult("micPass", "Click On selectBtn", "Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On selectBtn", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On AddCashSource Button")
    public UCM_TransactionPage clickOnAddCashtSourceButton() {
        try {
            driver.element().click(addCashSource);
            Report.ReportManager.LogResult("micPass", "Click On addCashSource", "Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On addCashSource", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On addCashButton Button")
    public UCM_TransactionPage clickOnAddCashtButton_TradersMode() {
        try {
            driver.element().click(addCashButton);
            Report.ReportManager.LogResult("micPass", "Click On addCashButton", "Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click On addCashButton", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Source Card")
    public UCM_TransactionPage clickOnSRCCardAndSelectCard(String CardType) {
        try {
            driver.element().click(selectSRCCARD);
            Report.ReportManager.LogResult("micPass", "Click on Soruce is Card", "Clicked Successfull");
            if (CardType.equalsIgnoreCase("Master")) {

                driver.element().click(selectMasterCard);
                Report.ReportManager.LogResult("micPass", "Select Soruce Card is" + CardType, CardType + "Clicked Successfull");
            } else if (CardType.equalsIgnoreCase("MADA")) {

                driver.element().click(selectMasterCard);
                Report.ReportManager.LogResult("micPass", "Select Soruce Card is" + CardType, CardType + "Clicked Successfull");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Enter CVV and OTP")
    public UCM_TransactionPage enterCVVAndOTP() {
        try {
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys("123").perform();
            ReportManager.LogResult("micPass", "Enter CVV", "CVV Entered Successfully");
            driver.element().type(OTP, "123123");
              ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
            driver.element().click(OTPSubmit);
            ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
            //driver.element().click(OKBTN);
            Thread.sleep(20000);
            //System.out.println(driver.getDriver().findElement(successMessage).isDisplayed());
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
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return this;
    }
}
