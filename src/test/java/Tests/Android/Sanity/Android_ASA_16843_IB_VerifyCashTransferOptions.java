package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12565_IB_CashTransfer;
import Pages.Superapp.SanityPages.ASA_16406_Verify_International_TradeFunctionality_Discover;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16843_IB_VerifyCashTransferOptions extends BaseTest {
    ASA_12565_IB_CashTransfer ibCashTransfer;
    ASA_16406_Verify_International_TradeFunctionality_Discover international_tradeFunctionality_discover;


    @Test(description = "ASA-16843-International Brokerage || Cash Transfer || To verify when customer clicks on cash transfer option he is able to land on cash transfer page")
    public void verify_IB_CashTransferOptions() {
        String scriptname = this.getClass().getSimpleName();
        try {

            ReportManager.CreateResultFile("International Brokerage || Cash Transfer || To verify when customer clicks on cash transfer option he is able to land on cash transfer page", scriptname);
            ibCashTransfer = new ASA_12565_IB_CashTransfer(driver);
            international_tradeFunctionality_discover = new ASA_16406_Verify_International_TradeFunctionality_Discover(driver);
            international_tradeFunctionality_discover.verify_click_DiscoverBtn();
            ibCashTransfer.swipeToIB()
                    .clickCashTransferUnderIB()
                    .verifyCashTransferOptions()
                    .verifyInternalTransferPage()
                    .clickBackNavigation()
                    .clickCashTransferUnderIB()
                    .verifyCashOut()
                    .clickBackNavigation()
                    .clickCashTransferUnderIB()
                    .verifyAddCashPage();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
