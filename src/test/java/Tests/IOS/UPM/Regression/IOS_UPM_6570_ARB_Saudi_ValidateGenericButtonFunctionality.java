package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


public class IOS_UPM_6570_ARB_Saudi_ValidateGenericButtonFunctionality extends BaseTest {

    @Test(description = "UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality")
    public void UPM_6570_ARB_Saudi_ValidateGenericButtonFunctionality() {
        String scriptname = "IOS_UPM_6570_ARB_Saudi_ValidateGenericButtonFunctionality";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_6570_ARB_Saudi_ValidateGenericButtonFunctionality", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202788566", "574639760")
                    .clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//                    .WaitToPassNafathPage();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi();
            new Common(driver).clicOnBack().clicOnBack().ValidateUserMovedToScr("Personal information");
            new KYCPage(driver).clickOnProceed_PersonalInformation();
            new Common(driver).validateUserProceedToMailingDetails()
                    .clicOnXMark().clicOnYesExitBtn().validateOnAuthenticationText();
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality",
                    "Error on Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
