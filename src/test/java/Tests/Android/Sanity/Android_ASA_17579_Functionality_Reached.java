package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17579_Functionality_Reached extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "ASA-17576|Saudi Market_To verify functionality of Active Alert")
    public void verify_Functionality_Reached() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17579_Functionality_Reached", scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            new ASA_17576_Functionality_ActiveAlert(driver).verify_ClickStockAlerts()
                    .verify_ReachedTab();
            BaseTest.executionStatus = "Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "saudi Market_To verify functionality of Active Alert",
                    "Error on audi Market_To verify functionality of Active Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
