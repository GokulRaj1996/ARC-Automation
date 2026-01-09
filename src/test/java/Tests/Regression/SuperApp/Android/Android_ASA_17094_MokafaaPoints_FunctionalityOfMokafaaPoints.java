package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LoyaltyPointsPage;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17094_MokafaaPoints_FunctionalityOfMokafaaPoints extends BaseTest {

    @Test(description = "SP -13 ||Dashboard || Mokafaa Points || To verify the functionality of Mokafaa points")
    public void verifyFunctionalityOfMokafaaPoints() throws MessagingException, InterruptedException {
        try {
            String scriptName = this.getClass().getSimpleName();
            ReportManager.CreateResultFile("VerifyFunctionalityOFMokafaaPoints", scriptName);
            new Footer(driver).clickOnproducts();
            new ProductsPage(driver).clickOnSaudiMarket();
            new TopBar(driver).clickOnLoyaltyPointsIcon();
            new LoyaltyPointsPage(driver).clickOnPartialRedeemTab()
                    .selectRedeemPortfolio("0")
                    .clickOnCheckBox()
                    .clickOnRedeemBtn()
                    .enterOtp();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micfail", "Error on VerifyFunctionalityOFMokafaaPoints", e.getMessage());
            e.printStackTrace();
        }
    }
}
