package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;
public class Android_UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding extends BaseTest {

    @Test(description = "UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding", priority = 1)
    public void UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding() {
        upmProduct_flag = true;
        String scriptname = "UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding";
        try {
            ReportManager.CreateResultFile("Android_UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber")).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().ValidateMobileChangeMssg("We noticed that the provided mobile number is different from the one registered in our system.")
                    .ProceedWithNewMobileNo().ValidateUserProceedToNafathScr();

//            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
//            new LoginPage(driver).clickOpenAccountBtn();
//            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
//            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
//            new AuthenticationPage(driver).EnterNidAndMobileNumber("ARBSaudiNumberChange", "Status", "Adult");
////            new OtpPage(driver)
//////                    .EnterOTP()
////                    .CheckTheMobileNumberAndProceed();
//            StoreValue(FullPathUPMData, "ARBSaudiNumberChange", "Status", ID_UPM);
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
//
//            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonSaudi()
//                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
//                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
//                    .EnterKYC_PersonalProfile_AnotherNationality()
//                    .EnterKYC_PersonalProfile_BankInfo()
//                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
//                    .EnterKYC_FinancialInfo_IncomeDetails()
//                    .EnterKYC_FinancialInformation_FinancialRelations()
//                    .EnterKYC_InvestmentInformation_NoInvstYears()
//                    .EnterKYC_InvestmentInformation_IdealInvst()
//                    .EnterKYC_InvestmentInformation_InvstKnowledge()
//                    .ConfirmKYC()
//                    .ConfirmKYCSummary();
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding",
                    "Error on Android_UPM_6603_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    }

