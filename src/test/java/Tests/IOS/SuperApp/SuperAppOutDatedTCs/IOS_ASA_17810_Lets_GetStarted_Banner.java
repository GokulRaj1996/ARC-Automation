package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17810_Lets_GetStarted_Banner extends BaseTest {
    @Test(description = "Dashboard || Let's Get Started || Verify the Correctness of \"Let's Get Started\" Banner|| IOS View || ASA-17810")
    public void verifyInviteFriends() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Dashboard || Let's Get Started || Verify the Correctness of \"Let's Get Started\" Banner|| IOS View || ASA-17810", this.getClass().getSimpleName());
            ///////////

            ///////////
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Dashboard || Let's Get Started || Verify the Correctness of \"Let's Get Started\" Banner|| IOS View || ASA-17810",
                    "Error on Dashboard || Let's Get Started || Verify the Correctness of \"Let's Get Started\" Banner|| IOS View || ASA-17810: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    ReportManager reportManager;
}
