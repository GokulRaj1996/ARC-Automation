package Tests.Regression.RoboApp;
//import Pages.ROBO.Robo_ASAI_7540_ValidateDiscovery;
//import Pages.ROBO.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;

import Pages.ROBO.Regression.Android.DiscoveryPage;
import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.SanityPages.Robo_ASAI_7540_ValidateDiscovery;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.ROBO.SanityPages.Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7540_ValidateDiscovery extends BaseTest {


    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_7540_ValidateDiscovery verifyValidateDiscovery;

    @Test(priority = 1)
    public void verifyValidateDiscovery() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyValidateDiscovery = new Robo_ASAI_7540_ValidateDiscovery(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_ValidateDiscovery", scriptname);
            new Home_SDK(driver)
                    .clickQuickAction()
                    .click_AIRajhiMashorah();
            new DiscoveryPage(driver)
                    .verifyValidateDiscovery();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_ValidateDiscovery",
                    "Error on Verify_Robo_ValidateDiscovery: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
