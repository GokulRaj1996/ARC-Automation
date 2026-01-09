package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17369_View_Market_News extends BaseTest {

    @Test(description = "IOS_ASA_17369_View_Market_News")
    public void viewMarketNews() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17369_View_Market_News", scriptName);
            new HomePage(driver).clickOnViewMoreMarketNews();
            new TopBar(driver).verifyTopBarTitle("News").clickOnBackBtn();
            BaseTest.executionStatus = "Success";
//            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17369_View_Market_News",
                    "Error on IOS_ASA_17369_View_Market_News: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
