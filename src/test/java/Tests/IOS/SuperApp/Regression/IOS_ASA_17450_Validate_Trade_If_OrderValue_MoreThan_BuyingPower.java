package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17450_Validate_Trade_If_OrderValue_MoreThan_BuyingPower extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || LB || To validate Trade functionality if Order Value > Buying Power Buy Order || iOS || ASA-17450")
    public void BuyingPower() throws Exception {
    	reportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate_Trade_If_OrderValue_MoreThan_BuyingPower", scriptName);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1120")
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantityLB("99999999999999").clickOnPlaceOrderBtn()
                    .ValidateWarningMsgExist()
                    .clickOnAdjustAmountBtn();
            BaseTest.executionStatus = "Success";
            // BackToHome
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate_Trade_If_OrderValue_MoreThan_BuyingPower",
                    "Error on Validate_Trade_If_OrderValue_MoreThan_BuyingPower: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
