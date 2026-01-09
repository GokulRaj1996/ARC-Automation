package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

public class Android_ASA_17638_Trade_from_Home_screen extends BaseTest {

        Report.ReportManager ReportManager;
        TradePadInternational internPage;
        MarketsPage marketPage;
        Footer footer;
        @Test(description = "To_verify_functionality_of_Trade_from_Home_screen_Android_view")

        public void TradeFromHomeScreen() {
            ReportManager=new ReportManager(driver);
            internPage =new TradePadInternational(driver);
           // marketPage =new MarketsPage(driver);
            footer=new Footer(driver);
            String scriptname = this.getClass().getSimpleName();
            try {
                ReportManager.CreateResultFile("Trade_from_Home_screen", scriptname);
                new MarketsPage(driver)
                        .clickOnMarkets()
                        .clickOnSkipBtn()
                        .clickOnInvestTab()
                        .clickOnInternationalTab()
                        .searchAndselect("AAPL")
                        .clickOnTrade()
                        .enterStockQuantity1("1")
                        .selectMarketPriceIB()
                        .clickOnPlaceOrderBtn()
                        .clickOnConfirmBtn();
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "functionality of Trade from Home screen", " functionality of Trade from Home screen is executed Successfully");
                //ReportManager.navigatetoHome();
                ReportManager.TestCaseExecutiveSummary();
            }catch (Exception e) {
                ReportManager.LogResult("micFail"," functionality of Trade from Home screen","functionality of Trade from Home screen is not working /n"+e.getMessage());
                e.printStackTrace();
            }

        }
}
