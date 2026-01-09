package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29338_US_MarketDataAccurancy_TAB extends BaseTest {
    InternationalTradePage InternationalTradePage;
ReportManager ReportManager;
    @Test
    public void verifyIBCompanyProfileWidget_TAB() {
        InternationalTradePage = new InternationalTradePage(driver);
      ReportManager=new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29338_IB_CompanyProfileWidget_TAB", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInternationalTab()
                    .searchAndselect("AAPL");
            InternationalTradePage.clickOnExpand().clickOnProfileTab();
            BaseTest.executionStatus = "Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29338_IB_CompanyProfileWidget_TAB", "Error on Android_ASA_29338_IB_CompanyProfileWidget_TAB" + e.getMessage());
            e.printStackTrace();
        }
    }

}

