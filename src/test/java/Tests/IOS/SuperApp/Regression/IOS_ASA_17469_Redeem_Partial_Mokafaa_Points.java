package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17469_Redeem_Partial_Mokafaa_Points extends BaseTest {


    @Test(priority = 1, groups = {"regression"})
    public void partialMokafaaRedeem() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17469_Redeem_Partial_Mokafaa_Points", scriptName);
            new HomePage(driver).clickOnAddCashBtn();
            new CashTransfersPage(driver)
                    .clickOnMokafaaPointscard()
                    .enterCashAmount("282")
                    .selectSaudiPortfolio("0")
                    .clickOnTransferBtn()
//                    .clickOnConfirmBtn()
                    .enterOtpMokafaa();
            new CashTransfersPage(driver).validateOnSuccessTxt("Your redeem transaction is done successfully")
                    .clickOnOkBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17469_Redeem_Partial_Mokafaa_Points",
                    "Error on IOS_ASA_17469_Redeem_Partial_Mokafaa_Points: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}



