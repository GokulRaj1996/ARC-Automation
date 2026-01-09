package Tests.Android.ROBO;
import Pages.ROBO.SanityPages.Robo_ASAI_17845_Accept_TermsNCondition;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_Robo_ASAI_17845_Accept_TermsNCondition extends BaseTest {
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_17845_Accept_TermsNCondition verifyAcceptTermsNCondition;

    @Test(priority = 1)
    public void verifyAcceptTermsNCondition() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyAcceptTermsNCondition = new Robo_ASAI_17845_Accept_TermsNCondition(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_Accept_TermsNCondition",scriptname);
            verifyAcceptTermsNCondition.verifyAcceptTermsNCondition();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_Accept_TermsNCondition",
                    "Error on Verify_Robo_Accept_TermsNCondition: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
