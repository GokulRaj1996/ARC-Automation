package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12559_GlobalMarket_Trade_StockList_Functionality;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12559_GlobalMarket_Trade_StockList_Functionality extends BaseTest{

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
   

    ASA_12559_GlobalMarket_Trade_StockList_Functionality verifyGlobalMarketTradeStockListFunctionality;




    @Test(priority = 1)
    public void verifyGlobalMarketTradeStockListFunctionality(){
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyGlobalMarketTradeStockListFunctionality = new ASA_12559_GlobalMarket_Trade_StockList_Functionality(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifyGlobalMarketTradeStockListFunctionality",scriptname);
            verifyGlobalMarketTradeStockListFunctionality.verifyGlobalMarketTradeStockListFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
                    "Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    }



