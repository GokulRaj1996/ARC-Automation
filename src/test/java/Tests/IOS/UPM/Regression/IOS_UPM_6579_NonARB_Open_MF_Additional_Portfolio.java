package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio extends BaseTest {

    @Test(description = "IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio")
    public void IOS_UPM_6579_NonARB_Open_MF_AdditionalPortfolio() {
        String scriptname = "IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio";
        upmProduct_flag=true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("2484619545")
                    .enterPasswordUpm("Target@123").clickLoginUpm();
            ReportManager.clickSkip();
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .clickOnInvestFundsOption()
                    .createAddtionalPortfolio();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio",
                    "Error on IOS_UPM_6579_NonARB_Open_MF_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
