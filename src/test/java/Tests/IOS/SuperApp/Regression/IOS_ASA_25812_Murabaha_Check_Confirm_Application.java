package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25812_Murabaha_Check_Confirm_Application extends BaseTest {

    @Test(description = "IOS_ASA_17123_Saudi_Cancel_Order")
    public void verifyConfirmMurabaha() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25812_Murabaha_Check_Confrim_Application", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).selectPlatinumProductIOS(5000,false);
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17123_Saudi_Cancel_Order",
                    "Error on IOS_ASA_17123_Saudi_Cancel_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
