package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UPM_6575_ARB_Saudi_Open_MF_Additional_Portfolio extends BaseTest {

    @Test(description = "UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio")
    public void UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio() {
        String scriptName = "UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio", scriptName);
            // login
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("autot923")
                    .enterPassword("Target@123").clickLoginUpm();
            ReportManager.clickSkip();
            new Pages.Superapp.IOS.HomePage(driver).clickOnAllPortfoliosBtn();
           // add additional portfolio
            new PortfoliosPage(driver).clickOnNewPortfolioUPM()
                    .clickOnInvestFundsOption()
                    .createAddtionalPortfolio();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio",
                    "Error on UPM_6575_ARBSaudi_Open_MF_Additional_Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}

