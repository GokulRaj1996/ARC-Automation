package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_594_ErrorMessageInWatchlistWithSpecialChar extends BaseTestWeb {

    LoginPage WebLogin ;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void ASW_594_ErrorMessageInWatchlistWithSpecialChar() {
        ReportManager = new ReportManager(driver);

        String scriptname = "ASW_594_ErrorMessageInWatchlistWithSpecialChar";
        try {
            ReportManager.CreateResultFile("ASW_594_ErrorMessageInWatchlistWithSpecialChar",scriptname);


            watchListPage.clickOnWatchlistSideBarButton();


            watchListPage.verifyRenameWatchlistWithError("test1","test123@!@#");

            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_594_ErrorMessageInWatchlistWithSpecialChar",
                    "Error on ASW_594_ErrorMessageInWatchlistWithSpecialChar: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
