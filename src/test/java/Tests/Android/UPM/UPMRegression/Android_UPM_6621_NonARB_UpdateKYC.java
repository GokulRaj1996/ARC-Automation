package Tests.Android.UPM.UPMRegression;

import Pages.Superapp.IOS.LoginPage;
import Pages.UPM.Android.Common;
import Pages.UPM.Android.HomePage;
import Pages.UPM.Android.KYCPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class Android_UPM_6621_NonARB_UpdateKYC extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_6621_NonARB_UpdateKYC", priority = 1)
    public void UPM_7232_NonARB_UpdateKYC() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6621_NonARB_UpdateKYC";
        try {
            ReportManager.CreateResultFile("Android_UPM_6621_NonARB_UpdateKYC", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "NonARB_Expired_KYC");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).enterUsername(ID)
                    .enterPassword("Aa123123");
            new Pages.UPM.Android.LoginPage(driver).clickLoginUPM().enterOTPUPM();
            new HomePage(driver).clickOnUpdateKYC();
            new Common(driver).clickOnOKSomethingWrong();
            new KYCPage(driver).updateKYCFollow("NonARB");
//                    .clickOnCheckDetailsAndUpdate()
//                    .EnterKYC_PersonalProfile_PersonalInformation()
//                    .EnterKYC_PersonalProfile_MailingDetails()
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
            StoreValue(FullPathUPMData, "NonARB_Expired_KYC", "Status", ID);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6621_NonARB_UpdateKYC",
                    "Error on Android_UPM_6621_NonARB_UpdateKYC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

