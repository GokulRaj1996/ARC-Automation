package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16368_IB_Portfolio_Functionality extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;


    ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen verifyIBPortfolioFunctionality;


    @Test(priority = 1)
    public void verifyIBPortfolioFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBPortfolioFunctionality = new ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_Portfolio_Functionality", scriptname);
            new ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen(driver)
                    .clickOnIB_HomeScreen()
                    .verify_DisplayPortfolio_Status();
            BaseTest.executionStatus = "Success";
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_Portfolio_Functionality",
                    "Error on Verify_IB_Portfolio_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
