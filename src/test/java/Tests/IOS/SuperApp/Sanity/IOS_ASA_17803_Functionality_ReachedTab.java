package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17803_Functionality_ReachedTab extends BaseTest {
	ReportManager ReportManager;
    @Test(description = "IOS_ASA_17803_Functionality_ReachedTab")
    public void verify_Functionality_Reached() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17803_Functionality_ReachedTab", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).clickOnReachedBtn();
//                    .verifyTradeBtn();
//            new TradePadSaudiPage(driver).verifyOnTradePade()
//                    .clickOnBackBtn();
//            new AlertPage(driver).verifyDeleteBtn().verifyDeleteBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Saudi Market_To verify functionality of Reached Alert",
                    "Error on audi Market_To verify functionality of Reached Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
