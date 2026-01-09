package Pages.Regression.UCM.Android;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;
import java.util.prefs.BackingStoreException;

import Helper.utils;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class UCM_Transaction_MasterPage {
	public static SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_Transaction_MasterPage(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By withDrawBTN=By.id("com.alrajhicapital:id/button_1");
	public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
	public static final By IntTransfer=By.id("com.alrajhicapital:id/button_2");
	
	public static final By withDrawBTNPFD=By.id("com.alrajhicapital:id/withdraw_button");
	public static final By AddCashBTNPFD=By.id("com.alrajhicapital:id/add_cash_button");
	public static final By IntTransferPFD=By.id("com.alrajhicapital:id/transfer_button");
		
	public static final By selectSRCARC=By.id("com.alrajhicapital:id/source_card_arc_account");
	public static final By selectSRCLB=By.id("com.alrajhicapital:id/source_card_saudi_market");
	public static final By selectSRCAM=By.id("com.alrajhicapital:id/source_card_investment_fund");
	public static final By selectSRCIB=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectPortfolio=By.id("com.alrajhicapital:id/transfer_option_0");
	public static final By DescBeneficiaries=By.id("com.alrajhicapital:id/source_card_beneficiary_account");
	public static final By DescARBAccounts=By.id("com.alrajhicapital:id/source_card_arb_account");	
	public static final By amountInputField=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By withDrawCashBTN=By.id("com.alrajhicapital:id/withdraw_cash_ucm");
	public static final By transferCashBTN=By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By scrollH=By.xpath("(//android.widget.HorizontalScrollView)[1]");
    public static final By scrollV=By.xpath("(//android.widget.ScrollView)[1]");
    
	public static final By selectBenfARB=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.id("com.alrajhicapital:id/title_text");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By scroller=By.xpath("//android.widget.ScrollView");
	public static final By currency=By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='");
	//public static final By curr=By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='"+IBCurrency+"']");
	
	private By selectMarket(String market) {
		return By.id("com.alrajhicapital:id/"+market+"_pill");
	}
	
	private By selectPortfolio(String portfolio) {
		return By.id("com.alrajhicapital:id/home_"+portfolio+"_portfolio_card_0");
	}
	
	private By selectDesc(String Descname) {
		return By.xpath("//android.widget.TextView[@text='" + Descname + "']");
	}
	private By successMessage(String CardType) {
        return By.xpath("//android.widget.TextView[@text='Your "+CardType+" Card has been added successfully']");
    }
	private By iBGetCurrencyLocater(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'"+IBCurrency+"')])[1]");
		//return By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/transfer_option_"+IBCurrency+"']");

	}
	private By iBGetCurrencyLocatertoClick(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'"+IBCurrency+"')])[1]");
		//return By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='"+IBCurrency+"']");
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
	        }
	    }
	public void UCM_Tranactions(String SourceScreen,String TransactionType,String Source,String Destination,String Descname,String OTP,String IBCurrency) {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;  
    		Thread.sleep(5000);
    		
			if (SourceScreen.equalsIgnoreCase("SuperAppDashboard")) {

				switch (TransactionType) {
				case "WithDraw": {
					driver.element().click(withDrawBTN);
					ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
					break;
				}
				case "AddCash": {
					driver.element().click(AddCashBTN);
					ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
					break;
				}
				case "InternalTransfer": {
					driver.element().click(IntTransfer);
					ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
							"Internal Transfer Button Clicked");
					break;
				}
				default:
					ReportManager.LogResult("micFail", "Verify the UCM Transaction",
							TransactionType + " is Invalid Transaction");
				}

				switch (Source) {
				case "ARC": {
					driver.element().click(selectSRCARC);
					ReportManager.LogResult("micPass", "Select the Source",
							"Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
					break;
				}
				case "LB": {
					driver.element().click(selectSRCLB);
					ReportManager.LogResult("micPass", "Select the Source",
							"Saudi market is Selected as " + TransactionType + " Source");
					break;
				}
				case "AM": {
					driver.element().click(selectSRCAM);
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
					if(IBCurrency.equalsIgnoreCase("KWD")||IBCurrency.equalsIgnoreCase("BHD")
							||IBCurrency.equalsIgnoreCase("GBP")||IBCurrency.equalsIgnoreCase("EUR")){
						utils.MoveToByCoordinates(driver,501, 1860,508, 960);
						driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
						driver.touch().swipeElementIntoView(IBCurrency);
						Thread.sleep(5000);
						String Locatertext=driver.element().getText(iBGetCurrencyLocater(IBCurrency));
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

					}
					else if (IBCurrency.equalsIgnoreCase("USD")) {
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
//||Source.equalsIgnoreCase("IB")
				if (Source.equalsIgnoreCase("LB") || Source.equalsIgnoreCase("AM")) {
					driver.element().click(selectPortfolio);
					ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
				}
			}else if (SourceScreen.equalsIgnoreCase("PortFolioDashboard")) {
				//driver.element().touch().swipeElementIntoView(scrollH, selectMarket("all"), SwipeDirection.LEFT);
				driver.element().click(selectMarket("all"));
				switch (Source) {
				case "ARC": {
					driver.element().click(selectSRCARC);
					ReportManager.LogResult("micPass", "Select the Source",
							"Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
					break;
				}
				case "LB": {
					//driver.element().touch().swipeElementIntoView(scrollH, selectMarket("sm"), SwipeDirection.LEFT);
					driver.element().click(selectMarket("sm"));
					ReportManager.LogResult("micPass", "Select the Source",
							"Saudi market is Selected as " + TransactionType + " Source");
					driver.element().click(selectPortfolio("sm"));
					ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
					break;
				}
				case "AM": {
					//driver.element().touch().swipeElementIntoView(scrollH, selectMarket("if"), SwipeDirection.LEFT);
					driver.element().click(selectMarket("if"));
					ReportManager.LogResult("micPass", "Select the Source",
							"Investment Fund is Selected as " + TransactionType + " Source");
					driver.element().click(selectPortfolio("if"));
					ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
					break;
				}
				case "IB": {
					//driver.element().touch().swipeElementIntoView(scrollH, selectMarket("ib"), SwipeDirection.LEFT);
					driver.element().click(selectMarket("if"));
					driver.element().click(selectMarket("ib"));
					ReportManager.LogResult("micPass", "Select the Source",
							"International Portfolios is Selected as " + TransactionType + " Source");
					driver.element().click(selectPortfolio("ib"));
					ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
					break;
				}
				default:
					ReportManager.LogResult("micFail", "Verify the Source to Select",
							Source + " is Invalid Source to Select");
				}
				switch (TransactionType) {
				case "WithDraw": {
					driver.element().click(withDrawBTNPFD);
					ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
					break;
				}
				case "AddCash": {
					driver.element().click(AddCashBTNPFD);
					ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
					break;
				}
				case "InternalTransfer": {
					driver.element().click(IntTransferPFD);
					ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
							"Internal Transfer Button Clicked");
					break;
				}
				default:
					ReportManager.LogResult("micFail", "Verify the UCM Transaction",
							TransactionType + " is Invalid Transaction");
				}

				
			}
			if (SourceScreen.equalsIgnoreCase("SuperAppDashboard")) {
				driver.element().typeAppend(amountInputField, Integer.toString(RN));			
				ReportManager.LogResult("micPass","Enter the "+TransactionType+" Amount",TransactionType+" Amount entered as "+Integer.toString(RN)+" SAR");	
			}
					
			driver.element().touch().swipeElementIntoView(Destination);
			
			if (Destination.equalsIgnoreCase("Beneficiaries")) {
				driver.element().click(DescBeneficiaries);
				ReportManager.LogResult("micPass","Click on "+Destination,Destination+" Link Clicked");
				driver.element().click(selectDesc(Descname));
				ReportManager.LogResult("micPass","Select Destintion as "+Descname,Descname+" Selected as Destination");
			}else if (Destination.equalsIgnoreCase("ARB Accounts")) {
				driver.element().click(DescARBAccounts);
				ReportManager.LogResult("micPass","Click on "+Destination,Destination+" Link Clicked");
				driver.element().click(selectDesc(Descname));
				ReportManager.LogResult("micPass","Select Destintion as "+Descname,Descname+" Selected as Destination");
			}else if (Destination.equalsIgnoreCase("Saudi Market Portfolios")) {
				driver.element().click(selectSRCLB);
				ReportManager.LogResult("micPass","Select the Destintion","Saudi market is Selected as "+ TransactionType +" TransactionType");
				driver.element().click(selectPortfolio);
    			ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			}else if (Destination.equalsIgnoreCase("Investment Funds Portfolios")) {
				driver.element().touch().swipeElementIntoView(Destination);
				driver.element().click(selectSRCAM);
				ReportManager.LogResult("micPass","Select the Source","Investment Fund is Selected as "+TransactionType+" TransactionType");
				driver.element().click(selectPortfolio);
    			ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			}else if (Destination.equalsIgnoreCase("International Portfolios")) {
				driver.element().click(selectSRCIB);
				ReportManager.LogResult("micPass","Select the Source","International Portfolios is Selected as "+TransactionType+" TransactionType");
				//JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
				//js.executeScript("arguments[0].scrollIntoView(true);", driver.getDriver().findElement(iBGetCurrencyLocater(IBCurrency)));
				if(IBCurrency.equalsIgnoreCase("KWD")||IBCurrency.equalsIgnoreCase("BHD")
						||IBCurrency.equalsIgnoreCase("GBP")||IBCurrency.equalsIgnoreCase("EUR")){
					utils.MoveToByCoordinates(driver,501, 1833,508, 1005);
				}
				else if(IBCurrency.equalsIgnoreCase("EUR")){
					utils.MoveToByCoordinates(driver,501, 1833,508, 1790);
				}
				else if (IBCurrency.equalsIgnoreCase("QAR")) {
					utils.MoveToByCoordinates(driver,501, 1833,508, 1750);
				}

				//driver.element().touch().swipeElementIntoView(curr,SwipeDirection.UP);
				//xyCoordinates();
				//driver.element().performTouchAction().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.UP);
				driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
				driver.touch().swipeElementIntoView(IBCurrency);
				Thread.sleep(5000);
				String Locatertext=driver.element().getText(iBGetCurrencyLocater(IBCurrency));
				System.out.println(Locatertext);
				driver.element().touch().swipeElementIntoView(Locatertext);
				driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
    			ReportManager.LogResult("micPass","Select the Portfolio",Locatertext+" Postfolio Selected Successfully");
			}else if (Destination.equalsIgnoreCase("Al Rajhi Capital Account")) {
				driver.element().click(selectSRCARC);
				ReportManager.LogResult("micPass","Select the Source","Investment Fund is Selected as "+TransactionType+" TransactionType");
				
			}		
			if (SourceScreen.equalsIgnoreCase("PortFolioDashboard")) {
				driver.element().typeAppend(amountInputField, Integer.toString(RN));			
				ReportManager.LogResult("micPass","Enter the "+TransactionType+" Amount",TransactionType+" Amount entered as "+Integer.toString(RN)+" SAR");	
			}
			switch (TransactionType) {
			case "WithDraw": {
				driver.element().click(withDrawCashBTN);
				ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked Successfully");				
				break;
			}
			case "AddCash":
			case "InternalTransfer":
			{
				driver.element().click(transferCashBTN);
				ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
				BaseTest.executionStatus="Success";
				break;
			}
			default:
				ReportManager.LogResult("micFail","Verify the UCM Transaction",TransactionType+" is Invalid Transaction");
			}			
			/*driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			BaseTest.executionStatus="Success";
				if (!OTP.equalsIgnoreCase("None")) {
//				Thread.sleep(20000);
				Actions actions = new Actions(driver.getDriver());
				if (OTP.equalsIgnoreCase("Actual")) {
					actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
				}else {
					actions.sendKeys(OTP).perform();
				}
			}		    
		    Boolean elementstus;
		    closeSurvey();
	    	closeSurvey();
		    ReportManager.clickOk();
			BaseTest.executionStatus="Success";
			elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				ReportManager.clickOk();
				if (TransactionType.equalsIgnoreCase("WithDraw")) {
					driver.element().click(doneBTN);
					BaseTest.executionStatus="Success";
				}else if (TransactionType.equalsIgnoreCase("InternalTransfer")) {
					driver.element().click(gotoDashboard);
					BaseTest.executionStatus="Success";
				}
				
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			}*/
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }

	public UCM_Transaction_MasterPage xyCoordinates() throws InterruptedException {
		TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

		int startX1 = 501;
		int startY1 = 1833;
		int endX1 = 508;
		int endY1 = 998;
		touchAction.longPress(PointOption.point(startX1, startY1))
				.moveTo(PointOption.point(endX1, endY1))
				.release()
				.perform();

		return this;
	}
	public UCM_Transaction_MasterPage localTransaction(String Destination) throws InterruptedException {
		driver.element().click(IntTransfer);
		//driver.element().touch().swipeElementIntoView("International Portfolios");
		Thread.sleep(2000);
		driver.element().click(By.id("com.alrajhicapital:id/source_card_international_market"));
		new TouchAction((PerformsTouchActions) driver.getDriver())
				.tap(PointOption.point(501, 1290)).perform();
		driver.element().click(By.id("com.alrajhicapital:id/transfer_option_1"));
		driver.element().typeAppend(amountInputField, "112");
		driver.element().touch().swipeElementIntoView(Destination);
		driver.element().click(selectSRCLB);
		driver.element().click(selectPortfolio);
		driver.element().click(transferCashBTN);
		return this;
	}
	public UCM_Transaction_MasterPage select_USD(String Destination) throws InterruptedException {
		//driver.element().click(IntTransfer);
		//driver.element().touch().swipeElementIntoView("International Portfolios");
		//Thread.sleep(2000);
		//driver.element().click(By.id("com.alrajhicapital:id/source_card_international_market"));
		new TouchAction((PerformsTouchActions) driver.getDriver())
				.tap(PointOption.point(501, 1286)).perform();
		//driver.element().typeAppend(amountInputField, "112");
		//driver.element().touch().swipeElementIntoView(Destination);
		//driver.element().click(selectSRCLB);
		driver.element().click(transferCashBTN);
		return this;
	}
}
