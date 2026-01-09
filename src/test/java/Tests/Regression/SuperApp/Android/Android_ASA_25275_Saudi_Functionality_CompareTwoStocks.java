package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25275_Saudi_Functionality_CompareTwoStocks extends BaseTest {

    @Test(description = "")
    public void verify_Saudi_Functionality_CompareTwoStocks() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_25275_Verify_Saudi_Functionality_CompareTwoStocks", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).click_sm_explore_stocks();
            new MarketsPage(driver).searchAndselect("1020").clickOnSaudiMarketExpand()
                    .verify_Display_CompareBtnAndClick()
                    .clickOnAllStocks()
                    .searchAndselect("1030")
                    .verify_Landing_CompareStocksPage();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
