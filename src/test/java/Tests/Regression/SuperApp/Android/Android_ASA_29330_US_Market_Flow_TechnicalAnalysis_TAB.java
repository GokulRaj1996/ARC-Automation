package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29330_US_Market_Flow_TechnicalAnalysis_TAB extends BaseTest {

 InternationalTradePage InternationalTradePage;
 ReportManager ReportManager;
    @Test
    public void verifyIBFlowTechnicalAnalysis_TAB()
    {
        ReportManager=new ReportManager(driver);
        InternationalTradePage=new InternationalTradePage(driver);
        String scriptName=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("Android_ASA_29330_IB_FlowTechnicalAnalaysis_TAB",scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInternationalTab()
                    .searchAndselect("AAPL");
             InternationalTradePage.clickOnExpand().clickOnProfileTab()
                    .clickOnViewMore_TechnicalAnalysis()
                    .verifyDisplays_TechnicalAnalysis();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Android_ASA_29330_IB_FlowTechnicalAnalaysis_TAB","Error on Android_ASA_29330_IB_FlowTechnicalAnalaysis_TAB"+e.getMessage());
            e.printStackTrace();
        }
    }

    }

