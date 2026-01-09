package Tests.Android.NewSanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25275_Saudi_Functionality_CompareTwoStocks extends BaseTest {

    @Test(description = "")
    public void verify_Saudi_Functionality_CompareTwoStocks() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Saudi_Functionality_CompareTwoStocks", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).click_sm_explore_stocks();
            new MarketsPage(driver).searchAndselect("1020").clickOnSaudiMarketExpand()
                    .verify_Display_CompareBtnAndClick().clickOnSaudiTab()
                    .searchAndselect("1030")
                    .verify_Landing_CompareStocksPage();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
