package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.*;
import Pages.Superapp.IOS.HomePage;
import Pages.UPM.IOS.*;
import Pages.UPM.IOS.InternationalBrokeragePage;
import Pages.UPM.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.time.Duration;

import static Helper.ExcelReader.StoreValue;


public class IOS_UPM_6539_6547_6561_6587_6566_6582_6576_ARB_Saudi_onboarding_E2E_Pending_Approval extends BaseTest {
    @Test(description = "UPM_6539_ARB_Saudi_onboarding_End2End_flow & Create Account",priority = 1)
    public void UPM_6539_ARB_Saudi_onboarding_End2End_flow() {
        String scriptName = "UPM_6539_ARB_Saudi_onboarding_End2End_flow";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6539_ARB_Saudi_onboarding_End2End_flow", scriptName);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS,"ARBSaudi", "Status", "Adult");
//            new OtpPage(driver).EnterOTP();
            System.out.println("after outer OTP");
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
            StoreValue(FullPathUPMDataIOS, "ARBSaudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnPendingApproval();
            BaseTest.executionStatus = "Success";

//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "UPM_6539_ARB_Saudi_onboarding_End2End_flow",
                    "Error on UPM_6539_ARB_Saudi_onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6547_ARBSaudi_CreateAccount", dependsOnMethods = {"UPM_6539_ARB_Saudi_onboarding_End2End_flow"},priority = 2)
    public void UPM_6547_ARBSaudi_CreateAccount() {
        String scriptName = "UPM_6547_ARBSaudi_CreateAccount";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6547_ARBSaudi_CreateAccount", scriptName);
            new LoginPage(driver).createAccount();
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARBSaudi")
                    .ClickGoToLogin();
            ReportManager.clickSkip();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6547_ARBSaudi_CreateAccount",
                    "Error on UPM_6547_ARBSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6561_ARB_Subscribe_In_LocalBrokerage", priority = 3,dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"})
    public void UPM_6561_ARB_Subscribe_In_LocalBrokerage() {
        String scriptName = "UPM_6561_ARB_Subscribe_In_LocalBrokerage";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6561_ARB_Subscribe_In_LocalBrokerage", scriptName);
//            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("autoo248").enterPassword("Target@123")
//                    .clickLogin();
            ReportManager.clickSkip();
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM();
            new SaudiPortfolioPage(driver)
                    .verifyOnLBSubscribe()
                    .closeNewPortfolioSheet();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6561_ARB_Subscribe_In_LocalBrokerage",
                    "Error on UPM_6561_ARB_Subscribe_In_LocalBrokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6587_ARB_Create_Additional_LB_Portfolio",dependsOnMethods = {"UPM_6561_ARB_Subscribe_In_LocalBrokerage"},priority = 4)
    public void UPM_6587_ARB_Create_Additional_LB_Portfolio() {
        String scriptName = "UPM_6587_ARB_Create_Additional_LB_Portfolio";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6587_ARB_Create_Additional_LB_Portfolio", scriptName);
            ReportManager.clickSkip();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM();
            new SaudiPortfolioPage(driver)
                    .selectSaudiMarketOption()
                    .verifyOnFeedBackSheetMsg("The new portfolio has been created successfully.");
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6587_ARB_Create_Additional_LB_Portfolio",
                    "Error on UPM_6587_ARB_Create_Additional_LB_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6566_ARB_Subscribe_In_InvestmentFunds", dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"},priority = 5)
    public void UPM_6566_ARB_Subscribe_In_InvestmentFunds() {
        String scriptName = "UPM_6566_ARB_Subscribe_In_InvestmentFunds";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6566_ARB_Subscribe_In_InvestmentFunds", scriptName);
            new SaudiPortfolioPage(driver).checkOnSelectMarketSheet();
//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .subscribeToInvest();
            new TopBar(driver).clickOnBackBtn();
            ///// verify on success message TO DO
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6566_ARB_Subscribe_In_InvestmentFunds",
                    "Error on UPM_6566_ARB_Subscribe_In_InvestmentFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio",dependsOnMethods = {"UPM_6566_ARB_Subscribe_In_InvestmentFunds"},priority = 6)
    public void UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio() {
        String scriptName = "UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio", scriptName);
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .clickOnInvestFundsOption()
                    .createAddtionalPortfolio();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio",
                    "Error on UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage",dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"},priority = 7)
    public void UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage() {
        String scriptName = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage";
        upmProduct_flag = true;
        try {
            ReportManager.clickSkip();
            ReportManager.CreateResultFile("UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage", scriptName);
            new InternationalBrokeragePage(driver).SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage",
                    "Error on UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}

