package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class IOS_ASA_16418_IB_Trade_PostMarket_TradingSession extends BaseTest {

    @Test(description = "IB|| Trade || Place buy order with trading session || IOS view || ASA-16418")
    public void buyOrder() throws MessagingException, InterruptedException {
        try {
            ReportManager.CreateResultFile("buy order with post market trading session",this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver).clickOnSkipBtn()
                    .selectStock("0")
                    .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .selectPostMarketSession()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify buy order with post market trading session","Error on Verify buy order with post market trading session: /n"+e.getMessage());
            e.printStackTrace();

        }

    }



}
