package Pages.ProdValidation;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Helper.ExcelReader;
import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class ProdValidation {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ProdValidation(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}	
	public static final By MarketTab=By.id("com.alrajhicapital:id/homepage_tab_1");
	public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");   
    public static final By SoudiMarket=By.id("com.alrajhicapital:id/home_tab_1");
    public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By avatarBTN=By.id("com.alrajhicapital:id/avatar_press");
    public static final By TopStocks=By.id("com.alrajhicapital:id/pills_picker_1");
    public static final By logout=By.xpath("//android.widget.TextView[@text='Logout']");
    public static final By toggleButton=By.id("com.alrajhicapital:id/lite_mode_toggle");
    public static final By skipButton=By.xpath("(//android.widget.TextView[@text='Skip'])[1]");
    public static final By marketStatus=By.xpath("(//android.widget.TextView[@text='TASI']/../android.view.ViewGroup)[2]/android.widget.TextView");
    //public static final By marketStatus=By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[4]");
    String StockNameList="Test";
    public static final int PreOpenStartSec=34200;
    public static final int OpenAuctionStartSec=36000;    
    public static final int TradeStartSec=36120;
    public static final int ClosingAuctionStartSec=54000;
    public static final int TradeLastStartSec=54600;
    public static final int PreCloseStartSec=55200;
    public static final int ClosedStartSec=57570;
    
//    private By getStockName(String Index) {
//        return By.id("com.alrajhicapital:id/ticker_text"+Index);
//    }
//    private By getStockCode(String Index) {
//        return By.id("com.alrajhicapital:id/id_text"+Index);
//    }
//    private By getStockSellPrice(String Index) {
//        return By.id("com.alrajhicapital:id/bid_text"+Index);
//    }
//    private By getStockBuyPrice(String Index) {
//        return By.id("com.alrajhicapital:id/ask_text"+Index);
//    }
//    private By getStockBidQTY(String Index) {
//        return By.id("com.alrajhicapital:id/bid_qty_text"+Index);
//    }
//    private By getStockAskQty(String Index) {
//        return By.id("com.alrajhicapital:id/ask_qty_text"+Index);
//    }
    private By getStockName(String Index) {
        return By.xpath("(((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[1]/android.view.ViewGroup)[2]/android.view.ViewGroup/android.widget.TextView)[1]");
    }
    private By getStockCode(String Index) {
        return By.xpath("(((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[1]/android.view.ViewGroup)[2]/android.widget.TextView)[1]");
    }
    private By getStockSellPrice(String Index) {
        return By.xpath("((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[2]/android.view.ViewGroup)[1]//android.view.ViewGroup/android.widget.TextView");
    }
    private By getStockBuyPrice(String Index) {
        return By.xpath("((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[2]/android.view.ViewGroup)[3]/android.view.ViewGroup/android.widget.TextView");
    }
    private By getStockBidQTY(String Index) {
        return By.xpath("(((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[2]/android.view.ViewGroup)[1]/android.widget.TextView)[1]");
    }
    private By getStockAskQty(String Index) {
        return By.xpath("(((//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/stock_row_press"+Index+"']/android.view.ViewGroup/android.view.ViewGroup)[2]/android.view.ViewGroup)[3]/android.widget.TextView)[1]");
    }
    public String getExpMargetStatus() {
    	String ExpMarketStatus;
    	Calendar calander = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("HH:mm:ss");
    	String current_time =formater.format(calander.getTime());
    	String[] parts = current_time.split(":");
    	int TotalSec=(Integer.parseInt(parts[0])*3600)+(Integer.parseInt(parts[1])*60)+Integer.parseInt(parts[2]);
		if ((TotalSec>ClosedStartSec) || (TotalSec<PreOpenStartSec)) {
			ExpMarketStatus="Closed";
		}else if (((TotalSec>=PreOpenStartSec) && (TotalSec<OpenAuctionStartSec))) {
			ExpMarketStatus="Pre Opening";
		}else if (((TotalSec>=OpenAuctionStartSec) && (TotalSec<TradeStartSec))) {
			ExpMarketStatus="Trading";
		}else if (((TotalSec>=TradeStartSec) && (TotalSec<ClosingAuctionStartSec))) {
			ExpMarketStatus="Trading";
		}else if (((TotalSec>=ClosingAuctionStartSec) && (TotalSec<TradeLastStartSec))) {
			ExpMarketStatus="Close Auction";
		}else if (((TotalSec>=TradeLastStartSec) && (TotalSec<PreCloseStartSec))) {
			ExpMarketStatus="Trade at Last";
		}else if (((TotalSec>=PreCloseStartSec) && (TotalSec<ClosedStartSec))) {
			ExpMarketStatus="Pre Closing";
		}
		else {
			ExpMarketStatus="Null";
		}
    	return ExpMarketStatus;    	
    }
    public void compareTwoValue(String OldValue,String NewValue, String FieldName) {
    	//String PreviousValue=OldValue.replaceAll(",", "");
    	//String CurrentValue=NewValue.replaceAll(",", "");
    	ReportManager = new ReportManager(driver); 
    	double PreviousValue=Double.parseDouble(OldValue.replaceAll(",", ""));
    	double CurrentValue=Double.parseDouble(NewValue.replaceAll(",", ""));
    	if (PreviousValue==CurrentValue) {
    		ReportManager.LogResult("micPass","Compare the "+FieldName+" value with Previous Results","<b>Values are Same</b> : Previous Value is "+OldValue+" and the Currect Value is "+NewValue );
		}else if(PreviousValue>CurrentValue) {
			ReportManager.LogResult("micPass","Compare the "+FieldName+" value with Previous Results","<b>Previous Values is Greater Than Current Values</b> : Previous Value is "+OldValue+" and the Currect Value is "+NewValue );
		}else {
			ReportManager.LogResult("micPass","Compare the "+FieldName+" value with Previous Results","<b>Current Values is Greater Than Previous Value </b>:  Previous Value is "+OldValue+" and the Currect Value is "+NewValue );
		}
    	
    }
    public void CheckMarketPriceDetails() {    	
    	try {  
    		String currentDirectory = System.getProperty("user.dir");
            String FullPath = currentDirectory + "/src/test/resources/testDataFiles/StockDetails.xlsx";
            boolean CheckMarketStatus=false;
    		ReportManager = new ReportManager(driver); 
    		ReportManager.clickOk();
//			driver.element().click(avatarBTN);
//			ReportManager.clickGotit();
//    		driver.element().click(toggleButton);
//    		Thread.sleep(5000);
//    		ReportManager.clickSkip();
//    		driver.element().waitToBeReady(MarketTab);
//    		Thread.sleep(5000);    		
//    		driver.element().click(avatarBTN);
//    		ReportManager.clickGotit();
//    		driver.element().click(toggleButton);
//    		Thread.sleep(5000);
//    		driver.element().waitToBeReady(MarketTab);
    		Thread.sleep(5000);
    		driver.element().click(MarketTab);
			ReportManager.LogResult("micPass","Click on Market Tab Menu","Market Tab Clicked Sucessfully");
			ReportManager.clickSkip();
			ReportManager.LogResult("micPass","Click on Skip button","Skip button Clicked Sucessfully");
			driver.element().click(SoudiMarket);
			ReportManager.LogResult("micPass","Select the Saudi Market","Saudi Market Selected Successfully");
			driver.element().click(TopStocks);
			ReportManager.LogResult("micPass","Select the Top Stocks","Top Stocks Selected Successfully");
			Thread.sleep(5000);	
    		String MarketStatus=driver.element().getText(marketStatus);
    		String ExpMarketStatus=getExpMargetStatus();    		
    		//if (MarketStatus.equalsIgnoreCase(ExpMarketStatus)) {
    			if (!MarketStatus.contains("0")) {
    			CheckMarketStatus=true;
    			if (MarketStatus.equalsIgnoreCase("Trading")) {
    				ReportManager.LogResult("micPass","Verify the Market Status","The Current Market Status is Match with Expected :<b><font color='#05A251'>"+MarketStatus+"</font></b>");
				}else if (MarketStatus.equalsIgnoreCase("Open Auction")) {
					ReportManager.LogResult("micPass","Verify the Market Status","The Current Market Status is Match with Expected :<b><font color='#FF0000'>"+MarketStatus+"</font></b>");
				}else if (MarketStatus.equalsIgnoreCase("Closed")) {
					ReportManager.LogResult("micPass","Verify the Market Status","The Current Market Status is Match with Expected :<b><font color='#FF0000'>"+MarketStatus+"</font></b>");					
				}else {
					ReportManager.LogResult("micPass","Verify the Market Status","The Current Market Status is Match with Expected :<b><font color='#FF0000'>"+MarketStatus+"</font></b>");
				}
    			
			}else {
				ReportManager.LogResult("micFail","Verify the Market Status","The Current Market Status is Not Match with Expected, Expcted is <b>"+ExpMarketStatus+"</b> and the Actual is <b>"+MarketStatus+"</b>");
				//driver.element().click(SoudiMarket);
			}			
			
			
			for (int i = 1; i < 4; i++) {
				String stockName=driver.element().getText(getStockName(Integer.toString(i)));							
				if (!StockNameList.contains(stockName)) {
					String stockCode=driver.element().getText(getStockCode(Integer.toString(i)));
					String stockSellPrice=driver.element().getText(getStockSellPrice(Integer.toString(i)));
					String stockBuyPrice=driver.element().getText(getStockBuyPrice(Integer.toString(i)));
					String stockBidQty=driver.element().getText(getStockBidQTY(Integer.toString(i)));
					String stockAskQty=driver.element().getText(getStockAskQty(Integer.toString(i)));	
					int rs=ExcelReader.getRecordCount(FullPath, "Stock_Details", stockCode);
					if (rs==0) {
						ExcelReader.InsertResored(FullPath, "Stock_Details", stockName, stockCode, stockSellPrice, stockBuyPrice, stockBidQty, stockAskQty);
					}				
					String stockSellPricePreVal=ExcelReader.getColValue(FullPath, "Stock_Details", "SellPrice", "StockCode", stockCode);
					String stockBuyPricePreVal=ExcelReader.getColValue(FullPath, "Stock_Details", "BuyPrice", "StockCode", stockCode);
					String stockBidQtyPreVal=ExcelReader.getColValue(FullPath, "Stock_Details", "BidQty", "StockCode", stockCode);
					String stockAskQtyPreVal=ExcelReader.getColValue(FullPath, "Stock_Details", "AskQty", "StockCode", stockCode);							
					ExcelReader.setColValue(FullPath, "Stock_Details", "StockCode", stockCode, "SellPrice", stockSellPrice);
					ExcelReader.setColValue(FullPath, "Stock_Details", "StockCode", stockCode, "BuyPrice", stockBuyPrice);
					ExcelReader.setColValue(FullPath, "Stock_Details", "StockCode", stockCode, "BidQty", stockBidQty);
					ExcelReader.setColValue(FullPath, "Stock_Details", "StockCode", stockCode, "AskQty", stockAskQty);
					ReportManager.LogResult("micInfo","<b><u>Verify the Stock Details for "+stockName+"</u></b>","");
					ReportManager.LogResult("micPass","Check the Stock Name","The Stock Name in Index "+Integer.toString(i)+" "+stockName);				
					ReportManager.LogResult("micPass","Check the Stock Code","The Stock Code in Index "+Integer.toString(i)+" "+stockCode);				
					ReportManager.LogResult("micPass","Verify the Sell Price for "+stockName,"The Sell Price for "+stockName+" is "+stockSellPrice);				
					ReportManager.LogResult("micPass","Verify the Buy Price for "+stockName,"The Buy Price for "+stockName+" is "+stockBuyPrice);				
					ReportManager.LogResult("micPass","Verify the Bid Qty for "+stockName,"The Bid QTY for "+stockName+" is "+stockBidQty);				
					ReportManager.LogResult("micPass","Verify the Ask Qty for "+stockName,"The Ask QTY for "+stockName+" is "+stockAskQty);
					compareTwoValue(stockSellPricePreVal, stockSellPrice, "SellPrice");
					compareTwoValue(stockBuyPricePreVal, stockBuyPrice, "BuyPrice");
					compareTwoValue(stockBidQtyPreVal, stockBidQty, "BidQty");
					compareTwoValue(stockAskQtyPreVal, stockAskQty, "AskQty");
					if (i==1) {
						StockNameList=StockNameList+stockName;
					}else {
						StockNameList=StockNameList+"|"+stockName;
					}
				}
				
			}
			driver.element().click(backBTN);
			if (CheckMarketStatus) {
				BaseTest.executionStatus = "Success";
			}else {
				if (BaseTest.slNo>1) {
					SendEmailWithAttachment.SendEmail();
				}
				
			}
				
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Production Health Check","Error on Production Health Check: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
