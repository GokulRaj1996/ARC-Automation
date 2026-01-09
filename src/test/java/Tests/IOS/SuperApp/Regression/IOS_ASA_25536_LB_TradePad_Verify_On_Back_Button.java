package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25536_LB_TradePad_Verify_On_Back_Button extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "IOS_ASA_25536_LB_TradePad_Verify_On_Back_Button")
    public void verifyOnTradeBackButton() throws Exception {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25536_LB_TradePad_Verify_On_Back_Button", scriptname);
            new Footer(driver).clickOnTradeBtn("Local");
            new TradePadSaudiPage(driver).clickOnStock("1");
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25536_LB_TradePad_Verify_On_Back_Button",
                    "Error on IOS_ASA_25536_LB_TradePad_Verify_On_Back_Button: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
