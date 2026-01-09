package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.MarketsPage;
import org.testng.annotations.Test;
import Report.ReportManager;
import Tests.BaseTest;
import Pages.Superapp.SanityPages.ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR;

public class Android_ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR extends BaseTest {


    ReportManager ReportManager;

    ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR investment_fund;


    @Test(priority = 1)
    public void investment() {

        ReportManager = new ReportManager(driver);
        investment_fund = new ASA_16904_IF_To_validate_Invest_functionality_Subscribe_HR(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ASA_16904_IF_Invest_Functionality_Subscribe_HR", scriptname);
            //	investment_fund.validate_invest_funct();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInvestTab();
            new InvestPortfolioPage(driver).clickFirstPortfolio()
                    .clickInvestBtn()
					.clickChangeOfSource()
					.selectTheSourceOfCash()
					.enterAmount(10)
					.clickPlaceOrderBtn()
					.clickAcknoweledge()
					.clickAcceptTerms()
					.clickConfrimBtn()
					.verify_landing_OTP_Page()
                    //TODO:Need to Enter Otp, Verify only for Landing the Otp Page
                    .verify_landing_OTP_Page();
            BaseTest.executionStatus = "Success";
            //Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Investment Fund To validate Invest functionality Subscribe",
                    "Error on Investment Fund to validate functionality subscribe: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
