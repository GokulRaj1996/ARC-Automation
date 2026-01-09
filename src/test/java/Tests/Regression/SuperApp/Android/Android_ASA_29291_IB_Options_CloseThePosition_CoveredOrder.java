package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29291_IB_Options_CloseThePosition_CoveredOrder extends BaseTest {

    @Test(description = "")

    public void verify_IBOptions_CloseThePositionCoveredOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredOrder", scriptName);
            new TradersModePage_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International");
            new Footer(driver).clickOnMarkets();
           new MarketsPage(driver).searchAndselect("AAPL")
                .clickOnOptionS_Trade();
            new TradePadInternational(driver)
                    .selectOptionFirstRow_StockDetails()
                    .enterStockQuantity1("1")
                    .enterStockPrice("10")
                    .selectStrategy("Covered Call")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredOrder","Error on Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredOrder"+ e.getMessage());


            e.printStackTrace();
        }
    }
}
