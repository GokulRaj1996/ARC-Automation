package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17102_functionalityOfDiscoverTab extends BaseTest {
    @Test(description = "ASA-17101 SP 14 || To verify functionality of Discover tab || Android View\n")

    public  void verify_Functionality_DiscoverTab()
    {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Functionality of Discover", scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab()
                    .verify_DisplayRequiredTabs_Discover()
                    .verify_DisplayRequiredTabs_SaudiMarket()
                    .verify_DisplayRequiredTabs_InvestmentFunds()
                    .verify_DisplayRequiredTabs_Al_Rajhi_Mashorah()
                    .verify_DisplayRequiredTabs_IB()
                    .verify_DisplayRequiredTabs_LocalBrokerage()
                    .verify_DisplayRequiredTabs_Extras();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To verify functionality of Discover tab",
                    "Error  To verify the functionality of portfolio from home screen: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
