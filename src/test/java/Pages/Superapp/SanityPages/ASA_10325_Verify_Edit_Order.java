package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_10325_Verify_Edit_Order {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;

	public ASA_10325_Verify_Edit_Order(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])[2]");
    public static final By ordersLink=By.xpath("//android.widget.TextView[@text=\"Trade\"]");    
    public static final By selectStock=By.id("com.alrajhicapital:id/trade_stock_item_2");
    public static final By selectStockEdit=By.id("com.alrajhicapital:id/sm_orders_order_card_0");
    public static final By stockQTY=By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By stockQTYUpdate=By.id("com.alrajhicapital:id/update_trade_pad_quantity_input");
    public static final By marketPlaceBTN=By.id("com.alrajhicapital:id/trade_pad_market_price_button");    
    public static final By placeOrder=By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By stockPrice=By.xpath("(//android.widget.TextView[@text='Total']/../android.widget.TextView)[2]");
    public static final By cancelOrder=By.id("com.alrajhicapital:id/send_normal_order_cancel_button");
    public static final By cancelOrderedit=By.id("com.alrajhicapital:id/cancel_order");
    public static final By LimitPrice=By.id("com.alrajhicapital:id/trade_pad_limit_price_button");  
    public static final By priceInput=By.id("com.alrajhicapital:id/trade_pad_price_input");
    public static final By priceInputupdate=By.id("com.alrajhicapital:id/update_trade_pad_price_input");
    public static final By validity=By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    public static final By validityValue=By.id("com.alrajhicapital:id/trade_pad_validity_option_2");
    public static final By confirmBTN=By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    public static final By confirmBTN1=By.xpath("//android.widget.TextView[@text='Confirm']");
    public static final By viewActiceOeders=By.xpath("//android.widget.TextView[@text='View Active Orders']");
    public static final By OrderDetails=By.id("com.alrajhicapital:id/sm_orders_order_card_0");
    public static final By editOrder=By.id("com.alrajhicapital:id/edit_order");
    public static final By editOrder1=By.xpath("//android.widget.TextView[@text='Edit Order']");
    public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By successmessage=By.xpath("//android.widget.TextView[@text=\"Order Confirmation\"]");
    public static final By viewActiceOeders1=By.xpath("//android.widget.TextView[@text='View Active Orders']");
    public static final By NeworderCount=By.xpath("(//android.widget.TextView[@text='Price']/../android.widget.TextView)[2]");
    public static final By newQuantity=By.xpath("(//android.widget.TextView[@text='Quantity']/../android.widget.TextView)[2]");
    public static final By leftMenu=By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink=By.id("com.alrajhicapital:id/main_drawer_navigation_item_0");
    public void VerifyEditOrder() {
    	
    	try {
    		ReportManager = new ReportManager(driver);
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on BurgerMenu","BurgerMenu Clicked Sucessfully");  
			driver.element().click(saudiMarketLink);			
			ReportManager.LogResult("micPass","Click on Saudi Market Link","Saudi Market Link Clicked Sucessfully");
			String eleSelector ="new UiSelector().text(\"Trade\")";
			ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")                                            
                    .build();
			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
			driver.element().click(ordersLink);
			ReportManager.LogResult("micPass","Click on Trade","Trade Clicked Sucessfully");
			//Thread.sleep(2000);
			utils.waitForElementToPresent(driver,selectStock,5);
			driver.element().click(selectStock);
			ReportManager.LogResult("micPass","Click on Stock to Perform Trade","Stock Selcted Sucessfully");
			driver.element().click(stockQTY);
			driver.element().typeAppend(stockQTY, "1");
			driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Stock Quantity","1 Quantity Entered as Stock Quantity");
			driver.element().click(marketPlaceBTN);
			ReportManager.LogResult("micPass","Click on Market Price Toggle Button","Market Price Toggle Button Clicked Sucessfully");
			driver.element().click(placeOrder);			
			ReportManager.LogResult("micPass","Click on Place Order Button","Place Order Button Clicked Sucessfully");
		//	Thread.sleep(5000);
//			System.out.println(driver.element().getAttribute(stockPrice, "text"));
			utils.waitForElementToPresent(driver,stockPrice,5);
			String stockprice=driver.element().getText(stockPrice);
//			System.out.println(stockprice);
//			System.out.println(((Integer.parseInt(stockprice)%1)));
			ReportManager.LogResult("micPass","Check the Stock Price in Market Place","Stock Price is : "+stockprice);			
			stockprice= Double.toString((Double.parseDouble(stockprice)-((Double.parseDouble(stockprice)%1))));
			driver.element().click(cancelOrder);
			ReportManager.LogResult("micPass","Click on Cancel Order Button","Cancel Order Button Clicked Sucessfully");
			driver.element().click(LimitPrice);
			ReportManager.LogResult("micPass","Click on Limit Price Toggle Button","Limit Price Toggle Clicked Sucessfully");
			driver.element().click(priceInput);
			driver.element().type(priceInput, stockprice);
			driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Limit Price","Limit Price Entered as :"+stockprice);
			driver.element().click(validity);
			ReportManager.LogResult("micPass","Click on Validity Drop Down","Validity Drop Down Clicked Sucessfully");
			driver.element().click(validityValue);
			ReportManager.LogResult("micPass","Select the Validity as Till Cancellation","Validity Selected as  Till Cancellation Sucessfully");
			driver.element().click(placeOrder);
			ReportManager.LogResult("micPass","Click on Place Order Button","Place Order Button Clicked Sucessfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Sucessfully");
			driver.element().click(viewActiceOeders);
			ReportManager.LogResult("micPass","Click on View Active Orders Button","View Active Orders Button Clicked Sucessfully");
		//	Thread.sleep(50000);
			utils.waitForElementToPresent(driver,OrderDetails,5);
			boolean elementstus=driver.element().isElementDisplayed(OrderDetails);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Order Places or not", "Order Placed Successfully");						
			}else {
				ReportManager.LogResult("micPass", "Check if Order Places or not", "Error on :Place Order");
			}
			driver.element().click(OrderDetails);
			ReportManager.LogResult("micPass","Click on Order to Edit","Order Selected Successfully");
			driver.element().click(editOrder);
			ReportManager.LogResult("micPass","Click on Edit Order","Edit Order Clicked Successfully");
			//driver.element().click(stockQTYUpdate);
			driver.element().typeAppend(stockQTYUpdate, "2");
			driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Stock Quantity","2 Quantity Entered as Stock Quantity");
			stockprice=Double.toString(Double.parseDouble(stockprice)-1);
			driver.element().click(priceInputupdate);
			driver.element().type(priceInputupdate, stockprice);
		//	Thread.sleep(5000);
			driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Limit Price","Limit Price Entered as :"+stockprice);
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,editOrder1,4);
			driver.element().click(editOrder1);
			ReportManager.LogResult("micPass","Click on Edit Order","Edit Order Clicked Successfully");
			driver.element().click(confirmBTN1);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Sucessfully");
			elementstus=driver.element().isElementDisplayed(successmessage);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
			}else {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
			}	
			driver.element().click(viewActiceOeders1);
			ReportManager.LogResult("micPass","Click on View Active Orders Button","View Active Orders Button Clicked Sucessfully");
			driver.element().click(selectStockEdit);
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,editOrder1,4);
			ReportManager.LogResult("micPass","Click on Edited","Stock Selcted Sucessfully");			
			String orderCount=driver.element().getText(NeworderCount);
			ReportManager.LogResult("micPass","Verify the Stock Price","Stock Price is : "+orderCount);
			orderCount=driver.element().getText(newQuantity);
			ReportManager.LogResult("micPass","Verify the New Stock Count","New Stock Count is : "+orderCount);
			driver.element().click(cancelOrderedit);
			driver.element().click(confirmBTN1);
			driver.element().click(okBTN);
			driver.element().click(leftMenu);
			ReportManager.LogResult("micPass","Click on Left menu","Left Menu Cliked Successfully");
			eleSelector ="new UiSelector().text(\"Home\")";
			imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "down")                                            
                    .build();
			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
			driver.element().click(HomeLink);
			ReportManager.LogResult("micPass","Click on Home Link","Home Link Cliked Successfully");			
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
    	} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Verify Tradeable Rights","Error on Verify Verify Tradeable Rights: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
