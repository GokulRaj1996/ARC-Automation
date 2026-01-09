package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16416_IB_Trade_Default_TradingSession extends BaseTest {
    Report.ReportManager reportManager;

    @Test(description = "IB || Trade || Check order placement without selecting trading session || IOS view || ASA-16416")
    public void buyOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Buy international Order without selecting trading session",this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver).clickOnSkipBtn()
                    .selectStock("0")
                    .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            reportManager.TestCaseExecutiveSummary();
        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify buy limit order with default session","Error on Verify buy limit order with default session: /n"+e.getMessage());
            e.printStackTrace();

        }

    }



}
