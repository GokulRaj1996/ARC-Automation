package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.AlertPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17211_Validate_Alert_Reached_functionality extends BaseTest {

    Report.ReportManager ReportManager;
    @Test(description = "ASA-17576|Saudi Market_To verify functionality of Active Alert")
    public void verify_Functionality_Reached() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17579_Functionality_Reached", scriptname);
          new Footer(driver).clickOnDiscover();
            new ASA_17576_Functionality_ActiveAlert(driver).verify_ClickStockAlerts()
                    .verify_ReachedTab();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Android_ASA_17579_Functionality_Reached", "Android_ASA_17579_Functionality_Reached");
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "saudi Market_To verify functionality of Reached Alert",
                    "Error on audi Market_To verify functionality of Reached Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}
