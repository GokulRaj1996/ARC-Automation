package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17576_Functionality_ActiveAlert extends BaseTest {
	ReportManager ReportManager;
    @Test(description = "ASA-17576|Saudi Market_To verify functionality of Active Alert")
    public void verify_Functionality_ActiveAlerts() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17576_Functionality_of_Create_Active_Edit_Delete_Alert", scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .verify_ClickStockAlerts()
                    .create_NewAlert(1)
                    .verify_DefaultActiveTabSelected()
                    .verify_Display_ActiveButtons()
                    .verify_TradePageDisplay()
                    .cickBackNavigation()
                    .verify_EditPageFunctionality()
                    .verify_DeletePageFunctionality();
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "saudi Market_To verify functionality of Active Alert",
                    "Error on Saudi Market_To verify functionality of Active Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
