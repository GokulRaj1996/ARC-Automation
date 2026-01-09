package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25808_MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable extends BaseTest {

    ReportManager reportManager;

    @Test(description = "IOS_ASA_25808_MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable")
    public void MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).checkIfCreateNewMurabhaPortfolioClickable(500,false);
            BaseTest.executionStatus="Success";
            new LocalBrokrageFinancingPage(driver).closeLBApplication();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail","MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable","MurabahaApp_CheckIfCreateNewMurabhaPortfolioClickable : /n"+e.getMessage());
            e.printStackTrace();
        }
    }


}
