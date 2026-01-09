package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16394_LocalBrokerageFinancingTests extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Apply for Local Brokerage Financing | ASA-16394")
    public void applyLocalFinancing() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("LocalBrokerageFinancing", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).scrollAndClickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).clickApplyButton_LMS();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "apply for local brokerage financing", "Error on applying for local financing: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
