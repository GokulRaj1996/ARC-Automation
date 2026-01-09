package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Pages.Superapp.IOS.TrackYourApplication;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25738_MurabahaApp_VerifyUserCanSeeListOfAllApplications extends BaseTest {

    ReportManager reportManager;

    @Test(description = "IOS_ASA_25738_MurabahaApp_VerifyUserCanSeeListOfAllApplications")
    public void MurabahaAppVerifyUserCanSeeListOfAllApplications() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_25738_MurabahaApp_VerifyUserCanSeeListOfAllApplications",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnTrackMyApplicationBtn();
            new TrackYourApplication(driver)
                    .ValidateListOfApplication();
            BaseTest.executionStatus="Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail","IOS_ASA_25738_MurabahaApp_VerifyUserCanSeeListOfAllApplications","IOS_ASA_25738_MurabahaApp_VerifyUserCanSeeListOfAllApplications: /n"+e.getMessage());
            e.printStackTrace();
        }
    }


}
