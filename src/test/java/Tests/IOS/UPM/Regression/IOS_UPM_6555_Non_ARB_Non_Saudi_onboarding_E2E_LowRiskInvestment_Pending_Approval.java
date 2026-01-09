package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.PopUps;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.time.Duration;

import static Helper.ExcelReader.StoreValue;


public class IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment_Pending_Approval extends BaseTest {

    @Test(description = "IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment")
    public void UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment () {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS,"NonARB_NonSaudi", "Status", "Adult");
//          new  OtpPage(driver).CheckTheMobileNumberAndProceed();
            new OtpPage(driver).WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi()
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
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMDataIOS, "NonARB_NonSaudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnPendingApproval();
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi")
                    .ClickGoToLogin();
            ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).verifyOnHomePage();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
//            new HomePage(driver).Logout();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ",
                    "Error on IOS_UPM_6555_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment : /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
