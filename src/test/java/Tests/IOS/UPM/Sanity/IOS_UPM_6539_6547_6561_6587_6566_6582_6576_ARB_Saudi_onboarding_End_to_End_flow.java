package Tests.IOS.UPM.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.Superapp.IOS.SaudiPortfolioPage;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;


public class IOS_UPM_6539_6547_6561_6587_6566_6582_6576_ARB_Saudi_onboarding_End_to_End_flow extends BaseTest {
//    String scriptname = this.getClass().getMethod();
    ReportManager reportManager;
    @Test(description = "UPM_6539_ARB_Saudi_onboarding_End2End_flow & Create Account", priority = 1,enabled = true)
    public void UPM_6539_ARB_Saudi_onboarding_End2End_flow() {
        String scriptname = "UPM_6539_ARB_Saudi_onboarding_End2End_flow";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6539_ARB_Saudi_onboarding_End2End_flow", scriptname);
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
                    .verifyOnCreateAccountScreen();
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

    @Test(description = "UPM_6547_ARBSaudi_CreateAccount", priority = 2,dependsOnMethods = {"UPM_6539_ARB_Saudi_onboarding_End2End_flow"})
    public void UPM_6547_ARBSaudi_CreateAccount() {
        String scriptname = "UPM_6547_ARBSaudi_CreateAccount";
        upmProduct_flag = true;

        try {
            ReportManager.CreateResultFile("UPM_6547_ARBSaudi_CreateAccount", scriptname);
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARBSaudi")
                    .ClickGoToLogin();
            Report.ReportManager.closeSurvey();
            Report.ReportManager.clickSkip();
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
        String scriptname = "UPM_6561_ARB_Subscribe_In_LocalBrokerage";
        upmProduct_flag = true;
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("UPM_6561_ARB_Subscribe_In_LocalBrokerage", scriptname);
//            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("autoo248").enterPassword("Target@123")
//                    .clickLogin();
            ReportManager.clickSkip();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM()
                    .verifyOnPendingStatus()
                    .closeNewPortfolioSheet();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6561_ARB_Subscribe_In_LocalBrokerage",
                    "Error on UPM_6561_ARB_Subscribe_In_LocalBrokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6587_ARB_Create_Additional_LB_Portfolio", priority = 4,enabled = true,dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"})
    public void UPM_6587_ARB_Create_Additional_LB_Portfolio() {
        String scriptname = "UPM_6587_ARB_Create_Additional_LB_Portfolio";
        upmProduct_flag = true;
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("UPM_6587_ARB_Create_Additional_LB_Portfolio", scriptname);
            Report.ReportManager.clickSkip();
            new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM()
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
    @Test(description = "UPM_6566_ARB_Subscribe_In_InvestmentFunds", priority = 5,dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"})
    public void UPM_6566_ARB_Subscribe_In_InvestmentFunds() {
        String scriptname = "UPM_6566_ARB_Subscribe_In_InvestmentFunds";
        upmProduct_flag = true;
        reportManager = new ReportManager(driver);
        try {
            reportManager.clickSkip();
            ReportManager.CreateResultFile("UPM_6566_ARB_Subscribe_In_InvestmentFunds", scriptname);
            new SaudiPortfolioPage(driver).checkOnSelectMarketSheet();
//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .subscribeToInvest();
            ///// verify on success message TO DO
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6566_ARB_Subscribe_In_InvestmentFunds",
                    "Error on UPM_6566_ARB_Subscribe_In_InvestmentFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio", priority = 6,dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"})
    public void UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio() {
        String scriptname = "UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio";
        upmProduct_flag = true;
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("UPM_6582_ARBSaudi_Open_MF_Additional_Portfolio", scriptname);
            Report.ReportManager.clickSkip();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMySaudiPortfolios();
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

    @Test(description = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage", priority = 7,dependsOnMethods = {"UPM_6547_ARBSaudi_CreateAccount"})
    public void UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage() {
        String scriptname = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage";
        reportManager = new ReportManager(driver);
        upmProduct_flag = true;
        try {
            reportManager.clickSkip();
            ReportManager.CreateResultFile("UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage", scriptname);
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

