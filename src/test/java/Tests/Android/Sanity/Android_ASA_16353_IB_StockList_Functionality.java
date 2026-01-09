package Tests.Android.Sanity;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.SanityPages.ASA_16353_IB_StockList_Functionality;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16353_IB_StockList_Functionality extends BaseTest{

    SuperAppLogin superapplogin;
    ReportManager ReportManager;

    ASA_16353_IB_StockList_Functionality verifyIBStockListFunctionality;

    @Test(priority = 1)
    public void verifyIBStockListFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBStockListFunctionality = new ASA_16353_IB_StockList_Functionality(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_StockList_Functionality",scriptname);
           new Footer(driver).clickOnTradeBtn("Global");
           new InternationalTradePage(driver).verifyIBPlaceMarketOrder();
               BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_StockList_Functionality",
                    "Error on Verify_IB_StockList_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }







}
