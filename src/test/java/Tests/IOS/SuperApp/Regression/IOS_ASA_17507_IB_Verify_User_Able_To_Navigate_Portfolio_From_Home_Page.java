package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17507_IB_Verify_User_Able_To_Navigate_Portfolio_From_Home_Page extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IB||Cash Transfer || To Verify user is able to navigate cash transfer from portfolio screen || ios|| ASA-17507")
    public void IB_Verify_User_Able_To_Navigate_Portfolio_From_Home_Page() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IB_Verify_User_Able_To_Navigate_Portfolio_From_Home_Page", this.getClass().getSimpleName());
            new HomePage(driver).clickOnInternationalTab()
                    .selectPortfolio(0);
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IB_Verify_User_Able_To_Navigate_Portfolio_From_Home_Page",
                    "Error on IB_Verify_User_Able_To_Navigate_Portfolio_From_Home_Page: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
