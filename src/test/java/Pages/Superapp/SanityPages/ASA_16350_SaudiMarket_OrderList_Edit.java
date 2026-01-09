package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

import java.util.Random;

public class ASA_16350_SaudiMarket_OrderList_Edit {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16350_SaudiMarket_OrderList_Edit(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By ordersIcon = By.xpath("//android.widget.TextView[@text='Orders']");

    public static final By order1 = By.xpath("(//android.widget.TextView[@text='Sent Mrk'])[1]");

    public static final By editOrder =By.id("com.alrajhicapital:id/sm_orders_order_card_1_pen");

    public static final By orderDetails = By.xpath("(//android.widget.TextView[@text='Order Details'])[1]");

    public static final By orderNumber = By.xpath("//android.widget.TextView[@text='Order Number']");

    public static final By validity = By.xpath("//android.widget.TextView[@text='validity']");

    public static final By portfolio = By.xpath("//android.widget.TextView[@text='Portfolio']");

    public static final By orderType = By.xpath("//android.widget.TextView[@text='Order Type']");

    public static final By price = By.xpath("//android.widget.TextView[@text='Price']");

    public static final By quantity = By.xpath("//android.widget.TextView[@text='quantity']");

    public static final By limitPrice = By.xpath("//android.widget.TextView[@text='Limit price']");

    public static final By plusEnter = By.xpath("(//android.widget.TextView[@text='+'])[2]");

    public static final By marketPrice = By.xpath("//android.widget.TextView[@text='Market price']");

    public static final By quantity1 = By.xpath("//android.widget.TextView[@text='quantity']");

    public static final By plusEnter1 = By.xpath("(//android.widget.TextView[@text='+'])[1]");


    public static final By amount = By.xpath("//android.widget.TextView[@text='Amount']");

    public static final By validityFor = By.xpath("//android.widget.TextView[@text='Validity']");

    public static final By today = By.xpath("//android.widget.TextView[@text='Today']");

    public static final By tillCancellation = By.xpath("//android.widget.TextView[@text='Till Cancellation']");

    public static final By tillDate = By.xpath("//android.widget.TextView[@text='Till Date']");

    public static final By fillAndKill = By.xpath("//android.widget.TextView[@text='Fill and Kill']");

    public static final By fillOrKill = By.xpath("//android.widget.TextView[@text='Fill or Kill']");

    public static final By editOrder1 = By.xpath("//android.widget.TextView[@text='Edit Order']");

    public static final By confirmBtn = By.xpath("//android.widget.TextView[@text='Confirm']");

public static final By active=By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public void verifySaudiMarketOrderListEdit() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            driver.element().click(ordersIcon);
            ReportManager.LogResult("micPass", "Click on orders tab ", "orders tab Clicked Successfully");
            //Thread.sleep(5000);
            Report.ReportManager.clickSkip();
            utils.waitForElementToPresent(driver, active, 10);
            driver.element().click(active);
            ReportManager.LogResult("micPass", "Click on first order ", "first order Clicked Successfully");
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, editOrder, 5);
            driver.element().click(editOrder);
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Click on edit order ", "edit order Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, orderDetails, 5);

            boolean element1 = driver.element().isElementDisplayed(orderDetails);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if order details is Displayed or Not", "order details is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if order details is Displayed or Not", "Error on order details");
            }

            driver.element().click(editOrder);
            ReportManager.LogResult("micPass", "Click on edit order ", "edit order Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, orderNumber, 5);
            boolean element2 = driver.element().isElementDisplayed(orderNumber);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if order number is Displayed or Not", "order number is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if order number is Displayed or Not", "Error on order number");
            }

            boolean element3 = driver.element().isElementDisplayed(validity);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if validity is Displayed or Not", "validity is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if validity is Displayed or Not", "Error on validity");
            }

            boolean element4 = driver.element().isElementDisplayed(portfolio);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if portfolio is Displayed or Not", "portfolio is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if portfolio is Displayed or Not", "Error on portfolio");
            }

            boolean element5 = driver.element().isElementDisplayed(orderType);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if order type is Displayed or Not", "order type is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if order type is Displayed or Not", "Error on order type");
            }

            boolean element6 = driver.element().isElementDisplayed(price);
            if (element6 == true) {
                ReportManager.LogResult("micPass", "Check if price is Displayed or Not", "price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if price is Displayed or Not", "Error on price");
            }

            boolean element7 = driver.element().isElementDisplayed(quantity);
            if (element7 == true) {
                ReportManager.LogResult("micPass", "Check if quantity is Displayed or Not", "quantity is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if quantity is Displayed or Not", "Error on quantity");
            }
            driver.element().click(limitPrice);
            ReportManager.LogResult("micPass", "Click on limit price ", "limit price Clicked Successfully");
            //    Thread.sleep(5000);
            utils.waitForElementToPresent(driver, plusEnter, 5);
            driver.element().click(plusEnter);
            ReportManager.LogResult("micPass", "Click on plus icon ", "plus icon Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, plusEnter, 5);
            driver.element().click(plusEnter);
            ReportManager.LogResult("micPass", "Click on plus icon ", "plus icon Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, marketPrice, 5);
            driver.element().click(marketPrice);
            ReportManager.LogResult("micPass", "Click on market price ", "market price Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, quantity1, 5);
            driver.element().click(quantity1);
            ReportManager.LogResult("micPass", "Click on quantity ", "quantity Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, plusEnter1, 5);
            driver.element().click(plusEnter1);
            ReportManager.LogResult("micPass", "Click on plus icon ", "plus icon Clicked Successfully");
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, plusEnter1, 5);
            driver.element().click(plusEnter1);
            ReportManager.LogResult("micPass", "Click on plus icon ", "plus icon Clicked Successfully");
            //  Thread.sleep(5000);

            utils.waitForElementToPresent(driver, today, 5);
            boolean element8 = driver.element().isElementDisplayed(today);
            if (element8 == true) {
                ReportManager.LogResult("micPass", "Check if today is Displayed or Not", "today is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if today is Displayed or Not", "Error on today");
            }

            boolean element9 = driver.element().isElementDisplayed(tillDate);
            if (element9 == true) {
                ReportManager.LogResult("micPass", "Check if till date is Displayed or Not", "till date is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if till date is Displayed or Not", "Error on till date");
            }

            boolean element10 = driver.element().isElementDisplayed(tillCancellation);
            if (element10 == true) {
                ReportManager.LogResult("micPass", "Check if till Cancellation is Displayed or Not", "till Cancellation is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if till Cancellation is Displayed or Not", "Error on till Cancellation");
            }

            boolean element11 = driver.element().isElementDisplayed(fillAndKill);
            if (element11 == true) {
                ReportManager.LogResult("micPass", "Check if fill and kill is Displayed or Not", "fill and kill is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if fill and kill is Displayed or Not", "Error on fill and kill");
            }

            boolean element12 = driver.element().isElementDisplayed(fillOrKill);
            if (element12 == true) {
                ReportManager.LogResult("micPass", "Check if fill or kill is Displayed or Not", "fill or kill is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if fill or kill is Displayed or Not", "Error on fill or kill");
            }

            driver.element().click(today);
            ReportManager.LogResult("micPass", "Click on today ", "today Clicked Successfully");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,editOrder1,5);
            driver.element().click(editOrder1);
            ReportManager.LogResult("micPass", "Click on edit order ", "edit order Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,confirmBtn,5);
            driver.element().click(confirmBtn);
            ReportManager.LogResult("micPass", "Click on confirm button ", "confirm button Clicked Successfully");
         //   Thread.sleep(5000);


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
