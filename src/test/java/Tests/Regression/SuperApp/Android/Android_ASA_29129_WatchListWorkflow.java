package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29129_WatchListWorkflow extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    GenerateReportsPage reportsPage;


    @Test(priority = 1)
    public void Android_ASA_29129_WatchListWorkflow() {

        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            Report.ReportManager.CreateResultFile("Android_ASA_29129_WatchListWorkflow", scriptname);
            HomePage homePage = new HomePage(driver);
            homePage.clickThreeDotForWatchlist();
//            homePage.createNewWatchList("NJNJ");
            homePage.renameWatchList("rtgrg");
            homePage.deleteWatchList("rtgrg");


          // Report.ReportManager.navigatetoHome();
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Watchlist workflow",
                    "Error on Generate Securitirs Report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}