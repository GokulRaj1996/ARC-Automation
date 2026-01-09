package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LoyaltyPointsPage;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TopBar;

import javax.mail.MessagingException;

public class Android_ASA_10083_MokafaaPointsTests extends BaseTest {

/*    @Test(description = "Saudi Market || Loyalty points||To verify whether user is able to click loyalty points icon on dashboard||Android view || ASA-10073")
    public void verifyOnLoyaltyIcon(){
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnSaudiMarket();
        new TopBar(driver).clickOnLoyaltyPointsIcon();
    }*/
    @Test(description = "Saudi Market || Loyalty points||To verify whether user is able to Redeem loyalty points || Android view || ASA-10083")
    public void verifyOnRedeemLoyaltyPoints() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnSaudiMarket();
        new TopBar(driver).clickOnLoyaltyPointsIcon();
        new LoyaltyPointsPage(driver).clickOnPartialRedeemTab()
                .selectRedeemPortfolio("0")
                .clickOnCheckBox()
                .clickOnRedeemBtn()
                .enterOtp();
    }
}
