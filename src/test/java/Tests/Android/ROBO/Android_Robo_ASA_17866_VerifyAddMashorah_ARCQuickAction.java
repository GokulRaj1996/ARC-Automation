package Tests.Android.ROBO;


import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction extends BaseTest {
    @Test(description = "ASA-17866 || Add Mashorah to ARC Quick Action")
    public void Verify_Add_Mashorah_to_ARCQuickAction() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Add Mashorah_ARC_QuiciAction", scriptname);
            new Footer(driver).clickOnTradeBtn("Robo");
            new Home_SDK(driver)
                    .click_AIRajhiMashorah_AgreeAndSubmit()
                    .Verify_ClickAgreeAndSubmit();
            //.verify_Add_Mashorah_to_ARC_Quick_Action();
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Add Masorah to ARC Quick Action:/n", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
