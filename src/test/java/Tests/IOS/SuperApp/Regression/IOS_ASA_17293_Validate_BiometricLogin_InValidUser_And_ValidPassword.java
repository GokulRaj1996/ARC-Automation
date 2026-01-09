package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17293_Validate_BiometricLogin_InValidUser_And_ValidPassword extends BaseTest {

    @Test(description = "IOS_ASA_17293_Validate_BiometricLogin_InValidUser_And_ValidPassword")
    public void Validate_BiometricLogin_InValidUser_And_ValidPassword() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17293_Validate_BiometricLogin_InValidUser_And_ValidPassword", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases()
                    .enterUsername("TestAutoo301")
                    .enterPassword("Target@123","N").clickActivateBiometricsIOS().passActivateBiometrics()
                    .validateNegativeCases().validateBioInvalideNinPassMssg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17293_Validate_BiometricLogin_InValidUser_And_ValidPassword"
                    , "Error on IOS_ASA_17293_Validate_BiometricLogin_InValidUser_And_ValidPassword: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}