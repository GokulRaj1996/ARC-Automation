package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class Android_UPM_6542_6550_6562_6588_6567_6583_6577_Non_ARB_Non_Saudi_onboarding_E2E_Pending_Approval extends BaseTest {
    @Test(description = "UPM-6542 NON-ARB onboarding End-to-end flow",priority = 1)
    public void UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow() {
        upmProduct_flag = true;
        String scriptName = "Android_UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow";
        try {
            ReportManager.CreateResultFile("Android_UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber("NonARB_NonSaudi", "Status", "Adult");
//            Otp.EnterOTP().CheckTheMobileNumberAndProceed();
            new OtpPage(driver).WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonSaudi()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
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
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi").ClickGoToLogin();
//            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow",
                    "Error on Android_UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    @Test(description = "UPM_6550_NonARBNonSaudi_CreateAccount",dependsOnMethods = {"UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow"},priority = 2)
    public void UPM_6550_NonARBNonSaudi_CreateAccount() {
        String scriptName = "Android_UPM_6550_NonARBNonSaudi_CreateAccount";
        try {
            ReportManager.CreateResultFile("Android_UPM_6550_NonARBNonSaudi_CreateAccount", scriptName);
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi")
                    .ClickGoToLogin();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6550_NonARBNonSaudi_CreateAccount",
                    "Error on Android_UPM_6550_NonARBNonSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


    @Test(description = "UPM_6562_NonARB_Subscribe_In_LocalBrokerage", dependsOnMethods = {"UPM_6550_NonARBNonSaudi_CreateAccount"},priority = 3)
    public void UPM_6562_NonARB_Subscribe_In_LocalBrokerage() {
        String scriptName = "Android_UPM_6562_NonARB_Subscribe_In_LocalBrokerage";
        try {
            ReportManager.CreateResultFile("Android_UPM_6562_NonARB_Subscribe_In_LocalBrokerage", scriptName);
//            Report.ReportManager.clickSkip();
            new SaudiMarketPage(driver).CheckAutoSubscribeInSaudiMarket();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            driver.getDriver().navigate().back();
            ReportManager.LogResult("micFail", "Android_UPM_6562_NonARB_Subscribe_In_LocalBrokerage",
                    "Error on Android_UPM_6562_NonARB_Subscribe_In_LocalBrokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6588_NonARB_Create_Additional_LB_Portfolio", dependsOnMethods = {"UPM_6562_NonARB_Subscribe_In_LocalBrokerage"},priority = 4)
    public void UPM_6588_NonARB_Create_Additional_LB_Portfolio() {
        String scriptName = "Android_UPM_6588_NonARB_Create_Additional_LB_Portfolio";
        try {
            ReportManager.CreateResultFile("Android_UPM_6588_NonARB_Create_Additional_LB_Portfolio", scriptName);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new SaudiMarketPage(driver).CreateAdditionalPortfolioInSaudiMarket("Fresh");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6588_NonARB_Create_Additional_LB_Portfolio",
                    "Error on Android_UPM_6588_NonARB_Create_Additional_LB_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


    @Test(description = "UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds", dependsOnMethods = {"UPM_6550_NonARBNonSaudi_CreateAccount"},priority = 5)
    public void UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds() {
        String scriptName = "Android_UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds";
        try {
            ReportManager.CreateResultFile("Android_UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds", scriptName);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new InvestmentFundsPage(driver).SubscribeInInvestmentFunds();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (
                Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds",
                    "Error on Android_UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6583_NonARBNonSaudi_Create_Additional_Portfolio", priority = 6 , dependsOnMethods = {"UPM_6567_NonARBNonSaudi_Subscribe_in_InvestmentFunds"})
    public void UPM_6583_NonARBNonSaudi_Create_Additional_Portfolio() {
        String scriptName = "Android_UPM_6583_NonARBNonSaudi_Create_Additional_MF_Portfolio";
        try {
            ReportManager.CreateResultFile("Android_UPM_6583_NonARBNonSaudi_Create_Additional_MF_Portfolio", scriptName);
//            Report.ReportManager.clickSkip();
            new Common(driver).BackToHome();
            new InvestmentFundsPage(driver).CreatePortfolioInInvestmentFunds();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (
                Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6583_NonARBNonSaudi_Create_Additional_MF_Portfolio",
                    "Error on Android_UPM_6583_NonARBNonSaudi_Create_Additional_MF_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage", dependsOnMethods = {"UPM_6550_NonARBNonSaudi_CreateAccount"},priority = 7)
    public void UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage() {
        upmProduct_flag = true;
        String scriptName = "Android_UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage";

        try {
            ReportManager.CreateResultFile("Android_UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage", scriptName);
            new Common(driver).BackToHome();
            new InternationalBrokeragePage(driver).SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
            new Common(driver).BackToHome();
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage",
                    "Error on Android_UPM_6577_NonARBNonSaudi_Subscribe_in_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}

