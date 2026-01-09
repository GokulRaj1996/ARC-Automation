package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17437_MurabahaApp_PlatinumProduct_MarginStocks extends BaseTest {

    ReportManager reportManager;

    @Test(description = "E2E || Murabaha Application || Platinum product || Margin as Stocks|| ASA-17437")
    public void applyLocalFinancingPlatinum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("MurabahaApp_PlatinumProduct_MarginStocks",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).selectPlatinumProductIOS(5000,true);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail","MurabahaApp_PlatinumProduct_MarginStocks","MurabahaApp_PlatinumProduct_MarginStocks: /n"+e.getMessage());
            e.printStackTrace();
        }
    }


}
