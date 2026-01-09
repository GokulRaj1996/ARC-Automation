package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TrackYourApplication;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25735_MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB extends BaseTest {

    @Test(description = "IOS_ASA_25735_MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB")
    public void MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25735_MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnLocalBrokerageFinanceTab()
                    .clickOnTrackMyApplicationBtn();
            new TrackYourApplication(driver).ValidateDisplayedMssg();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25735_MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB", "IOS_ASA_25735_MurabahaApp_VerifyDisplayedMssgIfUserHasntApplyForLB: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
