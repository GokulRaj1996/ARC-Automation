

	package Pages.Superapp.SanityPages;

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

    public class ASA_12553_GlobalMarket_Trade_SideScreen {
        public SHAFT.GUI.WebDriver driver;
        ReportManager ReportManager;
        public ASA_12553_GlobalMarket_Trade_SideScreen(SHAFT.GUI.WebDriver driver) {
            this.driver = driver;
        }



        public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");


        public static final By burgerMenu = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_drawer\"]");

        public static final By internationalBrokerage = By.xpath("(//android.widget.TextView[@text=\"International Brokerage\"])[2]");

        public static final By tradeIcon = By.xpath("//android.widget.TextView[@text=\"Trade\"]");

        public static final By appleStocks = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");

        public static final By buyBtn = By.xpath("//android.widget.TextView[@text=\"Buy\"]");


        public void verifyIBTradeSideMenu(){

            try {
                 ReportManager=new ReportManager(driver);
                Random rand = new Random();
                int RN = rand.nextInt(99);
                try {
                    driver.element().click(tradeBtn);
                } catch (Exception e) {
                    //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                    new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();

                }

                driver.element().click(burgerMenu);
                ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
                //Thread.sleep(5000);
                utils.waitForElementToPresent(driver,internationalBrokerage,4);
                driver.element().click(internationalBrokerage);
                ReportManager.LogResult("micPass", "Click on international brokerage ", "International Brokerage Clicked Successfully");
               // Thread.sleep(5000);
                utils.waitForElementToPresent(driver,tradeIcon,4);
                driver.element().click(tradeIcon);
                ReportManager.LogResult("micPass", "Click on trade icon ", " Clicked Trade icon successfully");
               // Thread.sleep(5000);
                utils.waitForElementToPresent(driver,appleStocks,4);
                driver.element().click(appleStocks);
                ReportManager.LogResult("micPass", "Click on apple stocks ", " Clicked apple stocks  successfully");
               // Thread.sleep(5000);
                utils.waitForElementToPresent(driver,buyBtn,4);
                driver.element().click(buyBtn);
                ReportManager.LogResult("micPass", "Click on buy button ", " Clicked buy button  successfully");
              //  Thread.sleep(5000);
                 BaseTest.executionStatus="Success";


            }catch (Exception e) {
                ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
                e.printStackTrace();
            }
        }

}

