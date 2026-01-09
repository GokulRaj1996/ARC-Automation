package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class Android_UPM_6556_6580_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment_Pending_Approval extends BaseTest {

    @Test(description = "UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment",priority = 1)
    public void UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment () {
        upmProduct_flag = true;
        String scriptName = "Android_UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ";
        try {
            ReportManager.CreateResultFile("Android_UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
//            Authentication.EnterNidAndMobileNumber(ID, MobileNumber).clickonConfirmBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("NonARB_NonSaudi", "Status", "Adult");
//          new  OtpPage(driver)
//                  .EnterOTP()
//                  .CheckTheMobileNumberAndProceed();
            new OtpPage(driver).WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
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
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMData, "NonARB_NonSaudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnPendingApproval();
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi").ClickGoToLogin();
//            Report.ReportManager.clickSkip();
//            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment ",
                    "Error on Android_UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment : /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "Android_UPM_6580_NonARB_Open_MF_Additional_Portfolio", dependsOnMethods = {"UPM_6556_Non_ARB_Non_Saudi_onboarding_E2E_LowRiskInvestment"},priority = 2)
    public void UPM_6580_NonARB_Open_MF_Additional_Portfolio() {
        String scriptname = "Android_UPM_6580_NonARB_Open_MF_Additional_Portfolio";
        try {
            ReportManager.CreateResultFile("Android_UPM_6580_NonARB_Open_MF_Additional_Portfolio", scriptname);
//            Report.ReportManager.clickSkip();

            new InvestmentFundsPage(driver).SubscribeInInvestmentFunds();
            new InvestmentFundsPage(driver).CreatePortfolioInInvestmentFunds();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6580_NonARB_Open_MF_Additional_Portfolio",
                    "Error on Android_UPM_6580_NonARB_Open_MF_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}
