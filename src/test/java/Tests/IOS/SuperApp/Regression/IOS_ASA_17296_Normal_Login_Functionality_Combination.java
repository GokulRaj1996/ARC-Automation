package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17296_Normal_Login_Functionality_Combination extends BaseTest {
//    ReportManager ReportManager;
    @Test(description = "IOS_ASA_17296_Normal_Login_Functionality_Combination")
    public void Normal_Login_Functionality_Combination() {
        upmProduct_flag = true;
        String scriptName = this.getClass().getSimpleName();
        try {
           Report.ReportManager.CreateResultFile("IOS_ASA_17296_Normal_Login_Functionality_Combination", scriptName);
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
                    .validateBioInvalideNinPassMssg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17296_Normal_Login_Functionality_Combination"
                    , "Error : IOS_ASA_17296_Normal_Login_Functionality_Combination" + e.getMessage());
            e.printStackTrace();
        }
    }
}