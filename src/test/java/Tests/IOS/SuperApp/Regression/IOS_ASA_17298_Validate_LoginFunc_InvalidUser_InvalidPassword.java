package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17298_Validate_LoginFunc_InvalidUser_InvalidPassword extends BaseTest {

    @Test(description = "IOS_ASA_17298_Validate_LoginFunc_InvalidUser_InvalidPassword")
    public void Validate_LoginFunc_InvalidUser_InvalidPassword() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17298_Validate_LoginFunc_InvalidUser_InvalidPassword", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases()
                    //invalid username and invalid password
                    .enterUsername("TestAutoo301")
                    .enterPassword("Target@963")
                    .clickLoginBtn()
                    .validateBioInvalideNinPassMssg()
                    //invalid username and valid password
                    .enterUsername("TestAutoo301")
                    .enterPassword("Aa123123")
                    .clickLoginBtn()
                    .validateBioInvalideNinPassMssg()
                    //valid username and invalid password
                    .enterUsername("abo3amer")
                    .enterPassword("ASD123")
                    .clickLoginBtn()
                    .validateBioInvalideNinPassMssg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17298_Validate_LoginFunc_InvalidUser_InvalidPassword"
                    , "Error ON IOS_ASA_17298_Validate_LoginFunc_InvalidUser_InvalidPassword: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}