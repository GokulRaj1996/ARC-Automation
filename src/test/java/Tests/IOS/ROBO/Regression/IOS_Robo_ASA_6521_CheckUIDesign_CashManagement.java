package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.UPM.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6521_CheckUIDesign_CashManagement extends BaseTest {
    @Test(description = " UI Design Cash Management-Verify Not Display the AIRajhiMashorah")
    public void verify_UIDesign_CashManagement() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("UI_Design_CashManagement_NotDisplay_AIRajhiMashorah", scriptname);
            new Home_SDK(driver).verify_CashManagement_AIRajhiBankAccount();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UI_Design_CashManagement_NotDisplay_AIRajhiMashorah", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
