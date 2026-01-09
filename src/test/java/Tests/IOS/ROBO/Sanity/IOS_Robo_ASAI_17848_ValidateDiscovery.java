package Tests.IOS.ROBO.Sanity;
import Pages.ROBO.SanityPages.Robo_ASAI_7540_ValidateDiscovery;
import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.ROBO.SanityPages.Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASAI_17848_ValidateDiscovery extends BaseTest{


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
            ReportManager.CreateResultFile("Verify_Robo_ValidateDiscovery",scriptname);
            Report.ReportManager.clickSkip();

            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_IOS();
            new Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS(driver)
                    .verify_Redirect_AddPortfolio();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_ValidateDiscovery",
                    "Error on Verify_Robo_ValidateDiscovery: /n" + e.getMessage());
            e.printStackTrace();

        }
    }




}
