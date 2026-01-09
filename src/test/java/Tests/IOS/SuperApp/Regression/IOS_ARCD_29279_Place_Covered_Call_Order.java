package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadInternational;
import Pages.Superapp.IOS.TradersModePageIOS_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_29279_Place_Covered_Call_Order extends BaseTest {


    @Test(description = "To verify user can place covered call order || IOS")

    public void verify_IB_Place_Covered_Call_Order() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ARCD_29279_verifyPlace_CoveredCallOrder", scriptName);
            new TradersModePageIOS_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).selectFirstStock("AAPL");
            //   .searchAndselect("AAPL")
            // .clickOnOptionS_Trade();
            new TradePadInternational(driver).enterStockQuantityIOS("1")
                    .enterStockPrice("10")
                    .selectStrategy("Covered call")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify IOS_ARCD_29279_verifyPlace_CoveredCallOrder","Error on IOS_ARCD_29279_verifyPlace_CoveredCallOrder"+ e.getMessage());


            e.printStackTrace();
        }
    }

}
