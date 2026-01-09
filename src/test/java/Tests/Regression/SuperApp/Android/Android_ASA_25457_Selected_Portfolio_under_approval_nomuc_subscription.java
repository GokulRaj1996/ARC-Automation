package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25457_Selected_Portfolio_under_approval_nomuc_subscription extends BaseTest {


    Report.ReportManager ReportManager;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Selected_Portfolio_under_approval_nomuc_subscription", scriptname);
            new Footer(driver)
                    .clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .clcikNumoc()
                    .selectStock("1").clickOnTrade()
                   // .clickBuy_button()
                    .clicksubscribtion()
                    .validNumoc_subsciption();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Selected_Portfolio_under_approval_nomuc_subscription", "Selected_Portfolio_under_approval_nomuc_subscriptionB");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
