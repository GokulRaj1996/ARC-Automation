package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InviteFriendsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17808_Consolidated_PortfolioDetails extends BaseTest {
    ReportManager reportManager;
    @Test(description = "Superapp || Consolidated Portfolio details || To verify user should navigate to portfolio - IOS View || ASA-17808")
    public void verifyInviteFriends() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Superapp || Consolidated Portfolio details || To verify user should navigate to portfolio - IOS View || ASA-17808", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                            .clickOnExploreSaudiStocksIOS();
            new InviteFriendsPage(driver).validateOnSocialBtns();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Superapp || Consolidated Portfolio details || To verify user should navigate to portfolio - IOS View || ASA-17808",
                    "Error on Verify Superapp || Consolidated Portfolio details || To verify user should navigate to portfolio - IOS View || ASA-17808: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
