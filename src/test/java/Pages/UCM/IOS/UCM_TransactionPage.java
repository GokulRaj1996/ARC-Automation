package Pages.UCM.IOS;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;

import javax.mail.MessagingException;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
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
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;

public class UCM_TransactionPage {
	public static SHAFT.GUI.WebDriver driver;
	
	public UCM_TransactionPage(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	ReportManager ReportManager = new ReportManager(driver);
	public static final By discoverMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By myPortfolioAM=By.id("com.alrajhicapital:id/if_my_portfolios");
	public static final By myPortfolioLB=By.id("com.alrajhicapital:id/sm_my_portfolios");
	public static final By myPortfolioIB=By.id("com.alrajhicapital:id/ib_my_portfolios");
	public static final By withDrawBTN=By.id("com.alrajhicapital:id/button_1");
	public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
	public static final By IntTransfer=By.id("com.alrajhicapital:id/button_2");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By withDrawBTNPFD=By.id("com.alrajhicapital:id/withdraw_button");
	public static final By withDrawBTNPFDIF=By.id("com.alrajhicapital:id/withdraw");
	public static final By AddCashBTNPFD=By.id("com.alrajhicapital:id/add_cash_button");
	public static final By AddCashBTNPFDAM=By.id("com.alrajhicapital:id/add_cash");
	public static final By IntTransferPFD=By.id("com.alrajhicapital:id/transfer_button");
	public static final By OTPSubmit=By.xpath("//android.widget.Button[@text=\"submit\"]");	
	public static final By selectSRCARC=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
	public static final By selectSRCLB=By.id("com.alrajhicapital:id/source_card_saudi_market");
	public static final By selectSRCAM=By.id("com.alrajhicapital:id/source_card_investment_fund");
	public static final By selectSRCIB=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectPortfolio=By.id("com.alrajhicapital:id/transfer_option_0");
	public static final By DescBeneficiaries=By.id("com.alrajhicapital:id/source_card_beneficiary_account");
	public static final By DescCards=By.id("com.alrajhicapital:id/source_card_credit_cards");
	public static final By DescARBAccounts=By.id("com.alrajhicapital:id/source_card_arb_account");	
	public static final By amountInputField=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By withDrawCashBTN=By.id("com.alrajhicapital:id/withdraw_cash_ucm");
	public static final By transferCashBTN=By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By scrollH=By.xpath("(//android.widget.HorizontalScrollView)[1]");
    public static final By scrollV=By.xpath("(//android.widget.ScrollView)[1]");
    public static final By OTPCard=By.xpath("//android.widget.EditText");
	public static final By OTPIOS=By.xpath("//XCUIElementTypeSecureTextField[@name=\"otp\"]");
	public static final By OTPSubmitIOS=By.xpath("//XCUIElementTypeButton[@name=\"submit\"]");
	public static final By selectBenfARB=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'succes')]");
	public static final By successMessageIOS=By.name("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By surveyCloseBtn=By.id("com.alrajhicapital:id/close_survey_button");
	public static final By scroller=By.xpath("(//android.widget.ScrollView)[1]"); 
	public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
	public static final By hideKeyBoard=By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Enter your Amount\"]");	
	private By selectMarket(String market) {
		return By.id("com.alrajhicapital:id/"+market+"_pill");
	}
	private By selectPortfolio(String portfolio) {
		return By.id("com.alrajhicapital:id/home_"+portfolio+"_portfolio_card_0");
	}
	private By selectDesc(String Descname) {
		if (BaseTest.device.equalsIgnoreCase("Android")){
		return By.xpath("//android.widget.TextView[@text='" + Descname + "']");
		}else {
		return By.id("com.alrajhicapital:id/transfer_option_"+Descname);
		}
	}
	private By successMessage(String CardType) {
        return By.xpath("//android.widget.TextView[contains(@text,'"+CardType+"')]");
    }
	private By iBGetCurrencyLocater(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'"+IBCurrency+"')])[1]");
    }
	private By iBGetCurrencyLocatertoClick(String IBCurrency) {
		if (BaseTest.device.equalsIgnoreCase("Android")){
        return By.xpath("//android.widget.TextView[contains(@text,'"+IBCurrency+"')]");
		}else {
			if (IBCurrency=="sar") {
				return By.xpath("(//XCUIElementTypeStaticText[@label='"+IBCurrency+"'])[1]");
			}else {
				return By.xpath("(//XCUIElementTypeStaticText[@label='"+IBCurrency+"'])[1]");
			}
	        
		}
    }
	public static void clickOk() throws Exception {
		final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
		//System.out.println("insideClickok_UCMTRANS");
	        Boolean elementStatus=null;
	        try {
	            Thread.sleep(5000);
	            elementStatus=driver.getDriver().findElement(okBTN).isDisplayed();
	            
	        } catch (Exception e) {
	            // TODO: handle exception
	            elementStatus=false;
	        }
	       // System.out.println("OK Status-"+elementStatus);
	        if (elementStatus) {
	            driver.element().click(okBTN);
	        }
	    }
	public static void closeSurvey() throws Exception {
		final By surveyCloseBtn=By.id("com.alrajhicapital:id/close_survey_button");		
			try {
				WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20));
				wait.until(ExpectedConditions.visibilityOfElementLocated(surveyCloseBtn));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Boolean elementStatus=null;
	        try {
	            Thread.sleep(3000);
	            elementStatus=driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
	          //  elementStatus=driver.element().isElementDisplayed(surveyCloseBtn);
	        } catch (Exception e) {
	            // TODO: handle exception
	            elementStatus=false;
	        }
	        if (elementStatus) {
	            driver.element().click(surveyCloseBtn);
	            Thread.sleep(5000);
	            driver.element().click(surveyCloseBtn);
	        }
	    }
	public static void clickNotNow() throws Exception {
		final By NotNow=AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
		//System.out.println("insideClickok_UCMTRANS");
	        Boolean elementStatus=null;
	        try {
	            Thread.sleep(5000);
	            elementStatus=driver.getDriver().findElement(NotNow).isDisplayed();
	            
	        } catch (Exception e) {
	            // TODO: handle exception
	            elementStatus=false;
	        }
	       // System.out.println("OK Status-"+elementStatus);
	        if (elementStatus) {
	            driver.element().click(NotNow);
	        }
	    }
	public static boolean VerifyElementStatus(By Locater) throws Exception {		
	        Boolean elementStatus=null;
	        try {
	            Thread.sleep(5000);
	            elementStatus=driver.getDriver().findElement(Locater).isDisplayed();
	            
	        } catch (Exception e) {
	            // TODO: handle exception
	            elementStatus=false;
	        }	       
			return elementStatus;
	    }
	@Step("Click on WithDraw Button")
	    public UCM_TransactionPage clickOnWithDrawButton() throws InterruptedException {
		ReportManager ReportManager = new ReportManager(driver);
		if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().click(withDrawBTN);
			ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
		}else {
			Thread.sleep(5000);
    		new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(209, 371)).perform();			
			ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked");
		}
	        return this;
	    }
	@Step("Click on AddCash Button")
	    public UCM_TransactionPage clickOnAddCashButton() throws InterruptedException {
		ReportManager ReportManager = new ReportManager(driver);	
		if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().click(AddCashBTN);
		}else {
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
		if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().click(IntTransfer);
			ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
					"Internal Transfer Button Clicked");
		}else {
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
		.tap(PointOption.point(243, 570)).perform();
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
		.tap(PointOption.point(309, 419)).perform();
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
		public UCM_TransactionPage selectTheSourceInternationalPortfolios(String Destination,String TransactionType, String IBCurrency) throws InterruptedException {
		ReportManager ReportManager = new ReportManager(driver);
		if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().touch().swipeElementIntoView(Destination);
		}
		driver.element().click(selectSRCIB);
		ReportManager.LogResult("micPass","Select the Source","International Portfolios is Selected as "+TransactionType+" TransactionType");
		//driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
		driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
		Thread.sleep(5000);
		String Locatertext=driver.element().getText(iBGetCurrencyLocater(IBCurrency));
		System.out.println(Locatertext);
		driver.element().touch().swipeElementIntoView(Locatertext);
		driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
		ReportManager.LogResult("micPass","Select the Portfolio",Locatertext+" Postfolio Selected Successfully");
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
		driver.element().touch().swipeElementIntoView(scrollH, selectMarket("sm"), SwipeDirection.LEFT);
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
		int RN=rand.nextInt(99)+100; 
		//int RN=rand.nextInt(9); 
		Thread.sleep(5000);
		driver.element().typeAppend(amountInputField, Integer.toString(RN));
		if (BaseTest.device.equalsIgnoreCase("IOS")){
		driver.element().click(hideKeyBoard);	
		}
		ReportManager.LogResult("micPass","Enter the "+TransactionType+" Amount",TransactionType+" Amount entered as "+Integer.toString(RN)+" SAR");	
		return this;
	}
	@Step("Enter the Transaction Amount")
	public UCM_TransactionPage EnterTransactionAmountError(String TransactionType) throws InterruptedException {
		ReportManager ReportManager = new ReportManager(driver);		
		driver.element().typeAppend(amountInputField, "500000000");			
		ReportManager.LogResult("micPass","Enter the "+TransactionType+" Amount",TransactionType+" Amount entered as 500000000 SAR");	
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
		public UCM_TransactionPage selectTheDestinationBeneficiaries(String Destination,String TransactionType,String Descname,String Index) throws InterruptedException {
		ReportManager ReportManager = new ReportManager(driver);
		if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().touch().swipeElementIntoView(Destination);
		}
		driver.element().click(DescBeneficiaries);
		ReportManager.LogResult("micPass","Click on "+Destination,Destination+" Link Clicked");
		if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().click(selectDesc(Descname));
		}else {
			driver.element().click(selectDesc(Index));
		}
		ReportManager.LogResult("micPass","Select Destintion as "+Descname,Descname+" Selected as Destination");
        return this;
    	}
	@Step("Select the Destination Cards")
	public UCM_TransactionPage selectTheDestinationCards(String Destination,String TransactionType,String Descname,String Index) throws InterruptedException {
	ReportManager ReportManager = new ReportManager(driver);
	if (BaseTest.device.equalsIgnoreCase("Android")) {
		driver.element().touch().swipeElementIntoView(Destination);
	}
	driver.element().click(DescCards);
	ReportManager.LogResult("micPass","Click on "+Destination,Destination+" Link Clicked");
	if (BaseTest.device.equalsIgnoreCase("Android")){
		driver.element().click(selectDesc(Descname));
		}else {
			driver.element().click(selectDesc(Index));
		}
	ReportManager.LogResult("micPass","Select Destintion as "+Descname,Descname+" Selected as Destination");
    return this;
	}
	@Step("Select the Destination ARB Accounts")
		public UCM_TransactionPage selectTheDestinationARBAccounts(String Destination,String TransactionType,String Descname,String Index) throws InterruptedException {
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
	public UCM_TransactionPage selectTheScorceARBAccounts(String Destination,String TransactionType,String Descname,String Index) throws InterruptedException {
	ReportManager ReportManager = new ReportManager(driver);
	if (BaseTest.device.equalsIgnoreCase("Android")) {
		driver.element().touch().swipeElementIntoView(Destination);
	}
	driver.element().click(DescARBAccounts);
	ReportManager.LogResult("micPass","Click on "+Destination,Destination+" Link Clicked");
	if (BaseTest.device.equalsIgnoreCase("Android")) {
		driver.element().click(selectDesc(Descname));
	} else {
		driver.element().click(selectDesc(Index));
	}
	ReportManager.LogResult("micPass","Select Scorce as "+Descname,Descname+" Selected as Scorce");
    return this;
}
	@Step("Select the Destination Saudi Market Portfolios")
		public UCM_TransactionPage selectTheDestinationSaudiMarketPortfolios(String Destination,String TransactionType) throws InterruptedException {
			ReportManager ReportManager = new ReportManager(driver);
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().touch().swipeElementIntoView(Destination);
			}
			driver.element().click(selectSRCLB);
			ReportManager.LogResult("micPass","Select the Destintion","Saudi market is Selected as "+ TransactionType +" TransactionType");
			driver.element().click(selectPortfolio);
			ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
	    return this;
		}
    @Step("Select the Destination Investment Funds Portfolios")
		public UCM_TransactionPage selectTheDestinationInvestmentFundsPortfolios(String Destination,String TransactionType) throws InterruptedException {
	    	ReportManager ReportManager = new ReportManager(driver);	
	    	if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().touch().swipeElementIntoView(Destination);
			}
	    	driver.element().click(selectSRCAM);
			ReportManager.LogResult("micPass","Select the Source","Investment Fund is Selected as "+TransactionType+" TransactionType");
			driver.element().click(selectPortfolio);
			ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
	    return this;
	    }
    @Step("Select the Destination International Portfolios")
		public UCM_TransactionPage selectTheDestinationInternationalPortfolios(String Destination,String TransactionType, String IBCurrency) throws InterruptedException {
    	ReportManager ReportManager = new ReportManager(driver);    	
		if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().touch().swipeElementIntoView(Destination);
	    	driver.element().click(selectSRCIB);
			ReportManager.LogResult("micPass","Select the Destination","International Portfolios is Selected as "+TransactionType+" TransactionType");
			//driver.element().touch().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.DOWN);
			driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
			Thread.sleep(5000);
			String Locatertext=driver.element().getText(iBGetCurrencyLocater(IBCurrency));
			System.out.println(Locatertext);
			driver.element().touch().swipeElementIntoView(Locatertext);
			driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
			ReportManager.LogResult("micPass","Select the Portfolio",Locatertext+" Postfolio Selected Successfully");
		}else {
			driver.element().click(selectSRCIB);
			ReportManager.LogResult("micPass","Select the Destination","International Portfolios is Selected as "+TransactionType+" TransactionType");
			driver.element().click(iBGetCurrencyLocatertoClick(IBCurrency));
			ReportManager.LogResult("micPass","Select the Portfolio",IBCurrency.toUpperCase()+" Postfolio Selected Successfully");
		}
	    return this;
	    }
    @Step("Click on WithDrawCash Button")
    public UCM_TransactionPage clickOnWithDrawCashButton() throws InterruptedException {
    	ReportManager ReportManager = new ReportManager(driver);
    	driver.element().click(withDrawCashBTN);
		ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked Successfully");				
		return this;
    } 
    
    @Step("Click on TransferCash Button")
    public UCM_TransactionPage clickOnTransferCashButton() throws InterruptedException {
    	ReportManager ReportManager = new ReportManager(driver);
    	driver.element().click(transferCashBTN);
		ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");				
		return this;
    } 
    @Step("Click on Confirm Button")
    public UCM_TransactionPage clickOnConfirmButton() throws InterruptedException {
    	ReportManager ReportManager = new ReportManager(driver);
    	driver.element().click(confirmBTN);
		ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");			
		return this;
    } 
    @Step("Enter OTP")
	    public UCM_TransactionPage EnterOTP(String OTP) throws InterruptedException, Exception {
    	ReportManager ReportManager = new ReportManager(driver);
	    	if (!OTP.equalsIgnoreCase("None")) {
						
				Actions actions = new Actions(driver.getDriver());
				
				if (OTP.equalsIgnoreCase("Actual")) {
					Thread.sleep(10000);
					actions.sendKeys(OtpReader.otpReader()).perform();
				}else if (OTP.equalsIgnoreCase("CVV")) {
					Thread.sleep(5000);
				    actions.sendKeys("123").perform();
				    ReportManager.LogResult("micPass","Enter CVV","CVV Entered Successfully");
				    if (BaseTest.device.equalsIgnoreCase("Android")) {
					   driver.element().type(OTPCard, "123123");
						ReportManager.LogResult("micPass","Enter the Transaction OTP","Transaction OTP Entered Successfully");
						driver.element().click(OTPSubmit);
						ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
				   }else {
					   driver.element().typeAppend(OTPIOS, "123123");
						ReportManager.LogResult("micPass","Enter the Transaction OTP","Transaction OTP Entered Successfully");
						driver.element().click(OTPSubmitIOS);
						ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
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
				}
				else {
					Thread.sleep(5000);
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
    		elementstus=driver.element().isElementDisplayed(successMessage);
		}else {
			Thread.sleep(10000);
			//System.out.println("InsideTapPixel");
			new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(200, 850)).perform();
			 clickNotNow();
			 if (TransactionType.equalsIgnoreCase("InternalTransfer")|| TransactionType.equalsIgnoreCase("AddCash")){
				 Thread.sleep(3000);
				 if (!VerifyElementStatus(transferCashBTN)) {
					 driver.element().click(backBTN);
				}
				 
			 }
					 
			elementstus=driver.element().isElementDisplayed(successMessageIOS);
			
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
				
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not",
						"Error on WithDraw Amount");
		}
		return this;
    }
    
    @Step("Validate Error")
    public UCM_TransactionPage ValidateError(String TransactionType,String ErroMessage) throws InterruptedException, Exception {
    	ReportManager ReportManager = new ReportManager(driver);
    	Boolean elementstus;   	
		elementstus=driver.element().isElementDisplayed(successMessage(ErroMessage));			
		if (elementstus == true) {
			ReportManager.LogResult("micPass", "Check if Error Message is Displayed or Not", "Error Message is Displayed Successfully");				
			driver.element().click(backBTN);
			BaseTest.executionStatus="Success";
		}else {
			ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			driver.element().click(backBTN);
		}
		return this;
    }
}
