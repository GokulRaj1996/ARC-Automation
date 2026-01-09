    package Tests.IOS.SuperApp.NwSanity;

    import Pages.Superapp.IOS.Footer;
    import Pages.Superapp.IOS.MarketsPage;
    import Pages.Superapp.IOS.TradeInvestmentFundsPage;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17651_Verify_Auto_Subscribe extends BaseTest {

        @Test(description = "verifyAutoSubscribe",groups = {"regression"})
        public void verifyAutoSubscribe() {
            try {
                ReportManager.CreateResultFile("verifyAutoSubscribe", this.getClass().getSimpleName());
                new Footer(driver).clickOnMarkets();
                new MarketsPage(driver).clickOnInvestmentFundsTab()
                        .clickOnSmartInvestTab()
                        .clickOnFundCard("0")
                        .clickOnInvestBtn();
                new TradeInvestmentFundsPage(driver).enterAmount("invest","10")
                        .clickOnMonthlyInvestment()
                        .enterMonthlyInvestmentPlan()
                        .clickOnPlaceOrderBtn()
                        .clickOntermsCheckBox("invest")
                        .clickOnConfirmBtn()
                        .enterOtp()
                        .verifyOnReferenceNumber()
                        .clickOnBackToProductsButton();
                new Footer(driver).clickOnHome();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "verify the functionality of Search - IOS View || ASA-17099",
                        "Error on verify the functionality of Search - IOS View || ASA-17099: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
