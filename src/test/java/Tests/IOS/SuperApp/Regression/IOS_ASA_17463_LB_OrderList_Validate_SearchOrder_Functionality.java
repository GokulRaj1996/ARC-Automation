package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17463_LB_OrderList_Validate_SearchOrder_Functionality extends BaseTest {

    @Test(priority = 1)
    public void SearchOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("LB_OrderList_Validate_SearchOrder_Functionality", scriptname);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver).clickOnSearchIcon().searchBySymbol("1303")
                    .validateSearchResult();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_OrderList_Validate_SearchOrder_Functionality", "LB_OrderList_Validate_SearchOrder_Functionality: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
