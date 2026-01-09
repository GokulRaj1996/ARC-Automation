package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12560_GlobalMarket_Trade_Stock_SideMenu;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12560_GlobalMarket_Trade_Stock_SideMenu extends BaseTest{

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    

    ASA_12560_GlobalMarket_Trade_Stock_SideMenu verifyGlobalMarketTradeStockSideMenu;

    @Test(priority = 1)
    public void verifyGlobalMarketTradeStockSideMenu() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyGlobalMarketTradeStockSideMenu = new ASA_12560_GlobalMarket_Trade_Stock_SideMenu(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_GlobalMarket_Trade_Stocks_SideMenu",scriptname);
            verifyGlobalMarketTradeStockSideMenu.verifyGlobalMarketTradeStockSideMenu();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_GlobalMarket_Trade_Stocks_SideMenu",
                    "Error on Verify_GlobalMarket_Trade_Stocks_SideMenu: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
