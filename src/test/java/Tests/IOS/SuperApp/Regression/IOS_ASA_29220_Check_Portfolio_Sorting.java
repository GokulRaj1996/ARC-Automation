package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29220_Check_Portfolio_Sorting extends BaseTest {

    @Test(priority = 1)
    public void SearchOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29220_Check_Portfolio_Sorting", scriptname);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new TopBar(driver).selectProductOption("saudimarket");
            new PortfoliosPage(driver).clickOnSaudiPortfolio();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29220_Check_Portfolio_Sorting", "IOS_ASA_29220_Check_Portfolio_Sorting: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
