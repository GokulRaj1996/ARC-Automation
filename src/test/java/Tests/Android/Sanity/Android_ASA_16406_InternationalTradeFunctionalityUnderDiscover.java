package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12555_GlobalMarket_Trade_Order_Functionality;
import Pages.Superapp.SanityPages.ASA_16404_Verify_International_Trade_Functionalities;
import Pages.Superapp.SanityPages.ASA_16406_Verify_International_TradeFunctionality_Discover;
import Pages.Superapp.IOS.SaudiMarketPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16406_InternationalTradeFunctionalityUnderDiscover extends BaseTest {
    SuperAppLogin superAppLogin;
    ASA_12555_GlobalMarket_Trade_Order_Functionality globalMarketTradeOrderFunctionality;
    ASA_16404_Verify_International_Trade_Functionalities internationalTradeFunctionalities;
    ASA_16406_Verify_International_TradeFunctionality_Discover international_tradeFunctionality_discover;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "International Trade Function Under the Discover")
    public void verifyTradeFUnctionalityUnderDiscover() {
        superAppLogin = new SuperAppLogin(driver);
        globalMarketTradeOrderFunctionality = new ASA_12555_GlobalMarket_Trade_Order_Functionality(driver);
        international_tradeFunctionality_discover = new ASA_16406_Verify_International_TradeFunctionality_Discover(driver);
        internationalTradeFunctionalities = new ASA_16404_Verify_International_Trade_Functionalities(driver);
        saudiMarketPage = new SaudiMarketPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify International Brokerage Trade Function under Discover", scriptname);
            international_tradeFunctionality_discover.verify_click_DiscoverBtn()
                    .verify_Click_ExploreStocks_InternationalBrokerage()
                    .verify_Click_SkipBtn()
                    .verify_Select_InternationalTRade_AAPL_Discover();
            globalMarketTradeOrderFunctionality.verify_overViewPageExpand();
            international_tradeFunctionality_discover.verify_AskBuy();
            globalMarketTradeOrderFunctionality.verify_BuyStack();
            internationalTradeFunctionalities.verify_SellOrder();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify International Trading Functionality under Discover Btn", "Successfully Verified the International Trade Function under the Discover");
            throw new RuntimeException(e);
        }
    }
}
