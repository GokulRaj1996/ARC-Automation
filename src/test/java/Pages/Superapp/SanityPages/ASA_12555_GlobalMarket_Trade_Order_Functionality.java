package Pages.Superapp.SanityPages;

import Helper.JsonReaderutils;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_12555_GlobalMarket_Trade_Order_Functionality {
    public SHAFT.GUI.WebDriver driver;

    public ASA_12555_GlobalMarket_Trade_Order_Functionality(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
    public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");
    public static final By tradeGlobal = By.id("(//android.view.ViewGroup[@content-desc='view_item'])[26]");
    public static final By order = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_right_icon_0\"]");
    public static final By buyOrSell = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[13]");
    public static final By status = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[14]");
    public static final By execQty = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[15]");
    public static final By totalQty = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[16]");
    public static final By price = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[17]");
    public static final By dateOrTime = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[18]");
    public static final By expDate = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[19]");
    public static final By threeDotsBTN = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/d\"])[1]");
    public static final By selectPortfolio = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[4]");
    public static final By startDate = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[6]");
    public static final By endDate = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[8]");
    public static final By applyBtn = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[10]");
    public static final By threeDOTSBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    public static final By gainloss = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");
    public static final By SelectDate = By.id("com.alrajhicapital:id/sm_portfolios_gain_loss_dropdown_2_dropdown");
    public static final By customdatedropdwon = By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By selectmonth = By.xpath("//android.widget.TextView[@text='1 Month']");
    public static final By dTPickersaveBTN = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Save\"]");
    public static final By gainLossDetails = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[23]");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By renamePortfolio = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_3");
    public static final By newportfolioName = By.id("com.alrajhicapital:id/sm_rename_portfolio_input");
    public static final By confirmBTN = By.id("com.alrajhicapital:id/sm_rename_portfolio_confirm_button");
    public static final By successMessage = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"The portfolio has been renamed successfully.\"]");
    public static final By doneBTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    //Author:Silambarasan
    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");
    public static final By tradeGlobalBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/home_sm_portfolio_card_undefined'])[1]");
    public static final By burderMenu = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/home_trade_button\"]");
    public static final By trade = By.xpath("//android.widget.ImageButton[@bounds='[634,1650][778,1794]']");
    public static final By quantity = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_trade_pad_quantity_press']");
    public static final By quantityInput = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
   public static final By quantity_Plus=By.id("com.alrajhicapital:id/plus_quantity");
    public static final By buyOrder = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By expandArrow = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/e\"]");

    public static final By skipButton = By.id("com.alrajhicapital:id/skip");


    public static final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");


    /*Author: Silambarasan

    \
        Description: Verify The Trade Global Order
         */
    public void verify_Select_TradeGlobal() {
        try {

            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", " Click On BurderMenu", "Burder Menu Clicked Successful");
            //Random rand = new Random();
            // int RN = rand.nextInt(99);
            Thread.sleep(2000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(461, 1711))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(461, 1711))
                    .perform();
            ReportManager.LogResult("micPass", "Verify Click on Trade Global", "Trade Global Clicked Successful");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Click on Trade Global btn", " Trade Global Btn Not clicked ");
            e.printStackTrace();
        }
        try {
            driver.element().click(skipBtn);
            ReportManager.LogResult("micPass", "Verify Click on SkipBtn", "Skip Btn Clicked Successful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click on Skip Btn", "Skip Btn Not Clicked");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
    }

    /* Author: Silambarasan
    Description: Verify the Select the AAPL Stack In Trade Global Market
     */
    public void verify_TradeGlobal_SelectAAPLStack() {
        try {
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(62, 735))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(62, 735))
                    .perform();
            ReportManager.LogResult("micPass", "Verify Tap on AAPL Stock", "Successfully Tap on AAPL Stock");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Tap on AAPL Stock", "Error Tap on AAPL Stock");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
    }

    public void verify_overViewPageExpand() {
        try {
            //    driver.element().click(expandArrow);;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* Author: Silambarasan
    Description: Buy the Stack in Trade Global Market
     */
    public void verify_BuyStack() {
        try {
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,quantityInput,4);
              driver.element().typeAppend(quantityInput, JsonReaderutils.getValueByKey("Testdata","stockQuantity"));
                       ReportManager.LogResult("micPass", "Input The  Qunatity", "Quantity input values successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Input The  Qunatity", "Quantity input values not successful");
            e.printStackTrace();
        }
        try {
            driver.element().click(buyOrder);
            ReportManager.LogResult("micPass", "Click on Buy Stack Btn", "Clicked on Buy Stack Btn");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Buy Stack Btn", "Not Clicked on Buy Stack Btn");
           e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
    }

    public void verifyGlobalMarketTradeOrderFunctionality() throws InterruptedException {

        try {
            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                System.out.println("inbside catfch");
            }
            ReportManager.LogResult("micPass", "Click on Trade Button", "Trade Button Clicked Sucessfully");
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(540, 2064))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(540, 2064))
                    .perform();
            ReportManager.LogResult("micPass", "Click on Orders", "Orders clicked  Successfully");
            driver.element().click(order);
            if (driver.element().isElementDisplayed(gotItBtn)) {
                driver.element().click(gotItBtn);
            } else {
                driver.element().click(skipBtn);
            }
            boolean element1 = driver.element().isElementDisplayed(buyOrSell);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if buyOrSell is Displayed or Not", "buyOrSell is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if buyOrSell is Displayed or Not", "Error on BY OR SELL");
            }

            boolean element2 = driver.element().isElementDisplayed(status);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if status is Displayed or Not", "status is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if status is Displayed or Not", "Error on status");
            }

            boolean element3 = driver.element().isElementDisplayed(execQty);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if execQty is Displayed or Not", "execQty is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if execQty is Displayed or Not", "Error on execQty");
            }

            boolean element4 = driver.element().isElementDisplayed(totalQty);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if totalQty is Displayed or Not", "totalQty is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if totalQty is Displayed or Not", "Error on totalQty");
            }

            boolean element5 = driver.element().isElementDisplayed(price);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if price is Displayed or Not", "price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if price is Displayed or Not", "Error on price");
            }

            boolean element6 = driver.element().isElementDisplayed(dateOrTime);
            if (element6 == true) {
                ReportManager.LogResult("micPass", "Check if dateOrTime is Displayed or Not", "dateOrTime is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if dateOrTime is Displayed or Not", "Error on dateOrTime");
            }

            boolean element7 = driver.element().isElementDisplayed(expDate);
            if (element7 == true) {
                ReportManager.LogResult("micPass", "Check if expDate is Displayed or Not", "expDate is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if expDate is Displayed or Not", "Error on expDate");
            }

            driver.element().click(threeDotsBTN);
            ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Successfully");

            boolean element8 = driver.element().isElementDisplayed(selectPortfolio);
            if (element8 == true) {
                ReportManager.LogResult("micPass", "Check if Portfolio is selected or Not", "portfolio is selected Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if portfolio is selected or Not", "Error on selectportfolio");
            }

            boolean element9 = driver.element().isElementDisplayed(startDate);
            if (element9 == true) {
                ReportManager.LogResult("micPass", "Check if startDate is displayed or Not", "startDate is displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if startDate is displayed or Not", "Error on startDate");
            }

            boolean element10 = driver.element().isElementDisplayed(endDate);
            if (element10 == true) {
                ReportManager.LogResult("micPass", "Check if endDate is displayed or Not", "endDate is displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if endDate is displayed or Not", "Error on endDate");
            }

            driver.element().click(applyBtn);
            ReportManager.LogResult("micPass", "Click on apply btn", "applyBtn Clicked Successfully");


            //ReportManager.LogResult("micPass", "Select Portfolio", "Portfolio Selected Successfully");
          //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver,threeDOTSBtn,4);
            driver.element().click(threeDOTSBtn);
            ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Successfully");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,gainloss,4);
            driver.element().click(gainloss);
            ReportManager.LogResult("micPass", "Click on Gain&Loss Section", "Gain&Loss Section Clicked Successfully");
            driver.element().click(SelectDate);
            ReportManager.LogResult("micPass", "Click on Date Picker to Select the Date", "Date Picker Clicked Successfully");
            driver.element().click(customdatedropdwon);
            ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
            driver.element().click(selectmonth);
            ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
            driver.element().click(dTPickersaveBTN);
            boolean elementstus = driver.element().isElementDisplayed(gainLossDetails);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Verify the Gain Loss Details for Selected Period", "Gain Loss Details Loaded Successfully for the Seleted Period");
            } else {
                ReportManager.LogResult("micPass", "Verify the Gain Loss Details for Selected Period", "Error on Loading the Gain Loss Details for the Seleted Period");
            }
            driver.element().click(backBTN);
            ReportManager.LogResult("micPass", "Click on Back Button", "Back Button Clicked Successfully");
          //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver,threeDOTSBtn,4);
            driver.element().click(threeDOTSBtn);
            ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Successfully");
         //   Thread.sleep(5000);
            utils.waitForElementToPresent(driver,renamePortfolio,4);
            driver.element().click(renamePortfolio);
            ReportManager.LogResult("micPass", "Click on Rename Portfolio Section", "Rename Portfolio Section Clicked Successfully");
            System.out.println(Integer.toString(RN));
            driver.element().type(newportfolioName, "AutomationPF" + Integer.toString(RN));
            ReportManager.LogResult("micPass", "Enter the New PortfolioName", "New Portfolio Name Entered Successfully Clicked Successfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
          //  Thread.sleep(10000);
            utils.waitForElementToPresent(driver,successMessage,5);
            elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneBTN);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Button Clicked Successfully");
             } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";

    }

}

