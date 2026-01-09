package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Helper.utils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.apache.poi.ss.formula.functions.T;
import org.testng.annotations.Test;

public class Android_ASA_17730_SuperApp_Trade_Pad extends BaseTest {
    ReportManager ReportManager;
    HomePage homepage;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "CheckTradePadNewDesign")
    public void verifySuperAppTradePad() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage = new TradePadSaudiPage(driver);
            ReportManager.CreateResultFile("CheckTradePadNewDesign", scriptName);
            new Footer(driver).clickOnTradeBtn("Local");
            ReportManager.clickSkip();
            new MarketsPage(driver).clickOnSaudiTab()
                    .searchAndselect(JsonReaderutils.getValueByKey("Testdata", "stockNumber_sell"));
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
