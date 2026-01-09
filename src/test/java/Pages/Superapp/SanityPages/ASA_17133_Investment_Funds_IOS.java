package Pages.Superapp.SanityPages;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;                            
import Tests.BaseTest;

public class ASA_17133_Investment_Funds_IOS {
	
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public  ASA_17133_Investment_Funds_IOS(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	
	public static final By order= AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_3");
	public static final By skip=AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
	public static final By investment_fund=AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
	public static final By investment_fund_order=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[12]");
	public static final By fund_name=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[2]");
	public static final By fund_category=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[3]");
	public static final By Nav_sar=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[4]");
	public static final By gain_loss=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[5]");
	public static final By order_number=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[8]");
	public static final By order_creation_time=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[10]");
	public static final By portfolio_text=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[12]");
	public static final By buy_sell=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[14]");
	public static final By cancel_order= AppiumBy.accessibilityId("com.alrajhicapital:id/investment_order_delete_order_details");
	
	
	
	public void investment_funds_view_order()
	{
		try
		{
			 ReportManager=new ReportManager(driver);
			driver.element().click(order);
			ReportManager.LogResult("micPass","Order","Order is clicked");
			driver.element().click(skip);
			driver.element().click(investment_fund);
			ReportManager.LogResult("micPass","Investment Fund","Investment Fund is clicked");
			driver.element().click(investment_fund_order);
			ReportManager.LogResult("micPass","investment fund order","investment fund order is clicked");
			driver.element().isElementDisplayed(fund_name);
			ReportManager.LogResult("micPass","investment fund name","investment fund name is displayed");
			driver.element().isElementDisplayed(fund_category);
			ReportManager.LogResult("micPass","investment fund category","investment fund category is displayed");
			driver.element().isElementDisplayed(Nav_sar);
			ReportManager.LogResult("micPass","SAR Fund","SAR fund is displayed");
			driver.element().isElementDisplayed(gain_loss);
			ReportManager.LogResult("micPass","Gain/ Loss percentage","Gain Loss percentage is displayed");
			driver.element().isElementDisplayed(order_number);
			ReportManager.LogResult("micPass","Order number","Order number is displayed");
			driver.element().isElementDisplayed(order_creation_time);
			ReportManager.LogResult("micPass","Order Creation Time","Order creation time is displayed");
			driver.element().isElementDisplayed(portfolio_text);
			ReportManager.LogResult("micPass","Portfolio name","Portfolio name is displayed");
			driver.element().isElementDisplayed(buy_sell);
			ReportManager.LogResult("micPass","Buy/Sell","Buy/Sell is displayed");
			driver.element().isElementDisplayed(cancel_order);
			ReportManager.LogResult("micPass","Cancel Order","Cancel Order is displayed");	
			BaseTest.executionStatus="Success";
			

		}
		
		catch (Exception e)
		{
			ReportManager.LogResult("micFail", "Cancel Order", "Error in Cancel Order\n" +e.getMessage());
			e.printStackTrace();
		}
		
		
	}}
	
	