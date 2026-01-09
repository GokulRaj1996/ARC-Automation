package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.Android.Footer;
public class Android_ASA_17663_Trade_functionality_Saudi_Market extends BaseTest {
    DiscoverPage discover;
    MarketsPage marketsPage;
    TradePadSaudiPage tradepadsaudhi;
    Footer footer;
    Report.ReportManager ReportManager;
    @Test(description = "To validate Trade functionality in Saudi Market-Android")
    public void verifySaudiMarketFunctionality() {
        discover=new DiscoverPage(driver);
        marketsPage=new MarketsPage(driver);
        tradepadsaudhi=new TradePadSaudiPage(driver);
        footer=new Footer(driver);
        ReportManager=new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("Trade_functionality_Saudi_Market_Android", scriptname);
            footer.clickOnDiscover();

            discover.clickOnExploreSaudiStocks();

            marketsPage.searchAndClickOnStock("1020")
                    .clickOnBuyStockBtn();
            tradepadsaudhi.validateQuantity("1");
            tradepadsaudhi.validateAmount("26");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        }
        catch (Exception e){
            Report.ReportManager.LogResult("micFail", "saudhi Tradepade Functionality", "saudhi Tradepade Functionality is not Working");

        }
    }
}
