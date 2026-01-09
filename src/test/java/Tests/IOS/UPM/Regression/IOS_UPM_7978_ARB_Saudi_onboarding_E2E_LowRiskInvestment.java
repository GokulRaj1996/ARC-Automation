package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class IOS_UPM_7978_ARB_Saudi_onboarding_E2E_LowRiskInvestment extends BaseTest {
//    String scriptname = this.getClass().getMethod();
    ReportManager reportManager;
    @Test(description = "UPM_7978_ARB_Saudi_onboarding_End2End_flow", priority = 1,enabled = true)
    public void UPM_7978_ARB_Saudi_onboarding_End2End_flow() {
        String scriptname = "UPM_7978_ARB_Saudi_onboarding_End2End_flow";
        upmProduct_flag=true;
        try {
            ReportManager.CreateResultFile("UPM_7978_ARB_Saudi_onboarding_End2End_flow", scriptname);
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
            new KYCPage(driver).ConfirmKYCSummary();
            BaseTest.executionStatus = "Success";

            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi")
                    .ClickGoToLogin();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_7978_ARB_Saudi_onboarding_End2End_flow",
                    "Error on UPM_7978_ARB_Saudi_onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

