package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25495_IB_Add_AED_Portfolio_Filter extends BaseTest {

    @Test(description = "IOS_ASA_25495_IB_Add_AED_Portfolio_Filter")
    public void addAedPortfolioFilter() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25495_IB_Add_AED_Portfolio_Filter", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInternationalTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon()
                    .selectIntPortfolio(1)
                    .clickOnSearch();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25495_IB_Add_AED_Portfolio_Filter",
                    "Error on IOS_ASA_25495_IB_Add_AED_Portfolio_Filter: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
