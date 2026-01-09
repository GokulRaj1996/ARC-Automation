package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25487_Dashboard_VerifyTheCurrencyOfDisplayed_IB_Portfolios extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_25487_Dashboard_VerifyTheCurrencyOfDisplayed_IB_Portfolios")
    public void VerifyTheCurrencyOfDisplayed_IB_Portfolios() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_25487_Dashboard_VerifyTheCurrencyOfDisplayed_IB_Portfolios", scriptName);
            new TopBar(driver).checkAndSelectProduct("all products")
                    .clickOnProductsDM()
                    .selectProductOption("international");
            new HomePage(driver)
                    .validateIBPortfoliosCurrency();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25487_Dashboard_VerifyTheCurrencyOfDisplayed_IB_Portfolios",
                    "Error on IOS_ASA_25487_Dashboard_VerifyTheCurrencyOfDisplayed_IB_Portfolios: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
