package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.SanityPages.ASA_17076_IB_StockList_Functionality_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17076_StockList_Functionality extends BaseTest {

    ASA_17076_IB_StockList_Functionality_IOS stockListFunctionalityIos;

    @Test(description = " ")
    public void verify_Functionalities_FromNavigationMenu() {
        String scriptname = this.getClass().getSimpleName();
        stockListFunctionalityIos = new ASA_17076_IB_StockList_Functionality_IOS(driver);
        try {
            ReportManager.CreateResultFile("Verify Functionality of Stocks From Quick Navigation", scriptname);
            stockListFunctionalityIos.verifyIBStockListFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Functionality of Stocks From Quick Navigation", "Error to Verify Functionality of Stocks From Quick Navigation");
            e.printStackTrace();
        }
    }
}
