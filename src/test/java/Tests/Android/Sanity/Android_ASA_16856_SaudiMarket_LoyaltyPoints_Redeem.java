package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16856_SaudiMarket_LoyaltyPoints_Redeem;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class Android_ASA_16856_SaudiMarket_LoyaltyPoints_Redeem  extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16856_SaudiMarket_LoyaltyPoints_Redeem verifySaudiMarketLoyaltyPointsRedeem;

    @Test(priority = 1)
    public void verifySaudiMarketLoyaltyPointsRedeem() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketLoyaltyPointsRedeem = new ASA_16856_SaudiMarket_LoyaltyPoints_Redeem(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_LoyaltyPoints_Redeem",scriptname);
            verifySaudiMarketLoyaltyPointsRedeem.verifySaudiMarketLoyaltyPointsRedeem();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_LoyaltyPoints_Redeem",
                    "Error on Verify_SaudiMarket_LoyaltyPoints_Redeem: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
