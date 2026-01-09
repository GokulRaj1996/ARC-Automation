package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr extends BaseTest {

    @Test(description = "7995_NonARB_NonSaudi_ValidateEditAction")
    public void UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr";
        try {
            ReportManager.CreateResultFile("Android_UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("2470095379", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//                    .WaitToPassNafathPage();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonSaudi()
//                    .EnterKYC_PersonalProfile_MailingDetails()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
//                    .EnterKYC_PersonalProfile_AnotherNationality_NonSaudi()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_BankAccountInfoNonArb()
                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
                    .EnterKYC_FinancialInfo_IncomeDetails()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge();
            new FinalConfirmationPage(driver).clickOnPersonalProfileTab()
                    .clickOnEditBtn("PersonalProfile");
            new Common(driver).ValidateUserMovedToScr("Personal Profile");
            new KYCPage(driver).clickOnProceed_PersonalProfileScr();
            new FinalConfirmationPage(driver).clickOnPersonalProfileTab()
                    .clickOnWorkInformation().clickOnEditBtn("WorkInfo");
            new KYCPage(driver).EnterKYC_PersonalProfile_WorkInfo("Other");
            new Common(driver).ValidateUserMovedToScr("Final Confirmation");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr",
                    "Error on Android_UPM_7995_NonARB_NonSaudi_ValidateEditActionOnSummaryScr: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
