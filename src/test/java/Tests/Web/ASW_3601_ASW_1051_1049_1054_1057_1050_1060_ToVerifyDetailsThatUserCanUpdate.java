package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1051_1049_1054_1057_1050_1060_ToVerifyDetailsThatUserCanUpdate extends BaseTestWeb {
    @Test(priority = 1,enabled = true)
    public void ASW_3601_ASW_1051_1049_1054_1057_1050_1060_ToVerifyDetailsThatUserCanUpdate() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_3601_ASW_1051_1049_1054_1057_1050_1060_ToVerifyDetailsThatUserCanUpdate",scriptname);

            landingPage.clickPortfoliosTab();
            portFoliosPage.navigateAndVerifyCardAndAccountsDetailsPage();
            portFoliosPage.verifyUpdateNickname();
            portFoliosPage.verifyDeleteConfirmationMessage();

            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_3601_ASW_1051_1049_1054_1057_1050_1060_ToVerifyDetailsThatUserCanUpdate",
                    "Error on ASW_3601_ASW_1051_1049_1054_1057_1050_1060_ToVerifyDetailsThatUserCanUpdate: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
