package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25707_UserSeeListOfPortfoliosRequestsVia_DiscoverPageWithRequest extends BaseTest {

    @Test(description = "SP-19||View Market Participation Requests submitted || Check if user can see list of portfolios requests via Discover page ||Android")
    public void verifySaudiNOMUCWithNoRequest() {
        try {
            String scriptName=this.getClass().getSimpleName();
            Report.ReportManager.CreateResultFile("Android_ASA_25707_ListofPortfolioRequestView",scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
           new DiscoverPage(driver).clickOnSaudiNOMUCSubscribe();
//                   .clickOnSaudiNOMUC();
            new NOMUCRequestViewPage(driver).validateRequestView();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
           ReportManager.LogResult("micFail", "Verify SaudiNOMUC", "Error SaudiNOMUC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
