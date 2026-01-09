package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.PersonalInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class IOS_UPM_7228_ARB_Change_Mobile_number extends BaseTest {

    ReportManager ReportManager;
    PersonalInformationPage personalInformation;

    @Test(description = "IOS_UPM_7228_ARB_Change_Mobile_number")
    public void IOS_UPM_7228_ARB_Change_Mobile_number() {
        upmProduct_flag = true;
        personalInformation = new PersonalInformationPage(driver);
        String scriptName = "IOS_UPM_7228_ARB_Change_Mobile_number";

        try {
            Report.ReportManager.CreateResultFile("IOS_UPM_7228_ARB_Change_Mobile_number", scriptName);
//            Report.ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("auto10")
                    .enterPasswordUpm("Target@9090").clickLoginUpm();
            ReportManager.clickSkip();
            personalInformation.changeMobileNumber();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7228_ARB_Change_Mobile_number",
                    "Error on IOS_UPM_7228_ARB_Change_Mobile_number: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
