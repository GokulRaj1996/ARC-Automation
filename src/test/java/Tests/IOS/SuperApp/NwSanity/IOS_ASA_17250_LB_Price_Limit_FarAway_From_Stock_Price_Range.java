package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17250_LB_Price_Limit_FarAway_From_Stock_Price_Range extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_17250_LB_Price_Limit_FarAway_From_Stock_Price_Range")
    public void PriceLimit() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("LB_Price_Limit_FarAway_From_Stock_Price_Range", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver).editLimitPrice(5000).clickOnPlusBtnEditPage()
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .verifyOnErrorMsg("Price limit is too far away from market price.").clickOK();
            BaseTest.executionStatus = "Success";
            // BackToHome
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Price_Limit_FarAway_From_Stock_Price_Range",
                    "Error on LB_Price_Limit_FarAway_From_Stock_Price_Range: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
