package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.PersonalInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_UPM_7227_ARB_Change_Mobile_number extends BaseTest {

    ReportManager ReportManager;
    PersonalInformationPage personalInformation;

    @Test(description = "UPM-7227 ARB Change Mobile number [Android]")
    public void UPM_7227_ARB_Change_Mobile_number() {
        upmProduct_flag = true;
        personalInformation = new PersonalInformationPage(driver);
        String scriptName = "Android_UPM_7227_ARB_Change_Mobile_number";

        try {
            Report.ReportManager.CreateResultFile("Android_UPM_7227_ARB_Change_Mobile_number", scriptName);
//            Report.ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("rehab1")
                    .enterPasswordUpm("Target@123")
                    .hideMarketStatus()
                    .clickLoginUpm();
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
