package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25410_SaudiMarket_StopLoss_VerifyViewOfOrderDetails extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_25410_SaudiMarket_StopLoss_VerifyViewOfOrderDetails")
    public void StopLoss_VerifyViewOfOrderDetails() throws Exception {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25410_SaudiMarket_StopLoss_VerifyViewOfOrderDetails", scriptname);
            new TopBar(driver).checkAndSelectProduct("all products");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnSellBtn();
            new TradePadSaudiPage(driver)
                    .selectOrderType("stopLoss")
                    .VerifyOrderDetails();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25410_SaudiMarket_StopLoss_VerifyViewOfOrderDetails",
                    "Error on IOS_ASA_25410_SaudiMarket_StopLoss_VerifyViewOfOrderDetails: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
