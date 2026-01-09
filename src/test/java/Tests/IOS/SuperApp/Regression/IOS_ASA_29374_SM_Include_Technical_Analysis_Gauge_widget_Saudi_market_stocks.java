package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29374_SM_Include_Technical_Analysis_Gauge_widget_Saudi_market_stocks extends BaseTest {

    @Test(description = "IOS_ASA_29374_SM_Include_Technical_Analysis_Gauge_widget_Saudi_market_stocks", groups = {"regression"})
    public void verifyIbStocks() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29374_SM_Include_Technical_Analysis_Gauge_widget_Saudi_market_stocks", scriptName);
            new TopBar(driver)
                    .selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).searchAndClickOnStock("1010");
            new InternationalTradePage(driver)
                    .clickonMaximize()
                    .clickOnProfile()
                    .VeriryProfilrDetails()
                    .verify_Technical_analysis();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Include_Technical_Analysis_Gauge_widget_Saudi_market_stocks",
                    "Error on Include_Technical_Analysis_Gauge_widget_Saudi_market_stocks: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
