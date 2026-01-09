package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17446_Validate_Trade_If_SellOrderQty_MoreThan_HoldingQty extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || LB || To validate Trade functionality if Sell order qty > Holding Qty || iOS || ASA-17446")
    public void Validate_Trade_If_SellOrderQty_MoreThan_HoldingQty() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17446_Validate_Trade_If_SellOrderQty_MoreThan_HoldingQty", scriptName);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab().selectSIBCStock().clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity("20").validateWarningMssgNoStocks().validateSellBTNIsDisabled();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17446_Validate_Trade_If_SellOrderQty_MoreThan_HoldingQty",
                    "Error on Validate_Trade_If_SellOrderQty_MoreThan_HoldingQty: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
