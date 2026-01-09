package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12553_GlobalMarket_Trade_SideScreen;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12553_GlobalMarket_Trade_SideScreen extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    

    ASA_12553_GlobalMarket_Trade_SideScreen verifyIBTradeSideMenu;


    @Test(priority = 1)
    public void verifyIBTradeSideMenu() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBTradeSideMenu = new ASA_12553_GlobalMarket_Trade_SideScreen(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_Trade_SideMenu",scriptname);
            verifyIBTradeSideMenu.verifyIBTradeSideMenu();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_Trade_SideMenu",
                    "Error on Verify_IB_Trade_SideMenu: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}