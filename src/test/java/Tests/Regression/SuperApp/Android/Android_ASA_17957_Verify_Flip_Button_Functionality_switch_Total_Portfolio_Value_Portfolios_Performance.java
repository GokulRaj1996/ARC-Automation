package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17957_Verify_Flip_Button_Functionality_switch_Total_Portfolio_Value_Portfolios_Performance extends BaseTest{
    ReportManager ReportManager;
    HomePage homepage;


    @Test(description = "Verify_Flip_Button_Functionality_switch_Total_Portfolio")
    public void Verify_Flip_Button_Functionality() {
        ReportManager = new ReportManager(driver);
        homepage =new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Verify_Flip_Button_Functionality_switch_Total_Portfolio", scriptname);
            homepage.clickOnFlipIcon();
            Thread.sleep(1000);
            homepage.clickOnFlipIcon();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Flip_Button_Functionality_switch_Total_Portfolio", "Verify_Flip_Button_Functionality_switch_Total_Portfolio");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Rename_Portfolio", "Error_onRename_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
