package Pages.Superapp.SanityPages;
import javax.mail.MessagingException;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR
{

	
	SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;

	public ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR(SHAFT.GUI.WebDriver driver)
	{
		this.driver = driver;
	}

	
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By explore_funds=By.id("com.alrajhicapital:id/if_explore_funds");
	public static final By skip=By.id("com.alrajhicapital:id/skip");
	public static final By if_high_risk=By.id("com.alrajhicapital:id/if_funds_product_fund_0");
	public static final By invest=By.id("com.alrajhicapital:id/invest_button");
	public static final By amount_field=By.id("com.alrajhicapital:id/if_invest_amount_input");
	public static final By click_any_where=By.id("//android.widget.TextView[@text=\"TASI\"]");
	public static final By click_any_where_2=By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[29]");
	public static final By place_order=By.id("com.alrajhicapital:id/if_place_order_button");
	public static final By acknowledge=By.id("com.alrajhicapital:id/modal_first_button");
	public static final By check_box=By.id("com.alrajhicapital:id/confirm_test_check_box");
	public static final By scroller=By.xpath("//android.widget.ScrollView[@content-desc=\"com.alrajhicapital:id/if_invest_scroll_view\"]/android.view.ViewGroup");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Your subscription has been successfully received']");			
	public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");
	public static final By confirm=By.id("com.alrajhicapital:id/modal_first_button");
	
			public void validate_invest_funct()
			{
		
			try
			{
				ReportManager=new ReportManager(driver);
				driver.element().click(discover_icon);
				ReportManager.LogResult("micPass", "discover_icon", "discover_icon is clicked");
				ReportManager.clickGotit();

				driver.element().touch().swipeElementIntoView("Investment Funds");
				driver.element().click(explore_funds);
				ReportManager.LogResult("micPass", "Explore Funds", "Explore fund is clicked");
		    			    	ReportManager.clickSkip();

		    	driver.element().click(if_high_risk);
		    	ReportManager.LogResult("micPass", "Investment Fund_Saudi Equity Funds", "Investment Fund_Saudi Equity Funds is clicked");
				driver.element().click(invest);
				ReportManager.LogResult("micPass","invest tab", "invest tab is clicked");
				//driver.element().touch().swipeElementIntoView(scroller, amount_field, SwipeDirection.DOWN);
				driver.element().touch().swipeElementIntoView("Re-invest Your Dividend");

				//driver.element().scrollToElement(amount_field);
				//Thread.sleep(2000);
				utils.waitForElementToPresent(driver,amount_field,5);
				driver.element().typeAppend(amount_field, "11");
				ReportManager.LogResult("micPass","Amount Field", "Amount is Typed");
driver.touch().hideNativeKeyboard();
				//driver.element().click(click_any_where_2);
				
				driver.element().click(place_order);
				ReportManager.LogResult("micPass","Place Order", "Place Order is clicked");
				
				driver.element().click(acknowledge);
				ReportManager.LogResult("micPass","Acknowledge Button", "Acknowledge Button is clicked");
				
				driver.element().click(check_box);
				ReportManager.LogResult("micPass","CheckBox", "CheckBox is clicked");
				
				driver.element().click(confirm);
				ReportManager.LogResult("micPass","Confirm Button", "Confirm Button is clicked");
//				Thread.sleep(30000);
				Actions actions = new Actions(driver.getDriver());

			    actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
			   // Thread.sleep(10000);

				Boolean elementStatus=null;
				try {
					utils.waitForElementToPresent(driver,successMessage,10);
					elementStatus=driver.getDriver().findElement(successMessage).isDisplayed();
				} catch (Exception e) {
					// TODO: handle exception
					elementStatus=false;
				}
				
				if (elementStatus) {
					ReportManager.LogResult("micPass","Check if Order Placed or Not","Order Placed Successfully");				
					ReportManager.navigatetoHome();
					BaseTest.executionStatus="Success";
				}else {
					try {
						if (driver.getDriver().findElement(btnOK).isDisplayed()) {
							driver.element().click(btnOK);
							ReportManager.LogResult("micFail","Check if Order Placed or Not","Error on Order Place");				
							BaseTest.executionStatus="Success";
						}
					} catch (Exception e) {
						// TODO: handle exception
					}
					
				}		

							}
			catch (Exception e) 
			{
				ReportManager.LogResult("micFail", "Investment Fund To validate Invest functionality Subscribe", "errror in  Investment Fund To validate Invest functionality subscribe /n" + e.getMessage());
				e.printStackTrace();
				
			
			}
			
			
			}
			
		    	public ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR enterOtp() throws MessagingException, InterruptedException {
		        Thread.sleep(5000);
		        String otp = otpReader();
		        Thread.sleep(5000);
		        Actions actions = new Actions(driver.getDriver());
		        actions.sendKeys(otp).perform();
		        return this;
			
			
		
}

				private String otpReader() {
					// TODO Auto-generated method stub
					return null;
				}
}

