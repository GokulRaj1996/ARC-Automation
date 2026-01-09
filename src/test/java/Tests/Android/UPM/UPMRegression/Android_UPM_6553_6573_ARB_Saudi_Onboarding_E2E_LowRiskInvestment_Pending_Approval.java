package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment_Pending_Approval extends BaseTest {

    @Test(description = "Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment",priority = 1)
    public void UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment() {
        upmProduct_flag = true;
        String scriptName = "Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment";
        try {
            ReportManager.CreateResultFile("Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment", scriptName);

//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("Saudi_ARB", "Status", "Adult");
//            new OtpPage(driver)
//                    .EnterOTP()
//                    .CheckTheMobileNumberAndProceed();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
                    .EnterKYC_FinancialInfo_IncomeDetails()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMData, "Saudi_ARB", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnPendingApproval();
//            BaseTest.executionStatus = "Success";
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi")
                    .ClickGoToLogin();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment",
                    "Error on Android_UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
        @Test(description = "UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio", dependsOnMethods = {"UPM_6553_6573_ARB_Saudi_Onboarding_E2E_LowRiskInvestment"},priority = 2)
        public void UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio() {
            String scriptName = "Android_UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio";
            try {
                ReportManager.CreateResultFile("Android_UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio", scriptName);
//            Report.ReportManager.clickSkip();

                new InvestmentFundsPage(driver).SubscribeInInvestmentFunds();
                new InvestmentFundsPage(driver).CreatePortfolioInInvestmentFunds();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "Android_UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio",
                        "Error on Android_UPM_6573_ARBSaudi_Open_MF_Additional_Portfolio: /n" + e.getMessage());
                e.printStackTrace();
            }
        }



    }

