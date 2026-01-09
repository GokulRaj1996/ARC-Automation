package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.SanityPages.ASA_17148_Orders_FunctionlaityOfOrders;
import Pages.Superapp.SanityPages.ASA_17149_Home_Orders_FunctionalityOfOrders_IOS;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17149_Verify_Orders_Functionality_Home extends BaseTest {
    ASA_17148_Orders_FunctionlaityOfOrders ordersFunctionlaityOfOrders;

    @Test(description = "ASA-17149 Sp-14 || Dashboard || Orders || To verify the functionality of Orders")

    public void verify_Home_Orders_Functionality() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Orders_Functionality_of_Orders", scriptname);
            new ASA_17149_Home_Orders_FunctionalityOfOrders_IOS(driver)
                    .clickOrderTabFromHome()
                    .verify_Display_OrderTab()
                    .verify_SaudiOrders_StatusTabs_DisplayAndClick()
                    .verify_InvestmentFunds_StatusTabDisplayAndClicked()
                    .verify_IB_StatusTabDisplayAndClick();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Dashboard || Orders || To verify the functionality of Orders",
                    "Error Dashboard || Orders || To verify the functionality of Orders: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
