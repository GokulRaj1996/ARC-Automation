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
public class IOS_UPM_6543_6551_6563_6589_6569_6584_6578_NonARB_NonSaudi_Onboarding_E2E extends BaseTest {
    @Test(description = "UPM-6542 NON-ARB onboarding End-to-end flow", priority = 1)
    public void UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow() {
        String scriptname = "UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS,"NonARB_NonSaudi", "Status", "Adult");
//            Otp.EnterOTP().CheckTheMobileNumberAndProceed();
            new OtpPage(driver).WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi()
//                    .EnterKYC_PersonalProfile_MailingDetails()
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
            StoreValue(FullPathUPMDataIOS, "NonARB_NonSaudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .verifyOnCreateAccountScreen();
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi").ClickGoToLogin();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow",
                    "Error on UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    @Test(description = "UPM_6551_NonARBNonSaudi_CreateAccount", priority = 2,dependsOnMethods = {"UPM_6542_Non_ARB_Non_Saudi_onboarding_End2End_flow"})
    public void UPM_6551_NonARBNonSaudi_CreateAccount() {
        String scriptname = "UPM_6550_NonARBNonSaudi_CreateAccount";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6551_NonARBNonSaudi_CreateAccount", scriptname);
            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "Non_ARB_Non_Saudi").ClickGoToLogin();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6551_NonARBNonSaudi_CreateAccount",
                    "Error on UPM_6551_NonARBNonSaudi_CreateAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


    @Test(description = "UPM_6563_NonARB_Subscribe_In_LocalBrokerage", priority = 3,dependsOnMethods = {"UPM_6551_NonARBNonSaudi_CreateAccount"})
    public void UPM_6563_NonARB_Subscribe_In_LocalBrokerage() {
        String scriptname = "UPM_6563_NonARB_Subscribe_In_LocalBrokerage";
        try {
            ReportManager.CreateResultFile("UPM_6563_NonARB_Subscribe_In_LocalBrokerage", scriptname);
            Report.ReportManager.clickSkip();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM()
                    .verifyOnPendingStatus()
                    .closeNewPortfolioSheet();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6563_NonARB_Subscribe_In_LocalBrokerage",
                    "Error on UPM_6563_NonARB_Subscribe_In_LocalBrokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(description = "UPM_6589_NonARB_Create_Additional_LB_Portfolio", priority = 4,dependsOnMethods = {"UPM_6551_NonARBNonSaudi_CreateAccount"})
    public void UPM_6589_NonARB_Create_Additional_LB_Portfolio() {
        String scriptname = "UPM_6589_NonARB_Create_Additional_LB_Portfolio";
        try {
            ReportManager.CreateResultFile("UPM_6589_NonARB_Create_Additional_LB_Portfolio", scriptname);
            Report.ReportManager.clickSkip();
            new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM()
                    .selectSaudiMarketOption()
                    .verifyOnFeedBackSheetMsg("The new portfolio has been created successfully.");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6589_NonARB_Create_Additional_LB_Portfolio",
                    "Error on UPM_6589_NonARB_Create_Additional_LB_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


    @Test(description = "UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds", priority = 5,dependsOnMethods = {"UPM_6551_NonARBNonSaudi_CreateAccount"})
    public void UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds() {
        String scriptname = "UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds";
        try {
            ReportManager.CreateResultFile("UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds", scriptname);
            Report.ReportManager.clickSkip();
            new SaudiPortfolioPage(driver).checkOnSelectMarketSheet();
//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .subscribeToInvest();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (
                Exception e) {
            ReportManager.LogResult("micFail", "UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds",
                    "Error on UPM_6569_NonARBNonSaudi_Subscribe_in_InvestmentFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6584_NonARBNonSaudi_Create_Additional_Portfolio", priority = 6,dependsOnMethods = {"UPM_6551_NonARBNonSaudi_CreateAccount"})
    public void UPM_6584_NonARBNonSaudi_Create_Additional_MF_Portfolio() {
        String scriptname = "UPM_6584_NonARBNonSaudi_Create_Additional_Portfolio";
        try {
            ReportManager.CreateResultFile("UPM_6584_NonARBNonSaudi_Create_Additional_Portfolio", scriptname);
            Report.ReportManager.clickSkip();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMySaudiPortfolios();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .clickOnInvestFundsOption()
                    .createAddtionalPortfolio();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (
                Exception e) {
            ReportManager.LogResult("micFail", "UPM_6584_NonARBNonSaudi_Create_Additional_Portfolio",
                    "Error on UPM_6584_NonARBNonSaudi_Create_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage", priority = 7, dependsOnMethods = {"UPM_6551_NonARBNonSaudi_CreateAccount"})
    public void UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage() {
        String scriptname = "UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage", scriptname);
            new InternationalBrokeragePage(driver).SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage",
                    "Error on UPM_6578_NonARBNonSaudi_Subscribe_in_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}

