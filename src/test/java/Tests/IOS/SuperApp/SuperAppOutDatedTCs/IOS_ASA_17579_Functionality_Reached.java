package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Pages.Superapp.SanityPages.ASA_17579_Functionality_Reached;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17579_Functionality_Reached extends BaseTest {

    @Test(description = "ASA-17576|Saudi Market_To verify functionality of Active Alert")
    public void verify_Functionality_Reached() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("audi Market_To verify functionality of Active Alert", scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            new ASA_17576_Functionality_ActiveAlert(driver).verify_ClickStockAlerts();
            new ASA_17579_Functionality_Reached(driver)
                    .click_ReachedTab();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .verify_TradePageDisplay()
                    .cickBackNavigation()
                    .verify_DeletePageDisplay();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "audi Market_To verify functionality of Active Alert",
                    "Error on audi Market_To verify functionality of Active Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
