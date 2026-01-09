package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25707_Check_if_user_can_see_list_of_portfolios_requests_via_Discover_page_With_no_Request extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discoverPage;
    @Test(description = "SP-19||View Market Participation Requests submitted || Check if user can see list of portfolios requests via Discover page ||Android")
    public void verifySaudiNOMUCWithNoRequest() {
        try {
            ReportManager = new ReportManager(driver);
            homepage = new HomePage(driver);
            discoverPage = new DiscoverPage(driver);
            Thread.sleep(5000);
            homepage.clickOnDiscover();
            Thread.sleep(2000);
            discoverPage.clickOnGotItBtn();
            discoverPage.clickOnSaudiNOMUC();
            new NOMUCRequestViewPage(driver).validateNoRequestView();

            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify SaudiNOMUC", "Error SaudiNOMUC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
