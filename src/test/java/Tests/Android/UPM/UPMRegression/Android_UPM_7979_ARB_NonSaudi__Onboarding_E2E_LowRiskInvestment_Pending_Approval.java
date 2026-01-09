package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class Android_UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment_Pending_Approval extends BaseTest {


    @Test(description = "UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment")
    public void UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment() {
        upmProduct_flag = true;
        String scriptName ="Android_UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment";
        try {
            ReportManager.CreateResultFile("Android_UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("NonSaudi_ARB", "Status", "Adult");
//            new OtpPage(driver)
//                    .EnterOTP()
//                    .CheckTheMobileNumberAndProceed();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonSaudi()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
                    .EnterKYC_FinancialInfo_IncomeDetails()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMData, "NonSaudi_ARB", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnPendingApproval();
            new LoginPage(driver).createAccount();
            new  CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB").ClickGoToLogin();
//            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment",
                    "Error on Android_UPM_7979_ARB_NonSaudi__Onboarding_E2E_LowRiskInvestment: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
