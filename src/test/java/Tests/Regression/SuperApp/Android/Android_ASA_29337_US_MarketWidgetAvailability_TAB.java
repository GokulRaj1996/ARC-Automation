package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29337_US_MarketWidgetAvailability_TAB extends BaseTest {
InternationalTradePage InternationalTradePage;
ReportManager ReportManager;
    @Test
    public void verifyIBCompanyWidgetAvailability_TAB()
    {
        ReportManager=new ReportManager(driver);
        String scriptName=this.getClass().getSimpleName();
        try{
            InternationalTradePage=new InternationalTradePage(driver);
            ReportManager.CreateResultFile("Android_ASA_29337_IB_CompanyWidgetAvailability_TAB",scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("international");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInternationalTab()
                    .searchAndselect("AAPL");
             InternationalTradePage.clickOnExpand().clickOnProfileTab();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Android_ASA_29337_IB_CompanyWidgetAvailability_TAB","Error on Android_ASA_29337_IB_CompanyWidgetAvailability_TAB"+e.getMessage());
            e.printStackTrace();
        }
    }

    }
    
