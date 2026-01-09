package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16396_LocalBrokerageFinancingTests extends BaseTest {

    ReportManager reportManager;

    @Test(description = "IOS_ASA_16396_LocalBrokerageFinancingTests")
    public void applyLocalFinancingPlatinum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_16396_LocalBrokerageFinancingTests",scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).selectPlatinumProductIOS(5000,false);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail","IOS_ASA_16396_LocalBrokerageFinancingTests","IOS_ASA_16396_LocalBrokerageFinancingTests : /n"+e.getMessage());
            e.printStackTrace();
        }
    }


    }

