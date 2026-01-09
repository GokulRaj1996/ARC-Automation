package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17254_Validate_BiometricLogin_InValidUser_And_InValidPassword extends BaseTest {

    @Test(description = "IOS_ASA_17254_Validate_BiometricLogin_InValidUser_And_InValidPassword")
    public void BiometricLogin() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17254_Validate_BiometricLogin_InValidUser_And_InValidPassword", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases().hideMarketStatus()
                    .enterUsername("TestAutoo301")
                    .enterPassword("Target@963","N").clickActivateBiometricsIOS().passActivateBiometrics()
                    .validateNegativeCases().validateBioInvalideNinPassMssg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17254_Validate_BiometricLogin_InValidUser_And_InValidPassword"
                    , "Error on IOS_ASA_17254_Validate_BiometricLogin_InValidUser_And_InValidPassword: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}