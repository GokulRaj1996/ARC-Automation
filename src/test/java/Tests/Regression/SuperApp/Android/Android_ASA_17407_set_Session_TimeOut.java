package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.Personal_Info;
import Pages.Superapp.Android.Session_Time_Out;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17407_set_Session_TimeOut extends BaseTest {
    ReportManager ReportManager;
    HomePage homePage;
    Session_Time_Out STO;

    @Test(description = "To_validate_functionality_of_Session_Time_Out")
    public void Set_Session() {
        ReportManager = new ReportManager(driver);
        STO = new Session_Time_Out(driver);
        homePage = new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("To_validate_functionality_of_Session_Time_Out", scriptname);
            homePage.click_avatar_profile();
            STO.xyCoordinates();
            STO.clickonSessionTimeOut();
            STO.TimeOut_15mins();
            STO.save_Timeout();
            STO.clickonSessionTimeOut();
            STO.TimeOut_60mins();
            STO.save_Timeout();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Session_Time_Out", "To_validate_functionality_of_Session_Time_Out");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "set_Session_TimeOut",
                    "To set_Session_TimeOut /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}