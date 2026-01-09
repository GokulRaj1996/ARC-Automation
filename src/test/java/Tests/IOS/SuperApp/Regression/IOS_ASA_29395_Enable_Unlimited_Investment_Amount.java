package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.CrowdFundPage;
import Pages.Superapp.IOS.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29395_Enable_Unlimited_Investment_Amount extends BaseTest {

    @Test(description = "Verify the user is allowed to invest any investment amount and should not see any validation || IOS")

    public void Enable_Unlimited_Investment_Amount() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29395_Enable_Unlimited_Investment_Amount", scriptName);
            new HomePage(driver).selectProducts("CrowdFund");
            new PortfoliosPage(driver).clickOnCrowdFundPortfolioCard();
            new CrowdFundPage(driver).clickOnInvestInCrowd()
                    .clickOnFirstCF()
                    .clickOnBuyBtn()
                    .enterInvestAmount("5000")
                    .clickOnInvestBtn()
                    .clickOnTerms()
                    .clickOnConfirm();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enable_Unlimited_Investment_Amount","Enable_Unlimited_Investment_Amount"+ e.getMessage());


            e.printStackTrace();
        }
    }
}
