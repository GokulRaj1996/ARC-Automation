package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17667_MurabahaApp_PlatinumProduct_MarginCash extends BaseTest {

    ReportManager reportManager;

    @Test(description = "LM || Murabaha Application || Platinum product - Margin as Cash-IOS")
    public void applyLocalFinancingPlatinum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("MurabahaApp_PlatinumProduct_MarginCash",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).selectPlatinumProductIOS(5000,false);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail","MurabahaApp_PlatinumProduct_MarginCash","MurabahaApp_PlatinumProduct_MarginCash : /n"+e.getMessage());
            e.printStackTrace();
        }
    }


}
