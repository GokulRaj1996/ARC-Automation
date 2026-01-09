    package Tests.IOS.SuperApp.Regression;

    import Pages.Superapp.IOS.*;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17646_Verify_Smart_Invest extends BaseTest {

        @Test(description = "IOS_ASA_17646_Verify_Smart_Invest",groups = {"regression"})
        public void verifySmartInvest() {
            try {
                ReportManager.CreateResultFile("IOS_ASA_17646_Verify_Smart_Invest", this.getClass().getSimpleName());
                new HomePage(driver).selectProducts("InvestmentFund");
                new Footer(driver).clickOnMarkets();
                new MarketsPage(driver)
                        .clickOnSmartInvestTab()
                        .clickOnFundCard("0")
                        .clickOnInvestBtn();
                new TradeInvestmentFundsPage(driver)
                        .enterAmount("invest","10")
                        .clickOnPlaceOrderBtn()
                        .clickOnAcknowledgw()
                        .clickOntermsCheckBox("invest")
                        .clickOnConfirmBtn()
                        .enterOtp()
                        .verifyOnReferenceNumber()
                        .clickOnBackToProductsButton();
                new Footer(driver).clickOnHome();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_17646_Verify_Smart_Invest",
                        "Error on IOS_ASA_17646_Verify_Smart_Invest: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
