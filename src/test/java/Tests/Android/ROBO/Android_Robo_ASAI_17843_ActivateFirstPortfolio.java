package Tests.Android.ROBO;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASAI_17843_Remove_TnC_ActivePortfolio;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_Robo_ASAI_17843_ActivateFirstPortfolio extends BaseTest{
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_17843_Remove_TnC_ActivePortfolio verifyActivateFirstPortfolio;

    @Test(priority = 1)
    public void verifyActivateFirstPortfolio() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyActivateFirstPortfolio = new Robo_ASAI_17843_Remove_TnC_ActivePortfolio(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_ActivateFirstPortfolio",scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            verifyActivateFirstPortfolio.verifyRemoveTnCActivePortfolio();
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_ActivateFirstPortfolio",
                    "Error on Verify_Robo_ActivateFirstPortfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
