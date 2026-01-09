package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA extends BaseTest {

    @Test(description = "IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA ")
    public void UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA() {
        String scriptname = "IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202788640", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//                    .WaitToPassNafathPage();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
//                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .validateUSANationality();
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////

            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA ",
                    "Error on IOS_UPM_7998_ARB_Saudi_ValidateAddAnotherNationalityUSA : /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
