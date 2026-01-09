package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17454_Trade_Pad_Validity_Today extends BaseTest {


    ReportManager ReportManager;
    HomePage homepage;
    TradePadValidity tradePadValidity;

    @Test(description = "LB || Trade pad || Validity today || Android")
    public void verifyTradePadValidity() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            tradePadValidity = new TradePadValidity(driver);
            ReportManager.CreateResultFile("TradePadvalidity_Today", scriptName);
           new Footer(driver).clickOnTradeBtn("Local");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndselect("1020");
            tradePadValidity.selectMarketPrice();
            tradePadValidity.clickOnPlusBtnEditPage();
            tradePadValidity.clickOnBuyBtn();
          /*  TradePadSaudiPage.clickOnconfirmcancel();
            TradePadSaudiPage.validate_cancel_order();*/
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
