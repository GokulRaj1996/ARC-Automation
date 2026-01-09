package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InviteFriendsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17807_Invite_Friends extends BaseTest {
    ReportManager reportManager;
    @Test(description = "Superapp || Invite Friends || Navigate to Invite Friends || IOS View || ASA-17807")
    public void verifyInviteFriends() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Superapp || Invite Friends || Navigate to Invite Friends || IOS View || ASA-17807", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                            .clickOnInviteFriends();
            new InviteFriendsPage(driver).validateOnSocialBtns();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Superapp || Invite Friends || Navigate to Invite Friends || IOS View || ASA-17807",
                    "Error on Verify Superapp || Invite Friends || Navigate to Invite Friends || IOS View || ASA-17807: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
