package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther extends BaseTest {

    @Test(description = "IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther")
    public void UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther() {
        upmProduct_flag = true;
        try {
            String scriptname = "IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther";
            ReportManager.CreateResultFile("IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("2828127518", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_BankAccountInfoNonArb()
                    .EnterKYC_PersonalProfile_WorkInfo("Other");
            new Common(driver).ValidateUserMovedToScr("Income Details");
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther ",
                    "Error on IOS_UPM_6597_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther : /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
