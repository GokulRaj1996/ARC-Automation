package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InviteFriendsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17587_Invite_Friends extends BaseTest {
    ReportManager reportManager;
    @Test(description = "Superapp || Invite Friends || Navigate to Invite Friends || Android View || ASA-17587")
    public void verifyInviteFriends() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Superapp || Invite Friends || Navigate to Invite Friends || Android View || ASA-17587", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                            .clickOnInviteFriends();
            new InviteFriendsPage(driver).clickOnShareBtn();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Superapp || Invite Friends || Navigate to Invite Friends || Android View || ASA-17587",
                    "Error on Verify Superapp || Invite Friends || Navigate to Invite Friends || Android View || ASA-17587: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
