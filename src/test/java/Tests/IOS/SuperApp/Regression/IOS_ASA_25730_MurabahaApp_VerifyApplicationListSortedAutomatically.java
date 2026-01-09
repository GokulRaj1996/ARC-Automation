package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TrackYourApplication;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25730_MurabahaApp_VerifyApplicationListSortedAutomatically extends BaseTest {

    ReportManager reportManager;

    @Test(description = "IOS_ASA_25730_MurabahaApp_VerifyApplicationListSortedAutomatically")
    public void MurabahaApp_VerifyApplicationListSortedAutomatically() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_25730_MurabahaApp_VerifyApplicationListSortedAutomatically", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnTrackMyApplicationBtn();
            new TrackYourApplication(driver).ValidateApplicationDate();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_25730_MurabahaApp_VerifyApplicationListSortedAutomatically", "IOS_ASA_25730_MurabahaApp_VerifyApplicationListSortedAutomatically: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
