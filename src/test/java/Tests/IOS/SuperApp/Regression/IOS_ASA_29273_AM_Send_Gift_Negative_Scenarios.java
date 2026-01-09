package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MyGifts;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29273_AM_Send_Gift_Negative_Scenarios extends BaseTest {

    @Test(description = "IOS_ASA_29273_AM_Send_Gift_Negative_Scenarios")
    public void sendGift() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29273_AM_Send_Gift_Negative_Scenarios", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGiftBtn();
            new MyGifts(driver).clickOnSendGiftBtn()
                    .enterRecipientMobileNumber("5746397601")
                    .verifyMobileErrorTxt("Please enter a valid mobile number")
                    .enterRecipientMobileNumber("574639760")
                    .clickOnProceedBtn()
                    .selectUser(1)
                    .clickOnSubmit()
                    .clickOnProceedBtn()
                    .enterAmount("9")
                    .verifyAmountErrorTxt("Min. amount 10 SAR. Max amount 5 digits.")
                    .enterAmount("1234567")
                    .verifyAmountErrorTxt("Min. amount 10 SAR. Max amount 5 digits.")
                    .clickOnCloseBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29273_AM_Send_Gift_Negative_Scenarios",
                    "Error on IOS_ASA_29273_AM_Send_Gift_Negative_Scenarios: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
