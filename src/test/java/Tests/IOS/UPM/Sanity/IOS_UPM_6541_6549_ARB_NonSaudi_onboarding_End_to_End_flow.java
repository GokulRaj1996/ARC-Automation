package Tests.IOS.UPM.Sanity;

import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;
public class IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow extends BaseTest {


    @Test(description = "IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow")
    public void UPM_6541_ARB_NonSaudi_Onboarding() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6541_6549_ARB_NonSaudi_onboarding_End_to_End_flow", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS,"NonSaudi_ARB", "Status", "Adult");
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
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
                    .verifyOnCreateAccountScreen();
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

    @Test(description = "UPM_6549_ARBNonSaudi_CreateAccount", priority = 2,dependsOnMethods = {"UPM_6541_ARB_NonSaudi_Onboarding"})
    public void UPM_6549_ARBNonSaudi_CreateAccount() {
        String scriptname = "UPM_6548_ARBNonSaudi_CreateAccount";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6549_ARBNonSaudi_CreateAccount", scriptname);
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "NonSaudi_ARB").ClickGoToLogin();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6549_ARBNonSaudi_CreateAccount",
                    "Error on UPM_6549_ARBNonSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}

