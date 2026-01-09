package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29211_AM_Send_Gift extends BaseTest {

    @Test(description = "IOS_ASA_29211_AM_Send_Gift")
    public void sendGift() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29211_AM_Send_Gift", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGiftBtn();
            new MyGifts(driver).clickOnSendGiftBtn()
                    .enterRecipientMobileNumber("574639784")
                    .clickOnProceedBtn()
                   // .selectUser(1)
                   // .clickOnSubmit()
                  //  .clickOnProceedBtn()
                  //  .clickOnGiftFundDropDown()
                    .selectFund(0)
                    .selectPortfolio(0)
                    .clickOnPricesOption(0)
                    .clickOnProceedStep2Btn()
                    .enterGiftMessage("test gift")
                    .clickOnConfirmStep3Btn()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .verifyFeedbackTitle("Your gift was sent successfully")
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
            ReportManager.LogResult("micFail", "IOS_ASA_29211_AM_Send_Gift",
                    "Error on IOS_ASA_29211_AM_Send_Gift: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
