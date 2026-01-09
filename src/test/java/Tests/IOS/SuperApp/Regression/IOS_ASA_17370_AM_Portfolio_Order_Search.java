package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17370_AM_Portfolio_Order_Search extends BaseTest {

    @Test(priority = 1)
    public void AM_Portfolio_Order_Search() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("AM_Portfolio_Order_Search", scriptname);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInvestmentTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon().clickOnPortfolioDM()
                    .selectPortfolio(0).clickOnSearch().validateChosenPortfolio();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "AM_Portfolio_Order_Search", "Error on AM_Portfolio_Order_Search: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
