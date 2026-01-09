package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class Android_UPM_6540_6548_ARB_NonSaudi_onboarding_End_to_End_flow extends BaseTest {


    @Test(description = "UPM-6540 ARB [NON Saudi] onboarding End-to- End flow And ")
    public void UPM_6540_ARB_NonSaudi_Onboarding() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6540_ARB_NonSaudi_Onboarding";
        try {
            ReportManager.CreateResultFile("Android_UPM_6540_ARB_NonSaudi_Onboarding", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("NonSaudi_ARB", "Status", "Adult");
            new OtpPage(driver)
//                    .EnterOTP()
                    .CheckTheMobileNumberAndProceed();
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
            new KYCPage(driver).ConfirmKYCSummary();

//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB").ClickGoToLogin();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6540_ARB_NonSaudi_Onboarding",
                    "Error on Android_UPM_6540_ARB_NonSaudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6548_ARBNonSaudi_CreateAccount", priority = 2 , dependsOnMethods = {"UPM_6540_ARB_NonSaudi_Onboarding"})
    public void UPM_6548_ARBNonSaudi_CreateAccount() {
        String scriptname = "Android_UPM_6548_ARBNonSaudi_CreateAccount";
        try {
            ReportManager.CreateResultFile("Android_UPM_6548_ARBNonSaudi_CreateAccount", scriptname);
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB").ClickGoToLogin();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6548_ARBNonSaudi_CreateAccount",
                    "Error on Android_UPM_6548_ARBNonSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}

