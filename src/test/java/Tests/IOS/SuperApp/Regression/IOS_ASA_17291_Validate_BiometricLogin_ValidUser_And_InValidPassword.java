package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17291_Validate_BiometricLogin_ValidUser_And_InValidPassword extends BaseTest {
//    ReportManager ReportManager;
    @Test(description = "IOS_ASA_17291_Validate_BiometricLogin_ValidUser_And_InValidPassword")
    public void Validate_BiometricLogin_ValidUser_And_InValidPassword() throws Exception {
//        ReportManager=new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("IOS_ASA_17291_ValidUser_And_InValidPassword", scriptName);
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases()
                    .enterUsername("TestAuto301")
                    .enterPassword("Target@852","N")
                    .clickActivateBiometricsIOS()
                    .clickOK();
                   // .validateNegativeCases()
                   // .validateBioInvalideNinPassMssg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17291_ValidUser_And_InValidPassword"
                    , "Error on IOS_ASA_17291_ValidUser_And_InValidPassword: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}