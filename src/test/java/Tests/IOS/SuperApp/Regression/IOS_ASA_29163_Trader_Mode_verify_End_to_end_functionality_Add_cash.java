package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29163_Trader_Mode_verify_End_to_end_functionality_Add_cash extends BaseTest {

    @Test(description = "IOS_ASA_29163_Trader_Mode_verify_End_to_end_functionality_Add_cash")
    public void verify_End_to_end_functionality_Add_cash() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29163_Trader_Mode_verify_End_to_end_functionality_Add_cash", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode();
//            new Profile_SettingsPage(driver).enableLiteMode();
            new TopBar(driver)
                    .selectProductTraderOption("Saudi Market");
            new Footer(driver)
                    .clickOnPorfolios();
            new PortfoliosPage(driver)
                    .clickOnTransferSM()
                    .clickOnAddCash();
            new CashTransfersPage(driver)
                    .clickOnSourceBtn()
                    .selectArbBank()
                    .clickOnDestinationBtn()
                    .selectARCaccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("10")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtpE2E()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            new TopBar(driver).checkAndDisableLiteMode();
            BaseTest.executionStatus = "Success";
            // Back to home
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29163_Trader_Mode_verify_End_to_end_functionality_Add_cash",
                    "Error on IOS_ASA_29163_Trader_Mode_verify_End_to_end_functionality_Add_cash: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
