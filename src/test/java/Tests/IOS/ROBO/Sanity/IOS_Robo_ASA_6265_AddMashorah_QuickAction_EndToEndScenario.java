package Tests.IOS.ROBO.Sanity;


import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6265_AddMashorah_QuickAction_EndToEndScenario extends BaseTest {

    @Test(description = "ASA-6265||Add Mashorah to ARC Quick Action] - End to End Scenario ")
    public void Verify_Add_Mashorah_to_ARCQuickAction() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Add Mashorah_ARC_QuiciAction", scriptname);
            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_QucikActio_IOS();
            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .Verify_ClickAgreeAndSubmit();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Add Masorah to ARC Quick Action:/n", e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
