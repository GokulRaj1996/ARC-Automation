package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.PersonalInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_7227_ARB_Change_Mobile_number extends BaseTest {

    ReportManager ReportManager;
    PersonalInformationPage personalInformation;

    @Test(description = "UPM-7227 ARB Change Mobile number [Android]")
    public void UPM_7227_ARB_Change_Mobile_number() {
        upmProduct_flag = true;
        personalInformation = new PersonalInformationPage(driver);
        String scriptname = "Android_UPM_7227_ARB_Change_Mobile_number";

        try {
            Report.ReportManager.CreateResultFile("Android_UPM_7227_ARB_Change_Mobile_number", scriptname);
//            Report.ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("rehab1")
                    .enterPasswordUpm("Target@123").hideMarketStatus().clickLoginUpm()
                    .enterOTPUPM();
            Report.ReportManager.clickSkip();
            personalInformation.changeMobileNumber();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Android_UPM_7227_ARB_Change_Mobile_number",
                    "Error on Android_UPM_7227_ARB_Change_Mobile_number: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
