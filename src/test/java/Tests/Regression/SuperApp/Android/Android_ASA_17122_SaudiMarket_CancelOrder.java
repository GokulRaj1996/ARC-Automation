package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17122_SaudiMarket_CancelOrder extends BaseTest {

    ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test()
    public void verifySaudiMarketCancelOrder() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17122_Verify_SaudiMarket_CancelOrder", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            new SaudiMarketPage(driver)
                    .clickActiveBtn()
                    .clickCancelBtn()
                    .clickConfirmlBtn()
                    .validateFeedBack("Order canceled successfully");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_CancelOrde",
                    "Error on Verify_SaudiMarket_CancelOrde: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
