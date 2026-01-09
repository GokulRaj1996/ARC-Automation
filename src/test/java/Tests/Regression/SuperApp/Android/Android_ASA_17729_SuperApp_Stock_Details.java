package Tests.Regression.SuperApp.Android;
import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;
public class Android_ASA_17729_SuperApp_Stock_Details extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;

    SaudiMarketPage saudiMarketPage;

    @Test(description = " Stock Details (Saudi Market & International)")
    public void verifyStockDetails() {
        String scriptname=this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            saudiMarketPage =new SaudiMarketPage(driver);
            //Thread.sleep(5000);
            ReportManager.CreateResultFile(" StockDetails_(SaudiMarket&International)", scriptname);
           new Footer(driver).clickOnMarkets();
         new MarketsPage(driver).clickOnSaudiTab();
            new MarketsPage(driver)
                    .searchAndselect(JsonReaderutils.getValueByKey("Testdata", "stockNumber_sell"));
            saudiMarketPage.clickOnExpandBtn();
            //saudiMarketPage.ScrollDown();
            saudiMarketPage.displayTabs();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
