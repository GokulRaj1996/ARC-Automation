package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;
public class IOS_UPM_6545_ARB_Saudi_Minor_Onboarding_E2E extends BaseTest {


    @Test(description = "IOS_UPM_6545_ARB_Saudi_Minor_Onboarding_E2E")
    public void IOS_UPM_6545_ARB_Saudi_Minor_Onboarding_E2E() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_6545_ARB_Saudi_Minor_Onboarding_E2E";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6545_ARB_Saudi_Minor_Onboarding_E2E", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumber(FullPathUPMDataIOS, "Minor_Saudi", "Status", "Minor");
            new OtpPage(driver).clickConfirmMinor_btn();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationForMinor()
                    .EnterKYC_PersonalProfile_MailingDetails()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor()
                    .EnterKYC_RealBeneficiary_GuardianOccupationDetailsMinor()
                    .EnterKYC_RealBeneficiary_GuardianIncomeDetailsMinor()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_FinancialInfo_IncomeDetails_Minor()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
                    .ConfirmKYC();
            StoreValue(FullPathUPMDataIOS, "Minor_Saudi", "Status", ID_UPM);
            new KYCPage(driver).ConfirmKYCSummary()
                    .ConfirmKYCMinorPendingApproval();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6544_ARB_Saudi_Minor_Onboarding_End2End_flow",
                    "Error on UPM_6544_ARB_Saudi_Minor_Onboarding_End2End_flow: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
