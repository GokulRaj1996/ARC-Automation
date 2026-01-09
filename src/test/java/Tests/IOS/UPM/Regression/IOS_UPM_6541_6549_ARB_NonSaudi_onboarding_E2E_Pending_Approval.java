package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.PopUps;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.time.Duration;

import static Helper.ExcelReader.StoreValue;

public class IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_E2E_Pending_Approval extends BaseTest {


    @Test(description = "IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow",priority = 1)
    public void UPM_6541_ARB_NonSaudi_Onboarding() {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS,"NonSaudi_ARB", "Status", "Adult");
            new OtpPage(driver).WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi()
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
                    .ConfirmKYC()
                    .ConfirmKYCSummary()
                    .verifyOnPendingApproval();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMDataIOS, "NonSaudi_ARB", "Status", ID_UPM);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB").ClickGoToLogin();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow",
                    "Error on IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6549_ARBNonSaudi_CreateAccount",dependsOnMethods = {"UPM_6541_ARB_NonSaudi_Onboarding"},priority = 2)
    public void UPM_6549_ARBNonSaudi_CreateAccount() {
        String scriptName = "UPM_6549_ARBNonSaudi_CreateAccount";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6549_ARBNonSaudi_CreateAccount", scriptName);
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB")
                    .ClickGoToLogin();
            ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).verifyOnHomePage();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6549_ARBNonSaudi_CreateAccount",
                    "Error on UPM_6549_ARBNonSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}

