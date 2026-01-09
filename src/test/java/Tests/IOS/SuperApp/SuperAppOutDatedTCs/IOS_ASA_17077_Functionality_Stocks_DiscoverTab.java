package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17077_Functionality_Stocks_DiscoverTab extends BaseTest {
@Test(description = "ASA-17076|| IB || stocks list || To verify the functionality of stocks list From quick navigation Trade Global || IOS View -")
    public void verify_Functionality_Stocks_discoverTab() throws InterruptedException {
    new ASA_17077_IB_Stocks_Discover_IOS(driver)
            .clickDiscoverBtn()
            .clickGotItBtn()
            .swipeAndClickExploreStacks()
            .verify_StockDispalyFields()
            .clickShariahTab()
            .clickNasdaqTab()
            .clickAmexTab();
           // .verifyIBStocksDiscover();

}




}
