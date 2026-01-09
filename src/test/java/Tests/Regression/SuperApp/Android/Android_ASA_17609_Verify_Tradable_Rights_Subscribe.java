package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradableRightsPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17609_Verify_Tradable_Rights_Subscribe extends BaseTest {
    ReportManager ReportManager;

    @Test(priority = 1, groups = {"regression"})
    public void VerifyTradeableRights_Subscribe() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify_Tradeable_Rights_Subscribe", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnTradableRights();
            new TradableRightsPage(driver).selectTradableStock(0)
                    .enterQty(1)
                    .clickOnSubscribe();
                   // .clickOnViewTradableRights();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Pages.Superapp.Android.Footer(driver).clickOnHome();
                // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Tradeable_Rights_Subscribe", "Error on Verify ReInvest Dividend Button: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
