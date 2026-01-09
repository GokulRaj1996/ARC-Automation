package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25451_check_Upload_doc_moew_than_2MB extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "Check when customer upload document more than 2 MB for nomuc subscription||Android")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_upload_doc_More_than_2MB", scriptname);
            new Footer(driver)
                    .clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .clcikNumoc()
                    .selectStock("1").clickOnTrade()
                    //.clickBuy_button()
                    .clicksubscribtion()
                    .verify_more_Than_2MB();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            ReportManager.LogResult("micPass", "Verify_upload_doc_More_than_2MB", "Verify_upload_doc_More_than_2MB");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }

    }



}
