package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality extends BaseTest {

    @Test(description = "IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality")
    public void UPM_6571_NonARB_NonSaudi_ValidateGeneric_ButtonFunctionality() {
        String scriptname = "IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("2912711930", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//                    .WaitToPassNafathPage();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi();
            new Common(driver).clicOnBack().clicOnBack().ValidateUserMovedToScr("Personal information");
            new KYCPage(driver).clickOnProceed_PersonalInformation();
            new Common(driver).validateUserProceedToMailingDetails()
                    .clicOnXMark().clicOnYesExitBtn().validateOnAuthenticationText();
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality",
                    "Error on IOS_UPM_6571_NonARB_NonSaudi_ValidateGenericButtonFunctionality: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
