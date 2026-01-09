package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25252_Check_customer_navigate_to_Eligibility_criteria extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Check_customer_request_nomuc_subscription", scriptname);
            new HomePage(driver)
                    .clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .clcikNumoc()
                    .selectStock("1").clickOnTrade()
                   // .clickBuy_button()
                    .clicksubscribtion()
                    .clickcheckBox();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            ReportManager.LogResult("micPass", "Check_customer_request_nomuc_subscription", "Check_customer_request_nomuc_subscription");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
