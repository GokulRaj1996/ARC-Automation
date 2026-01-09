package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17021_Explore_Dashboard_Report_Functionality extends BaseTest{
    ReportManager ReportManager;
    //HomePage homepage;


    @Test(description = "Explore_Dashboard_Report_Functionality")
    public void Explore_Dashboard_Report_Functionality() {
        try {
            String scriptname = this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            ReportManager.CreateResultFile("Android_ASA_17021_Explore_Dashboard_Report_Functionality", scriptname);
           new Footer(driver).clickOnHome();
            new HomePage(driver)
                    .clickOnViewMore_ResearchReports();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_17021_Explore_Dashboard_Report_Functionality", "Error on Android_ASA_17021_Explore_Dashboard_Report_Functionality: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
