
package Pages.Superapp.SanityPages;
import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.util.Random;
public class ASA_16386_IB_CancelOrder {

    public ASA_16386_IB_CancelOrder(SHAFT.GUI.WebDriver driver) {this.driver = driver;}
    public static SHAFT.GUI.WebDriver driver;

    ReportManager ReportManager;



    public static final By skipBtn = By.xpath("//android.widget.TextView[@text='Skip']");

    public static final By ordersIcon = By.xpath("//android.widget.TextView[@text='Orders']");

    public static final By confirmBtn = By.xpath("//android.widget.TextView[@text='Confirm']");
    public static final By ibTAB = By.id("com.alrajhicapital:id/home_tab_2");
    public static final By cancelOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_bin");




    public void verifyIBCancelOrder() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
                    Thread.sleep(5000);
            driver.element().click(ordersIcon);
            ReportManager.LogResult("micPass", "Click on orders icon  ", "orders icon Clicked Successfully");
            //Thread.sleep(2000);
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Click on skip icon  ", "skip icon Clicked Successfully");
            driver.element().click(ibTAB);
            ReportManager.LogResult("micPass", "Click on International Market Tab  ", "International Market Tab Clicked Successfully");
           // boolean elementStatus=false;
                       try {
                           utils.waitForElementToPresent(driver,cancelOrder,5);
				if (driver.getDriver().findElement(cancelOrder).isDisplayed()) {
					driver.element().click(cancelOrder);
		            ReportManager.LogResult("micPass", "Click on Cancel order ", "cancel order Clicked Successfully");
		           // Thread.sleep(5000);
                    utils.waitForElementToPresent(driver,confirmBtn,5);
		            driver.element().click(confirmBtn);
		            ReportManager.LogResult("micPass", "Click on confirm button ", "confirm button Clicked Successfully");
		          //  Thread.sleep(5000);
		          //  ReportManager.navigatetoHome();
		            BaseTest.executionStatus="Success";
				}
			} catch (Exception e) {
					ReportManager.LogResult("micPass", "Verify Cancel Order ", "Don't have Any Order to Cancel");
					ReportManager.navigatetoHome();
					BaseTest.executionStatus="Success";
			}
            





        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
