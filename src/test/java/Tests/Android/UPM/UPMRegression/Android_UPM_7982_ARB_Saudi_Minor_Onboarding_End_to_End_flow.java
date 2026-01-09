package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class Android_UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow extends BaseTest {


    @Test(description = "UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow")
    public void UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow";
        try {
            ReportManager.CreateResultFile("Android_UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("Minor_Saudi", "Status", "Minor");
            new OtpPage(driver)
//                    .EnterOTP()
                    .CheckTheMobileNumberAndProceed();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationForMinor()
                    .EnterKYC_PersonalProfile_MailingDetails()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor("NotFamilyOnBoarding")
                    .EnterKYC_RealBeneficiary_GuardianOccupationDetailsMinor()
                    .EnterKYC_RealBeneficiary_GuardianIncomeDetailsMinor()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_FinancialInfo_IncomeDetails_Minor()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMData, "Minor_Saudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummaryMinor()
                    .ConfirmKYCMinorPendingApproval();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow",
                    "Error on Android_UPM_7982_ARB_Saudi_Minor_Onboarding_End_to_End_flow: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
