package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17458_Trade_Pad_Validity_Till_Cancellation extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;
    TradePadValidity tradePadValidity;


    @Test(description = "LB || Trade pad || Validity till cancellation || Android")
    public void verifyTradePadValidityTillCancellation() {
        try {
            ReportManager = new ReportManager(driver);
            tradePadValidity = new TradePadValidity(driver);
            String scriptname = this.getClass().getSimpleName();
            Report.ReportManager.CreateResultFile("verifyTradePadValidityTillCancellation",scriptname);
           new Footer(driver).clickOnTradeBtn("Local");
            new MarketsPage(driver).searchAndselect("1020");
            tradePadValidity.selectMarketPrice();
            tradePadValidity.clickOnPlusBtnEditPage();
            tradePadValidity.clickOnValidityDropDown();
            tradePadValidity.clickOnTillCancellation();
            tradePadValidity.clickOnBuyBtn();
            BaseTest.executionStatus = "Success";
          /*  TradePadSaudiPage.clickOnconfirmcancel();
            TradePadSaudiPage.validate_cancel_order();*/
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
