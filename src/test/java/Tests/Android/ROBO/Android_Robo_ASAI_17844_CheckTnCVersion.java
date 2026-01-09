package Tests.Android.ROBO;
import Pages.ROBO.SanityPages.Robo_ASAI_17844_CheckTnCVersion;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_Robo_ASAI_17844_CheckTnCVersion extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_17844_CheckTnCVersion verifyCheckTnCVersion;


    @Test(priority = 1)
    public void verifyCheckTnCVersion() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyCheckTnCVersion = new Robo_ASAI_17844_CheckTnCVersion(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_CheckTnCVersion",scriptname);
            verifyCheckTnCVersion.verifyCheckTnCVersion();
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_CheckTnCVersion",
                    "Error on Verify_Robo_CheckTnCVersion: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
