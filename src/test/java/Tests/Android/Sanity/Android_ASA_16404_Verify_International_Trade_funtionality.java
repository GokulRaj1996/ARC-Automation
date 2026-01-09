package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12555_GlobalMarket_Trade_Order_Functionality;
import Pages.Superapp.SanityPages.ASA_16404_Verify_International_Trade_Functionalities;
import Pages.Superapp.SanityPages.ASA_16406_Verify_International_TradeFunctionality_Discover;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class Android_ASA_16404_Verify_International_Trade_funtionality extends BaseTest {
    SuperAppLogin superAppLogin;

    ASA_12555_GlobalMarket_Trade_Order_Functionality verifyGlobalMarketTradeOrderFunctionality;
    ASA_16404_Verify_International_Trade_Functionalities verifyInternationalTradeFunctionalities;
    ASA_12555_GlobalMarket_Trade_Order_Functionality globalMarketTradeOrderFunctionality;
    ASA_16406_Verify_International_TradeFunctionality_Discover verify_international_tradeFunctionality_discover;

    @Test
    public void Verify_International_Trade_Functionalities() {
        // superAppLogin = new SuperAppLogin(driver);
        verifyInternationalTradeFunctionalities = new ASA_16404_Verify_International_Trade_Functionalities(driver);
        verifyGlobalMarketTradeOrderFunctionality = new ASA_12555_GlobalMarket_Trade_Order_Functionality(driver);
        verify_international_tradeFunctionality_discover = new ASA_16406_Verify_International_TradeFunctionality_Discover(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_International_Market_Trade_Order _Functionality", scriptname);
            verifyGlobalMarketTradeOrderFunctionality.verify_Select_TradeGlobal();
            verifyGlobalMarketTradeOrderFunctionality.verify_TradeGlobal_SelectAAPLStack();
           // verify_international_tradeFunctionality_discover.verify_Click_SkipBtn();
            verify_international_tradeFunctionality_discover.verify_Select_InternationalTRade_AAPL_Discover();
            //verifyGlobalMarketTradeOrderFunctionality.verify_overViewPageExpand();
            verifyGlobalMarketTradeOrderFunctionality.verify_BuyStack();
            //verifyInternationalTradeFunctionalities.verify_SellOrder();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Market_Trade_Order _Functionality", "Verification of International Trade Functionalities failed");
            throw new RuntimeException(e);
        }
    }

}
