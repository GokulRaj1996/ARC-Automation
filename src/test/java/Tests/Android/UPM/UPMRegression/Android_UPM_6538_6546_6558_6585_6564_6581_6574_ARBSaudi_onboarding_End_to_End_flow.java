package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class Android_UPM_6538_6546_6558_6585_6564_6581_6574_ARBSaudi_onboarding_End_to_End_flow extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "UPM-6538 ARB [Saudi] onboarding End-to-End flow & Create Account", priority = 1)
    public void UPM_6538_ARB_Saudi_onboarding_End2End_flow() {
        upmProduct_flag = true;

        String scriptname = "Android_UPM_6538_ARB_Saudi_onboarding_End2End_flow";
        try {
            ReportManager.CreateResultFile("Android_UPM_6538_ARB_Saudi_onboarding_End2End_flow", scriptname);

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
            new KYCPage(driver).ConfirmKYCSummary();
//            BaseTest.executionStatus = "Success";
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6538_ARB_Saudi_onboarding_End2End_flow",
                    "Error on Android_UPM_6538_ARB_Saudi_onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6546_ARBSaudi_CreateAccount", priority = 2 , dependsOnMethods = {"UPM_6538_ARB_Saudi_onboarding_End2End_flow"})
    public void UPM_6546_ARBSaudi_CreateAccount() {
        String scriptname = "Android_UPM_6546_ARBSaudi_CreateAccount";
        try {
            ReportManager.CreateResultFile("Android_UPM_6546_ARBSaudi_CreateAccount", scriptname);
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi")
                    .ClickGoToLogin();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6546_ARBSaudi_CreateAccount",
                    "Error on Android_UPM_6546_ARBSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }



    }

    @Test(description = "UPM_6558_ARB_Subscribe_In_LocalBrokerage", priority = 3 , dependsOnMethods = {"UPM_6538_ARB_Saudi_onboarding_End2End_flow","UPM_6546_ARBSaudi_CreateAccount"})
    public void UPM_6558_ARB_Subscribe_In_LocalBrokerage() {
        String scriptname = "Android_UPM_6558_ARB_Subscribe_In_LocalBrokerage";
        try {
            ReportManager.CreateResultFile("Android_UPM_6558_ARB_Subscribe_In_LocalBrokerage", scriptname);
//            Report.ReportManager.clickSkip();
            new SaudiMarketPage(driver).CheckAutoSubscribeInSaudiMarket();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6558_ARB_Subscribe_In_LocalBrokerage",
                    "Error on Android_UPM_6558_ARB_Subscribe_In_LocalBrokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6585_ARB_Create_Additional_LB_Portfolio", priority = 4 , dependsOnMethods = {"UPM_6538_ARB_Saudi_onboarding_End2End_flow","UPM_6546_ARBSaudi_CreateAccount"})
    public void UPM_6585_ARB_Create_Additional_LB_Portfolio() {
        String scriptname = "Android_UPM_6585_ARB_Create_Additional_LB_Portfolio";
        try {
            ReportManager.CreateResultFile("Android_UPM_6585_ARB_Create_Additional_LB_Portfolio", scriptname);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new SaudiMarketPage(driver).CreateAdditionalPortfolioInSaudiMarket("Fresh");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            driver.getDriver().navigate().back();
            ReportManager.LogResult("micFail", "Android_UPM_6585_ARB_Create_Additional_LB_Portfolio",
                    "Error on Android_UPM_6585_ARB_Create_Additional_LB_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


    @Test(description = "UPM_6564_ARB_Subscribe_In_InvestmentFunds", priority = 5 , dependsOnMethods = {"UPM_6538_ARB_Saudi_onboarding_End2End_flow","UPM_6546_ARBSaudi_CreateAccount"})
    public void UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds() {
        String scriptname = "Android_UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds";
        try {
            ReportManager.CreateResultFile("Android_UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds", scriptname);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new InvestmentFundsPage(driver).SubscribeInInvestmentFunds();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds",
                    "Error on Android_UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "6581_ARBSaudi_Open_MF_Additional_Portfolio", priority = 6 , dependsOnMethods = {"UPM_6564_ARBSaudi_Subscribe_In_InvestmentFunds"})
    public void UPM_6581_ARBSaudi_Open_MF_Additional_Portfolio() {
        String scriptname = "Android_UPM_6581_ARBSaudi_Open_MF_Additional_Portfolio";
        try {
            ReportManager.CreateResultFile("Android_UPM_6581_ARBSaudi_Open_MF_Additional_Portfolio", scriptname);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new InvestmentFundsPage(driver).CreatePortfolioInInvestmentFunds();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6581_ARBSaudi_Open_MF_Additional_Portfolio",
                    "Error on Android_UPM_6581_ARBSaudi_Open_MF_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage", priority = 7 , dependsOnMethods = {"UPM_6538_ARB_Saudi_onboarding_End2End_flow","UPM_6546_ARBSaudi_CreateAccount"})
    public void UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage";
        try {
            ReportManager.CreateResultFile("Android_UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage", scriptname);
            new Common(driver).BackToHome();
            new InternationalBrokeragePage(driver).SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
            new Common(driver).BackToHome();
//            new HomePage(driver).Logout();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage",
                    "Error on Android_UPM_6574_ARBSaudi_Subscribe_in_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}

