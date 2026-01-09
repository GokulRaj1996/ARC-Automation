package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradableRightsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17611_Verify_Tradable_Rights extends BaseTest {

    @Test(priority = 1, groups = {"regression"})
    public void VerifyTradeableRights() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Tradeable_Rights", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnTradableRights();
            new TradableRightsPage(driver).selectTradableStock(0)
                    .enterQty(1)
                    .clickOnSubscribe()
                    .clickOnViewTradableRights();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Tradeable_Rights", "Error on Verify ReInvest Dividend Button: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
