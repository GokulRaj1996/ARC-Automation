package Tests.Regression.SuperApp.Android;



import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class Android_ASA_17731_User_Navigate_To_Market extends BaseTest {
    @Test(description = "Superapp || Markets || To verify user should navigate to the markets - Android View")
    public void User_Navigate_To_Market() throws  InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17731_Verify_user_should_navigate_to_the_markets", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).VerifyMarkets();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Error on verify user should navigate to the markets", e.getMessage());
        }
    }
}
