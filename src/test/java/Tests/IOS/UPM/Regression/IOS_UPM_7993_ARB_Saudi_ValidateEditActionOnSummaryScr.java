package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr extends BaseTest {

    @Test(description = "IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr")
    public void UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr() {
        String scriptname = "IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202788616", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
//                    .EnterKYC_PersonalProfile_MailingDetails()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
//                    .EnterKYC_PersonalProfile_AnotherNationality_NonSaudi()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
                    .EnterKYC_FinancialInfo_IncomeDetails()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge();
            new FinalConfirmationPage(driver).clickOnPersonalProfileTab()
                    .clickOnPersonalInfoEditBtn();
//            new Common(driver).ValidateUserMovedToScr("Personal Profile");
            new Common(driver).validateMartialStatusBtn();
            new KYCPage(driver).clickOnProceed_PersonalProfileScr();
            new FinalConfirmationPage(driver).clickOnPersonalProfileTab()
                    .clickOnWorkInformation().clickOnWorkInfoEditBtn();
            new KYCPage(driver).EnterKYC_PersonalProfile_WorkInfo("Other");
//            new Common(driver).ValidateUserMovedToScr("Final Confirmation");
            new Common(driver).validateOnTitleText("Final Confirmation");

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr",
                    "Error on IOS_UPM_7993_ARB_Saudi_ValidateEditActionOnSummaryScr: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
