package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17122_SaudiMarket_CancelOrder extends BaseTest {

    ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(priority = 1)
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_CancelOrder", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1010");
                   // .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus="Success";
            ReportManager.clickSkip();
            new SaudiMarketPage(driver)
                    .clickCancelBtn()
                    .clickConfirmlBtn()
                    .validateFeedBack("Order canceled successfully");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_CancelOrde",
                    "Error on Verify_SaudiMarket_CancelOrde: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
