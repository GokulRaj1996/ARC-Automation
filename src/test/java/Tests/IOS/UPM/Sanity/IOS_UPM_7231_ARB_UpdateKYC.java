package Tests.IOS.UPM.Sanity;

import Pages.UPM.IOS.Common;
import Pages.UPM.IOS.HomePage;
import Pages.UPM.IOS.KYCPage;
import Pages.UPM.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class IOS_UPM_7231_ARB_UpdateKYC extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_7231_ARB_UpdateKYC", priority = 1)
    public void IOS_UPM_7231_ARB_UpdateKYC() {
        String scriptname = "UPM_7230_ARB_UpdateKYC";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_7231_ARB_UpdateKYC", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMDataIOS, "ARB_Expired_KYC");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
            System.out.println(FullPathUPMDataIOS);
//////////////////////////////////////////////////////////////////////////////////////////
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPasswordUpm("Target@123").clickLoginUpm().enterOTPUPM();
            new HomePage(driver).clickOnUpdateKYC();
            new Common(driver).clickOnOKSomethingWrong();
            new KYCPage(driver).clickOnCheckDetailsAndUpdate()
                    .EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails()
//                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
//                    .EnterKYC_PersonalProfile_WorkInfo("Retired")
                    .clickOnProceedWorkInfo()
                    .EnterKYC_FinancialInfo_IncomeDetails()
                    .EnterKYC_FinancialInformation_FinancialRelations()
                    .EnterKYC_InvestmentInformation_NoInvstYears()
                    .EnterKYC_InvestmentInformation_IdealInvst()
                    .EnterKYC_InvestmentInformation_InvstKnowledge()
//                    .ConfirmKYC()
//                    .ConfirmKYCSummary()
                    .verifyKYCSuccessMssg();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMDataIOS, "ARB_Expired_KYC", "Status", ID);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7231_ARB_UpdateKYC",
                    "Error on IOS_UPM_7231_ARB_UpdateKYC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

