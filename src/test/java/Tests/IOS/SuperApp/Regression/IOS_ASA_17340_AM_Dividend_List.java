package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17340_AM_Dividend_List extends BaseTest {

    @Test(description = "IOS_ASA_17340_AM_Dividend_List")
    public void verifyDividendList() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17340_AM_Dividend_List", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnInvestmentFundTab()
                    //.clickOnInvestViewMore()
                    .clickOnDividendList();
            new DividendPage(driver)
                    .verifyNoDividendExists()
                    .clickOnPortfolio(1);
                    //.verifyOnDividendList(0);
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17340_AM_Dividend_List",
                    "Error on IOS_ASA_17340_AM_Dividend_List: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
