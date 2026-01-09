package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.Common;
import Pages.UPM.Android.HomePage;
import Pages.UPM.Android.KYCPage;
import Pages.UPM.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class Android_UPM_6620_ARB_UpdateKYC extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_6620_ARB_UpdateKYC", priority = 1)
    public void UPM_7230_ARB_UpdateKYC() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6620_ARB_UpdateKYC";
        try {
            ReportManager.CreateResultFile("Android_UPM_6620_ARB_UpdateKYC", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "ARB_Expired_KYC");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPassword("Aa123123");
            new LoginPage(driver).clickLoginUPM().enterOTPUPM();
            new HomePage(driver).clickOnUpdateKYC();
            new Common(driver).clickOnOKSomethingWrong();
            new KYCPage(driver).updateKYCFollow("ARB");
//                    .clickOnCheckDetailsAndUpdate()
//                    .EnterKYC_PersonalProfile_PersonalInformation()
//                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
//                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
//                    .EnterKYC_PersonalProfile_AnotherNationality()
//                    .EnterKYC_PersonalProfile_BankInfo()
//                    .EnterKYC_PersonalProfile_WorkInfo("KYC")
//                    .EnterKYC_FinancialInfo_IncomeDetails()
//                    .EnterKYC_FinancialInformation_FinancialRelations()
//                    .EnterKYC_InvestmentInformation_NoInvstYears()
//                    .EnterKYC_InvestmentInformation_IdealInvst()
//                    .EnterKYC_InvestmentInformation_InvstKnowledge()
//                    .ConfirmKYC()
////                    .ConfirmKYCSummary()
//                    .verifyKYCSuccessMssg();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMData, "ARB_Expired_KYC", "Status", ID);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6620_ARB_UpdateKYC",
                    "Error on Android_UPM_6620_ARB_UpdateKYC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

