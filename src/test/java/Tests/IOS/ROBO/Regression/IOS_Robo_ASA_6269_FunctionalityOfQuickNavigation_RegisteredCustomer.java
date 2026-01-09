package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6269_FunctionalityOfQuickNavigation_RegisteredCustomer extends BaseTest {
    @Test(description = " Functionality of QuickNavigation")
    public void verify_Validate_Functionality_QuickNavigation_RegisteredCustomer() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Validate_Functionality_QuickNavigation_RegisteredCustomer", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_Validate_Functionality_QuickNavigation_RegisteredCustomer", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
