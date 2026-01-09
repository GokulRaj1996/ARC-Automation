package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17449_Validate_Functionality_OrderValue_GreaterThanBuyingPower extends BaseTest {
    ReportManager ReportManager;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "Saudi Market || Trade || To Validate the functionality-OrderValue_GreaterThan_BuyingPower")
    public void validate_Functionality_OrderValue_GreaterThanBuyingPrice() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17449_Validate_Functionality_OrderValue_GreaterThan_BuyingPower", scriptname);
            saudiMarketPage = new SaudiMarketPage(driver);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
            new TradePadSaudiPage(driver).clickOnSell();
            saudiMarketPage.validate_Order_BeyondBuyingPower()
                    .validateFeedBack("Price limit is too far away from market price");
                   // .verifyOrderButtonDisabledOrEnabled("Disabled");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ErrorMesssage_Sell_Market_Order_LessThanRange",
                    "Error on Verify_ErrorMesssage_Sell_Market_Order_LessThanRange\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
