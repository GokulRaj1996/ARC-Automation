package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MyGifts;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29207_AM_Claim_Gift extends BaseTest {

    @Test(description = "IOS_ASA_29207_AM_Claim_Gift")
    public void claimGift() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29207_AM_Claim_Gift", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGiftBtn();
            new MyGifts(driver)
                    .clickOnReceivedGiftsTab()
                    .clickOnClaimBtn()
                    .selectPortfolio(0)
                    .clickOnConfirmPortfolioBtn()
                    .clickOnAcknowledgeBtn()
                    .verifyFeedbackTitle("The gift was successfully claimed")
                    .clickOnDoneBtn()
                    .verifyGiftStatus("active");
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            // Back to home
//            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29207_AM_Claim_Gift",
                    "Error on IOS_ASA_29207_AM_Claim_Gift: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
