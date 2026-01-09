package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17016_SuperApp_ShariahList extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    SaudiMarketPage saudiMarketPage;

    @Test(description = "To Verify the functionality of shariah list")
    public void verifyShariahList() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            saudiMarketPage = new SaudiMarketPage(driver);
            ReportManager.CreateResultFile("To Verify the functionality of shariah list", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExtras().clickOnShariahList();
            new ShariahComplianceListPage(driver).verify_DownloadListDisplay();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify the functionality of shariah list", "Error on To Verify the functionality of shariah list" + e.getMessage());
            e.printStackTrace();
        }


    }


}
