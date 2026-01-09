package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17395_MurabahaApp_Overdraft_MarginCash extends BaseTest {

    ReportManager reportManager;

    @Test(description = "Murabaha Application || Murabaha Overdraft || Margin as Cash || iOS|| ASA-17395")
    public void applyLocalFinancingOverDraft() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("MurabahaApp_Overdraft_MarginCash",scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver)
                    .selectPlatinumProductIOS(1000,false);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail","MurabahaApp_Overdraft_MarginCash","MurabahaApp_Overdraft_MarginCash: /n"+e.getMessage());
            e.printStackTrace();
        }
    }


}
