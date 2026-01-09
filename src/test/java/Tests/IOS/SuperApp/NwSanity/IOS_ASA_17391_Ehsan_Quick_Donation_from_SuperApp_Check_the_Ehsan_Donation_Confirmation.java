package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.DonationsPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.SanityPages.ASA_16423_Ehsan_Quick_Donation_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17391_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation extends BaseTest {

    ASA_16423_Ehsan_Quick_Donation_IOS ehsan_donation;

    @Test(priority = 1)
    public void ehsanquickdonation() {
        ehsan_donation = new ASA_16423_Ehsan_Quick_Donation_IOS(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation_ehsan_donation", scriptname);
//            ehsan_donation.ehsan_quick_donation();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExtrasTab()
                    .clickOnExtrasViewMore()
                    .clickOnDonationsBtn();
            new DonationsPage(driver).clickOnEhsanDonation()
                    .clickOnEhsanDonationDomain().selectDomain()
                    .selectAmount()
                    .clickOnDonateBtn();
            new TopBar(driver).verifyTopBarTitle("Donate with Ehsan")
                    .clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Ehsan_Quick_Donation /n", "Error in Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation" + e.getMessage());
            e.printStackTrace();

        }

    }

}
