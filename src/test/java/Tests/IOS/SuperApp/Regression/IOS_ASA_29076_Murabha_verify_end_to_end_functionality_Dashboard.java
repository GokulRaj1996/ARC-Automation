package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29076_Murabha_verify_end_to_end_functionality_Dashboard extends BaseTest {

    @Test(description = "IOS_ASA_29076_Murabha_verify_end_to_end_functionality_Dashboard", groups = {"regression"})
    public void Murabha_verify_end_to_end_functionality_Dashboard() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products")
                    .selectProductOption("saudi market");
            new TopBar(driver)
                    .clickOnProfileIcon();
            new Profile_SettingsPage(driver)
                    .clickOnLogoutBtn();
            new LoginPage(driver)
                    .enterUsername("auto94")
                    .enterPassword("Target@123")
                    .clickLogin();
                   // .enterOtp();
            new HomePage(driver)
                    .Toverify_SM_selected()
                    .verifyPortfolioValueNormal()
                    .clickOnAddCashBtn();
            new CashTransfersPage(driver)
                    .clickOnSourceBtn()
                    .selectArbBank()
                    .clickOnDestinationBtn()
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtpArb()
                    .clickOnOkBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29076_Murabha_verify_end_to_end_functionality_Dashboard",
                    "Error on IOS_ASA_29076_Murabha_verify_end_to_end_functionality_Dashboard: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
